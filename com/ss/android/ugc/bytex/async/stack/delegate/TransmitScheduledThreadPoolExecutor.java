package com.ss.android.ugc.bytex.async.stack.delegate;

import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class TransmitScheduledThreadPoolExecutor extends PThreadScheduledThreadPoolExecutor {
    private final <V> Callable<V> wrapCallable(Callable<V> callable) {
        if (ConfigCenter.enable) {
            if (callable == null) {
                return null;
            }
            return AsyncStackCallable.Companion.get(callable);
        }
        return callable;
    }

    private final Runnable wrapRunnable(Runnable runnable) {
        if (ConfigCenter.enable) {
            if (runnable == null) {
                return null;
            }
            return ThreadPoolRunnable.Companion.get(runnable);
        }
        return runnable;
    }

    public TransmitScheduledThreadPoolExecutor(int i) {
        super(i, new DefaultThreadFactory("TransmitScheduledThreadPoolExecutor"));
    }

    public TransmitScheduledThreadPoolExecutor(int i, ThreadFactory threadFactory) {
        super(i, threadFactory);
    }

    public TransmitScheduledThreadPoolExecutor(int i, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, new DefaultThreadFactory("TransmitScheduledThreadPoolExecutor"), rejectedExecutionHandler);
    }

    public TransmitScheduledThreadPoolExecutor(int i, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, threadFactory, rejectedExecutionHandler);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PThreadScheduledThreadPoolExecutor, java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(Callable<V> callable, long j, TimeUnit timeUnit) {
        ScheduledFuture<V> scheduledFutureSchedule = super.schedule(wrapCallable(callable), j, timeUnit);
        Intrinsics.checkExpressionValueIsNotNull(scheduledFutureSchedule, "super.schedule(wrapCalla…e(callable), delay, unit)");
        return scheduledFutureSchedule;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PThreadScheduledThreadPoolExecutor, java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        ScheduledFuture<?> scheduledFutureSchedule = super.schedule(wrapRunnable(runnable), j, timeUnit);
        Intrinsics.checkExpressionValueIsNotNull(scheduledFutureSchedule, "super.schedule(wrapRunnable(command), delay, unit)");
        return scheduledFutureSchedule;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PThreadScheduledThreadPoolExecutor, java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = super.scheduleAtFixedRate(wrapRunnable(runnable), j, j2, timeUnit);
        Intrinsics.checkExpressionValueIsNotNull(scheduledFutureScheduleAtFixedRate, "super.scheduleAtFixedRat…itialDelay, period, unit)");
        return scheduledFutureScheduleAtFixedRate;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PThreadScheduledThreadPoolExecutor, java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay = super.scheduleWithFixedDelay(wrapRunnable(runnable), j, j2, timeUnit);
        Intrinsics.checkExpressionValueIsNotNull(scheduledFutureScheduleWithFixedDelay, "super.scheduleWithFixedD…nitialDelay, delay, unit)");
        return scheduledFutureScheduleWithFixedDelay;
    }
}
