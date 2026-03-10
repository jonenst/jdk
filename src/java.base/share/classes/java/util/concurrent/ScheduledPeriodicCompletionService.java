package java.util.concurrent;

/** TODO */
public interface ScheduledPeriodicCompletionService {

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
