package com.ss.android.ugc.bytex.pthread.base.proxy;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IRunnableScheduler;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.ReflectHelper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.DelayedWorkQueueProxy;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.IRunnableWrapperCreator;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadFactoryProxy;
import java.lang.reflect.Field;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class PThreadScheduledThreadPoolExecutor extends ScheduledThreadPoolExecutor {
    public PThreadScheduledThreadPoolExecutor(int i) throws Exception {
        TimeUnit timeUnit;
        long jMax;
        Field workQueueField;
        super(i, ThreadFactoryProxy.Companion.proxy(Executors.defaultThreadFactory(), 8));
        SuperThreadPool superThreadPool = SuperThreadPool.INSTANCE;
        if (superThreadPool.getEnableBlockFetchTask()) {
            if (!allowsCoreThreadTimeOut()) {
                timeUnit = TimeUnit.SECONDS;
                jMax = Math.max(30L, getKeepAliveTime(timeUnit));
            }
            if (superThreadPool.getEnableDelayedWorkQueueProxy() || (workQueueField = ReflectHelper.INSTANCE.getWorkQueueField()) == null) {
            }
            BlockingQueue<Runnable> queue = super.getQueue();
            Intrinsics.checkExpressionValueIsNotNull(queue, "super.getQueue()");
            workQueueField.set(this, new DelayedWorkQueueProxy(queue));
            return;
        }
        jMax = superThreadPool.getScheduledThreadPoolMaxKeepAliveTime();
        timeUnit = TimeUnit.MILLISECONDS;
        super.setKeepAliveTime(jMax, timeUnit);
        INVOKESPECIAL_com_ss_android_ugc_bytex_pthread_base_proxy_PThreadScheduledThreadPoolExecutor_com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(this, true);
        if (superThreadPool.getEnableDelayedWorkQueueProxy()) {
        }
    }

    public PThreadScheduledThreadPoolExecutor(int i, RejectedExecutionHandler rejectedExecutionHandler) throws Exception {
        TimeUnit timeUnit;
        long jMax;
        Field workQueueField;
        super(i, ThreadFactoryProxy.Companion.proxy(Executors.defaultThreadFactory(), 8), rejectedExecutionHandler);
        SuperThreadPool superThreadPool = SuperThreadPool.INSTANCE;
        if (superThreadPool.getEnableBlockFetchTask()) {
            if (!allowsCoreThreadTimeOut()) {
                timeUnit = TimeUnit.SECONDS;
                jMax = Math.max(30L, getKeepAliveTime(timeUnit));
            }
            if (superThreadPool.getEnableDelayedWorkQueueProxy() || (workQueueField = ReflectHelper.INSTANCE.getWorkQueueField()) == null) {
            }
            BlockingQueue<Runnable> queue = super.getQueue();
            Intrinsics.checkExpressionValueIsNotNull(queue, "super.getQueue()");
            workQueueField.set(this, new DelayedWorkQueueProxy(queue));
            return;
        }
        jMax = superThreadPool.getScheduledThreadPoolMaxKeepAliveTime();
        timeUnit = TimeUnit.MILLISECONDS;
        super.setKeepAliveTime(jMax, timeUnit);
        INVOKESPECIAL_com_ss_android_ugc_bytex_pthread_base_proxy_PThreadScheduledThreadPoolExecutor_com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(this, true);
        if (superThreadPool.getEnableDelayedWorkQueueProxy()) {
        }
    }

    public PThreadScheduledThreadPoolExecutor(int i, ThreadFactory threadFactory) throws Exception {
        TimeUnit timeUnit;
        long jMax;
        Field workQueueField;
        super(i, ThreadFactoryProxy.Companion.proxy(threadFactory, 8));
        SuperThreadPool superThreadPool = SuperThreadPool.INSTANCE;
        if (superThreadPool.getEnableBlockFetchTask()) {
            if (!allowsCoreThreadTimeOut()) {
                timeUnit = TimeUnit.SECONDS;
                jMax = Math.max(30L, getKeepAliveTime(timeUnit));
            }
            if (superThreadPool.getEnableDelayedWorkQueueProxy() || (workQueueField = ReflectHelper.INSTANCE.getWorkQueueField()) == null) {
            }
            BlockingQueue<Runnable> queue = super.getQueue();
            Intrinsics.checkExpressionValueIsNotNull(queue, "super.getQueue()");
            workQueueField.set(this, new DelayedWorkQueueProxy(queue));
            return;
        }
        jMax = superThreadPool.getScheduledThreadPoolMaxKeepAliveTime();
        timeUnit = TimeUnit.MILLISECONDS;
        super.setKeepAliveTime(jMax, timeUnit);
        INVOKESPECIAL_com_ss_android_ugc_bytex_pthread_base_proxy_PThreadScheduledThreadPoolExecutor_com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(this, true);
        if (superThreadPool.getEnableDelayedWorkQueueProxy()) {
        }
    }

    public PThreadScheduledThreadPoolExecutor(int i, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) throws Exception {
        TimeUnit timeUnit;
        long jMax;
        Field workQueueField;
        super(i, ThreadFactoryProxy.Companion.proxy(threadFactory, 8), rejectedExecutionHandler);
        SuperThreadPool superThreadPool = SuperThreadPool.INSTANCE;
        if (superThreadPool.getEnableBlockFetchTask()) {
            if (!allowsCoreThreadTimeOut()) {
                timeUnit = TimeUnit.SECONDS;
                jMax = Math.max(30L, getKeepAliveTime(timeUnit));
            }
            if (superThreadPool.getEnableDelayedWorkQueueProxy() || (workQueueField = ReflectHelper.INSTANCE.getWorkQueueField()) == null) {
            }
            BlockingQueue<Runnable> queue = super.getQueue();
            Intrinsics.checkExpressionValueIsNotNull(queue, "super.getQueue()");
            workQueueField.set(this, new DelayedWorkQueueProxy(queue));
            return;
        }
        jMax = superThreadPool.getScheduledThreadPoolMaxKeepAliveTime();
        timeUnit = TimeUnit.MILLISECONDS;
        super.setKeepAliveTime(jMax, timeUnit);
        INVOKESPECIAL_com_ss_android_ugc_bytex_pthread_base_proxy_PThreadScheduledThreadPoolExecutor_com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(this, true);
        if (superThreadPool.getEnableDelayedWorkQueueProxy()) {
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void allowCoreThreadTimeOut(boolean z) {
        try {
            INVOKESPECIAL_com_ss_android_ugc_bytex_pthread_base_proxy_PThreadScheduledThreadPoolExecutor_com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(this, !SuperThreadPool.INSTANCE.getEnableBlockFetchTask() || z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.byt9.pt.ba.pro15.PThreadScheduledThreadPoolExecutor", "allcorthtiou", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor
    public BlockingQueue<Runnable> getQueue() {
        BlockingQueue<Runnable> queue = super.getQueue();
        if (queue instanceof DelayedWorkQueueProxy) {
            return ((DelayedWorkQueueProxy) queue).getDelegate();
        }
        Intrinsics.checkExpressionValueIsNotNull(queue, "queue");
        return queue;
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        Runnable runnableWrap;
        ScheduledFuture<?> scheduledFutureSchedule;
        Runnable runnable2 = runnable;
        SuperThreadPool superThreadPool = SuperThreadPool.INSTANCE;
        IRunnableScheduler runnableScheduler = superThreadPool.getRunnableScheduler();
        if (runnableScheduler != null && (scheduledFutureSchedule = runnableScheduler.schedule(runnable2, j, timeUnit, this)) != null) {
            return scheduledFutureSchedule;
        }
        IRunnableWrapperCreator wrapperCreator = superThreadPool.getWrapperCreator();
        if (wrapperCreator != null && (runnableWrap = wrapperCreator.wrap(runnable2, 8)) != null) {
            runnable2 = runnableWrap;
        }
        ScheduledFuture<?> scheduledFutureSchedule2 = super.schedule(runnable2, j, timeUnit);
        Intrinsics.checkExpressionValueIsNotNull(scheduledFutureSchedule2, "super.schedule(\n        …           unit\n        )");
        return scheduledFutureSchedule2;
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(Callable<V> callable, long j, TimeUnit timeUnit) {
        Callable<V> callableWrap;
        ScheduledFuture<V> scheduledFutureSchedule;
        Callable<V> callable2 = callable;
        SuperThreadPool superThreadPool = SuperThreadPool.INSTANCE;
        IRunnableScheduler runnableScheduler = superThreadPool.getRunnableScheduler();
        if (runnableScheduler != null && (scheduledFutureSchedule = runnableScheduler.schedule(callable2, j, timeUnit, this)) != null) {
            return scheduledFutureSchedule;
        }
        IRunnableWrapperCreator wrapperCreator = superThreadPool.getWrapperCreator();
        if (wrapperCreator != null && (callableWrap = wrapperCreator.wrap(callable2, 8)) != null) {
            callable2 = callableWrap;
        }
        ScheduledFuture<V> scheduledFutureSchedule2 = super.schedule(callable2, j, timeUnit);
        Intrinsics.checkExpressionValueIsNotNull(scheduledFutureSchedule2, "super.schedule(\n        …           unit\n        )");
        return scheduledFutureSchedule2;
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Runnable runnableWrap;
        ScheduledFuture<?> scheduledFutureScheduleAtFixedRate;
        SuperThreadPool superThreadPool = SuperThreadPool.INSTANCE;
        IRunnableScheduler runnableScheduler = superThreadPool.getRunnableScheduler();
        if (runnableScheduler != null && (scheduledFutureScheduleAtFixedRate = runnableScheduler.scheduleAtFixedRate(runnable, j, j2, timeUnit, this)) != null) {
            return scheduledFutureScheduleAtFixedRate;
        }
        IRunnableWrapperCreator wrapperCreator = superThreadPool.getWrapperCreator();
        if (wrapperCreator == null || (runnableWrap = wrapperCreator.wrap(runnable, 8)) == null) {
            runnableWrap = runnable;
        }
        ScheduledFuture<?> scheduledFutureScheduleAtFixedRate2 = super.scheduleAtFixedRate(runnableWrap, j, j2, timeUnit);
        Intrinsics.checkExpressionValueIsNotNull(scheduledFutureScheduleAtFixedRate2, "super.scheduleAtFixedRat…y, period, unit\n        )");
        return scheduledFutureScheduleAtFixedRate2;
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Runnable runnableWrap;
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
        SuperThreadPool superThreadPool = SuperThreadPool.INSTANCE;
        IRunnableScheduler runnableScheduler = superThreadPool.getRunnableScheduler();
        if (runnableScheduler != null && (scheduledFutureScheduleWithFixedDelay = runnableScheduler.scheduleWithFixedDelay(runnable, j, j2, timeUnit, this)) != null) {
            return scheduledFutureScheduleWithFixedDelay;
        }
        IRunnableWrapperCreator wrapperCreator = superThreadPool.getWrapperCreator();
        if (wrapperCreator == null || (runnableWrap = wrapperCreator.wrap(runnable, 8)) == null) {
            runnableWrap = runnable;
        }
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay2 = super.scheduleWithFixedDelay(runnableWrap, j, j2, timeUnit);
        Intrinsics.checkExpressionValueIsNotNull(scheduledFutureScheduleWithFixedDelay2, "super.scheduleWithFixedD…ay, delay, unit\n        )");
        return scheduledFutureScheduleWithFixedDelay2;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setKeepAliveTime(long j, TimeUnit timeUnit) {
        SuperThreadPool superThreadPool = SuperThreadPool.INSTANCE;
        if (!superThreadPool.getEnableBlockFetchTask()) {
            j = superThreadPool.getScheduledThreadPoolMaxKeepAliveTime();
            timeUnit = TimeUnit.MILLISECONDS;
        }
        super.setKeepAliveTime(j, timeUnit);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setThreadFactory(ThreadFactory threadFactory) {
        super.setThreadFactory(ThreadFactoryProxy.Companion.proxy(threadFactory, 8));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_bytex_pthread_base_proxy_PThreadScheduledThreadPoolExecutor_com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, boolean z) throws Exception {
        try {
            if (Build.VERSION.SDK_INT <= 23) {
                try {
                    super.allowCoreThreadTimeOut(z);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.pro15.PThreadScheduledThreadPoolExecutor", "INVOKESPECIAL_com_ss_android_ugc_bytex_pthread_base_proxy_PThreadScheduledThreadPoolExecutor_com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut", "java/lang/Exception", ProfileManager.VERSION);
                    if (e instanceof ClassCastException) {
                        return;
                    } else {
                        throw e;
                    }
                }
            }
            super.allowCoreThreadTimeOut(z);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.byt9.pt.ba.pro15.PThreadScheduledThreadPoolExecutor", "INVOKESPECIAL_com_ss_android_ugc_bytex_pthread_base_proxy_PThreadScheduledThreadPoolExecutor_com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut", "java/lang/Exception", ProfileManager.VERSION);
            if (e2 instanceof IllegalArgumentException) {
                Ensure.ensureNotReachHere(e2);
                return;
            }
            throw e2;
        }
    }
}
