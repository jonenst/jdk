/*
 * @test
 * @summary Basic tests for ScheduledPeriodicThreadPoolExecutorCompletionService
 * @library /test/lib
 */

import static java.util.concurrent.TimeUnit.MILLISECONDS;

import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ScheduledPeriodicThreadPoolExecutorCompletionService;
import java.util.concurrent.atomic.AtomicInteger;
import jdk.test.lib.Utils;

public class PocScheduledPeriodicThreadPoolExecutorCompletionServiceTest {

    static final long TEST_FIXED_RATE_PERIOD = Utils.adjustTimeout(13);
    static final long TEST_FIXED_DELAY = Utils.adjustTimeout(17);
    static final long TEST_CANCEL_TIME = Utils.adjustTimeout(59);
    static final long END_GRACE_DURATION = Utils.adjustTimeout(50);

    public static void main(String[] args) throws Exception {

        try (var executor = new ScheduledThreadPoolExecutor(1)) {
            var completionService = new ScheduledPeriodicThreadPoolExecutorCompletionService(executor);

            // Testing cancellations and exceptions for scheduleAtFixedRate and scheduleWithFixedDelay,
            // arbitrary choice of which does what for a simple test...
            // Test timeline:
            // ~13ms fixedRate#1, ~17ms fixedDelay#1, ~26ms fixedRate#2, ~34ms fixedDelay#2, ~39ms fixedRate#3(throws), ~51ms fixedDelay#3, ~59ms fixedDelay#cancel

            // scheduleAtFixedRate: runs at ~13ms, ~26ms, throws at ~39ms
            var fixedRateCount = new AtomicInteger();
            var fixedRateException = new RuntimeException("rate fail on 3rd call");
            var fixedRateFuture = completionService.scheduleAtFixedRate(() -> {
                if (fixedRateCount.incrementAndGet() == 3)
                    throw fixedRateException;
            }, TEST_FIXED_RATE_PERIOD, TEST_FIXED_RATE_PERIOD, MILLISECONDS);

            // scheduleWithFixedDelay: runs at ~17ms, ~34ms, ~51ms, cancelled at ~59ms
            var fixedDelayFuture = completionService.scheduleWithFixedDelay(() -> {},
               TEST_FIXED_DELAY, TEST_FIXED_DELAY, MILLISECONDS);
            // opportunistic reuse of executor for scheduling the test cancellation...
            executor.schedule(() -> {
                fixedDelayFuture.cancel(false);
            }, TEST_CANCEL_TIME, MILLISECONDS);

            // take1 (~39ms): scheduleAtFixedRate threw on 3rd call
            var f1 = completionService.take();
            if (f1 != fixedRateFuture)
                throw new AssertionError("expected first fixedRateFuture, got " + f1);
            if (f1.exceptionNow() != fixedRateException)
                throw new AssertionError("expected exact fixedRateException, got " + f1.exceptionNow());

            // take2 (~59ms): scheduleWithFixedDelay cancelled between 3rd and 4th call
            var f2 = completionService.take();
            if (f2 != fixedDelayFuture)
                throw new AssertionError("expected second fixedDelayFuture, got " + f2);
            if (!f2.isCancelled())
                throw new AssertionError("expected f2 to be cancelled");

            // ensure no more enqueuing even asynchronously
            Thread.sleep(Utils.adjustTimeout(END_GRACE_DURATION));
            if (completionService.poll() != null)
                throw new AssertionError("expected completion queue to be empty");
        }
    }
}
