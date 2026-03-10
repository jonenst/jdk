package java.util.concurrent;

import java.util.Objects;

/** TODO */
public class ScheduledPeriodicThreadPoolExecutorCompletionService
        implements ScheduledPeriodicCompletionService {

    private final ScheduledThreadPoolExecutor executor;
    private final BlockingQueue<Future<?>> completionQueue;

    /**
     * TODO
     * @param executor TODO
     */
    public ScheduledPeriodicThreadPoolExecutorCompletionService(ScheduledThreadPoolExecutor executor) {
        Objects.requireNonNull(executor, "executor");
        this.executor = executor;
        this.completionQueue = new LinkedBlockingQueue<>();
    }

    /**
     * TODO
     * @param executor TODO
     * @param completionQueue TODO
     */
    public ScheduledPeriodicThreadPoolExecutorCompletionService(
            ScheduledThreadPoolExecutor executor,
            BlockingQueue<Future<?>> completionQueue) {
        Objects.requireNonNull(executor, "executor");
        Objects.requireNonNull(completionQueue, "completionQueue");
        this.executor = executor;
        this.completionQueue = completionQueue;
    }

    public ScheduledFuture<?> scheduleAtFixedRate(Runnable command,
                                                   long initialDelay,
                                                   long period,
                                                   TimeUnit unit) {
        return executor.scheduleAtFixedRate(command, initialDelay,
                                            period, unit, completionQueue);
    }

    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable command,
                                                      long initialDelay,
                                                      long delay,
                                                      TimeUnit unit) {
        return executor.scheduleWithFixedDelay(command, initialDelay,
                                                delay, unit, completionQueue);
    }

    /**
     * TODO
     * @return TODO
     * @throws InterruptedException TODO
     */
    public Future<?> take() throws InterruptedException {
        return completionQueue.take();
    }

    /**
     * TODO
     * @return TODO
     */
    public Future<?> poll() {
        return completionQueue.poll();
    }

    /**
     * TODO
     * @param timeout TODO
     * @param unit TODO
     * @return TODO
     * @throws InterruptedException TODO
     */
    public Future<?> poll(long timeout, TimeUnit unit)
            throws InterruptedException {
        return completionQueue.poll(timeout, unit);
    }
}
