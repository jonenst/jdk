package java.util.concurrent;

/** TODO */
public interface ScheduledCompletionService extends CompletionService<Void> {

    /**
     * TODO
     * @param command TODO
     * @param delay TODO
     * @param unit TODO
     * @return TODO
     */
    public ScheduledFuture<?> schedule(Runnable command,
                                       long delay, TimeUnit unit);

    /**
     * TODO
     * @param callable TODO
     * @param delay TODO
     * @param unit TODO
     * @return TODO
     */
    public ScheduledFuture<?> schedule(Callable<?> callable,
                                       long delay, TimeUnit unit);

    /**
     * TODO
     * @param command TODO
     * @param initialDelay TODO
     * @param period TODO
     * @param unit TODO
     * @return TODO
     */
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable command,
                                                  long initialDelay,
                                                  long period,
                                                  TimeUnit unit);

    /**
     * TODO
     * @param command TODO
     * @param initialDelay TODO
     * @param delay TODO
     * @param unit TODO
     * @return TODO
     */
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable command,
                                                     long initialDelay,
                                                     long delay,
                                                     TimeUnit unit);
}
