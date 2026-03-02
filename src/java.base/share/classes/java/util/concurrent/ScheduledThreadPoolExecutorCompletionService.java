package java.util.concurrent;

/** TODO */
public class ScheduledThreadPoolExecutorCompletionService
        extends ExecutorCompletionService<Void>
        implements ScheduledCompletionService {

    /**
     * TODO
     * @param executor TODO
     */
    public ScheduledThreadPoolExecutorCompletionService(ScheduledThreadPoolExecutor executor) {
        super(executor);
    }

    private ScheduledThreadPoolExecutor executor() {
        return (ScheduledThreadPoolExecutor) executor;
    }

    @SuppressWarnings("unchecked")
    private BlockingQueue<Future<?>> completionQueue() {
        return (BlockingQueue<Future<?>>) (BlockingQueue<?>) completionQueue;
    }

    @Override
    public Future<Void> submit(Callable<Void> task) {
        return executor().schedule(task, 0, TimeUnit.NANOSECONDS,
                                   completionQueue());
    }

    @Override
    public Future<Void> submit(Runnable task, Void result) {
        return executor().schedule(task, 0, TimeUnit.NANOSECONDS,
                                   completionQueue());
    }

    public ScheduledFuture<?> schedule(Runnable command,
                                       long delay, TimeUnit unit) {
        return executor().schedule(command, delay, unit, completionQueue());
    }

    public ScheduledFuture<?> schedule(Callable<?> callable,
                                       long delay, TimeUnit unit) {
        return executor().schedule(callable, delay, unit, completionQueue());
    }

    public ScheduledFuture<?> scheduleAtFixedRate(Runnable command,
                                                   long initialDelay,
                                                   long period,
                                                   TimeUnit unit) {
        return executor().scheduleAtFixedRate(command, initialDelay,
                                              period, unit, completionQueue());
    }

    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable command,
                                                      long initialDelay,
                                                      long delay,
                                                      TimeUnit unit) {
        return executor().scheduleWithFixedDelay(command, initialDelay,
                                                  delay, unit, completionQueue());
    }
}
