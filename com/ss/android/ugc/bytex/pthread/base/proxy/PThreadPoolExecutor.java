package com.ss.android.ugc.bytex.pthread.base.proxy;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IRunnableScheduler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.BlockingQueueProxy;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.IRunnableWrapperCreator;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadFactoryProxy;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes21.dex */
public class PThreadPoolExecutor extends ThreadPoolExecutor {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public PThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue) {
        super(i, i2, j, timeUnit, (BlockingQueue<Runnable>) BlockingQueueProxy.Companion.proxy(blockingQueue), ThreadFactoryProxy.Companion.proxy(Executors.defaultThreadFactory(), 2));
        if (allowsCoreThreadTimeOut() || !SuperThreadPool.INSTANCE.getAllowAllCoreThreadTimeOut()) {
            return;
        }
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        setKeepAliveTime(RangesKt___RangesKt.coerceAtLeast(Math.max(30L, getKeepAliveTime(timeUnit2)), 1L), timeUnit2);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(this, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.byt9.pt.ba.pro15.PThreadPoolExecutor", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public PThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, BlockingQueueProxy.Companion.proxy(blockingQueue), ThreadFactoryProxy.Companion.proxy(Executors.defaultThreadFactory(), 2), rejectedExecutionHandler);
        if (allowsCoreThreadTimeOut() || !SuperThreadPool.INSTANCE.getAllowAllCoreThreadTimeOut()) {
            return;
        }
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        setKeepAliveTime(RangesKt___RangesKt.coerceAtLeast(Math.max(30L, getKeepAliveTime(timeUnit2)), 1L), timeUnit2);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(this, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.byt9.pt.ba.pro15.PThreadPoolExecutor", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public PThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, (BlockingQueue<Runnable>) BlockingQueueProxy.Companion.proxy(blockingQueue), ThreadFactoryProxy.Companion.proxy(threadFactory, 2));
        if (allowsCoreThreadTimeOut() || !SuperThreadPool.INSTANCE.getAllowAllCoreThreadTimeOut()) {
            return;
        }
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        setKeepAliveTime(RangesKt___RangesKt.coerceAtLeast(Math.max(30L, getKeepAliveTime(timeUnit2)), 1L), timeUnit2);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(this, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.byt9.pt.ba.pro15.PThreadPoolExecutor", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public PThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, BlockingQueueProxy.Companion.proxy(blockingQueue), ThreadFactoryProxy.Companion.proxy(threadFactory, 2), rejectedExecutionHandler);
        if (allowsCoreThreadTimeOut() || !SuperThreadPool.INSTANCE.getAllowAllCoreThreadTimeOut()) {
            return;
        }
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        setKeepAliveTime(RangesKt___RangesKt.coerceAtLeast(Math.max(30L, getKeepAliveTime(timeUnit2)), 1L), timeUnit2);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(this, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.byt9.pt.ba.pro15.PThreadPoolExecutor", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void allowCoreThreadTimeOut(boolean z) {
        try {
            INVOKESPECIAL_com_ss_android_ugc_bytex_pthread_base_proxy_PThreadPoolExecutor_com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(this, !SuperThreadPool.INSTANCE.getEnableBlockFetchTask() || z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.byt9.pt.ba.pro15.PThreadPoolExecutor", "allcorthtiou", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        Runnable runnableWrap;
        SuperThreadPool superThreadPool = SuperThreadPool.INSTANCE;
        IRunnableScheduler runnableScheduler = superThreadPool.getRunnableScheduler();
        if (runnableScheduler == null || !runnableScheduler.execute(runnable, this)) {
            IRunnableWrapperCreator wrapperCreator = superThreadPool.getWrapperCreator();
            if (wrapperCreator != null && (runnableWrap = wrapperCreator.wrap(runnable, 2)) != null) {
                runnable = runnableWrap;
            }
            super.execute(runnable);
        }
    }

    public final void exempt() {
        BlockingQueue<Runnable> queue = super.getQueue();
        if (queue instanceof BlockingQueueProxy) {
            ((BlockingQueueProxy) queue).setEnable(false);
        }
        ThreadFactory threadFactory = super.getThreadFactory();
        if (threadFactory instanceof ThreadFactoryProxy) {
            ((ThreadFactoryProxy) threadFactory).setEnable(false);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void finalize() {
        super.finalize();
        shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public BlockingQueue<Runnable> getQueue() {
        BlockingQueue<Runnable> queue = super.getQueue();
        if (queue instanceof BlockingQueueProxy) {
            return ((BlockingQueueProxy) queue).getDelegate$threadpool_plugin_base_release();
        }
        Intrinsics.checkExpressionValueIsNotNull(queue, "queue");
        return queue;
    }

    public final boolean isWorkQueueEmpty() {
        return getQueue().isEmpty();
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public <T> RunnableFuture<T> newTaskFor(Runnable runnable, T t2) {
        RunnableFuture<T> runnableFutureNewTaskFor;
        IRunnableScheduler runnableScheduler = SuperThreadPool.INSTANCE.getRunnableScheduler();
        if (runnableScheduler != null && (runnableFutureNewTaskFor = runnableScheduler.newTaskFor(runnable, t2, this)) != null) {
            return runnableFutureNewTaskFor;
        }
        RunnableFuture<T> runnableFutureNewTaskFor2 = super.newTaskFor(runnable, t2);
        Intrinsics.checkExpressionValueIsNotNull(runnableFutureNewTaskFor2, "super.newTaskFor(\n      …          value\n        )");
        return runnableFutureNewTaskFor2;
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public <T> RunnableFuture<T> newTaskFor(Callable<T> callable) {
        RunnableFuture<T> runnableFutureNewTaskFor;
        IRunnableScheduler runnableScheduler = SuperThreadPool.INSTANCE.getRunnableScheduler();
        if (runnableScheduler != null && (runnableFutureNewTaskFor = runnableScheduler.newTaskFor(callable, this)) != null) {
            return runnableFutureNewTaskFor;
        }
        RunnableFuture<T> runnableFutureNewTaskFor2 = super.newTaskFor(callable);
        Intrinsics.checkExpressionValueIsNotNull(runnableFutureNewTaskFor2, "super.newTaskFor(callable)");
        return runnableFutureNewTaskFor2;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean remove(Runnable runnable) {
        Runnable runnableFindWrapper;
        IRunnableWrapperCreator wrapperCreator = SuperThreadPool.INSTANCE.getWrapperCreator();
        if (wrapperCreator != null && (runnableFindWrapper = wrapperCreator.findWrapper(this, runnable)) != null) {
            runnable = runnableFindWrapper;
        }
        return super.remove(runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setThreadFactory(ThreadFactory threadFactory) {
        super.setThreadFactory(ThreadFactoryProxy.Companion.proxy(threadFactory, 2));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_bytex_pthread_base_proxy_PThreadPoolExecutor_com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(ThreadPoolExecutor threadPoolExecutor, boolean z) throws Exception {
        try {
            if (Build.VERSION.SDK_INT <= 23) {
                try {
                    super.allowCoreThreadTimeOut(z);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.pro15.PThreadPoolExecutor", "INVOKESPECIAL_com_ss_android_ugc_bytex_pthread_base_proxy_PThreadPoolExecutor_com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut", "java/lang/Exception", ProfileManager.VERSION);
                    if (e instanceof ClassCastException) {
                        return;
                    } else {
                        throw e;
                    }
                }
            }
            super.allowCoreThreadTimeOut(z);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.byt9.pt.ba.pro15.PThreadPoolExecutor", "INVOKESPECIAL_com_ss_android_ugc_bytex_pthread_base_proxy_PThreadPoolExecutor_com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut", "java/lang/Exception", ProfileManager.VERSION);
            if (e2 instanceof IllegalArgumentException) {
                Ensure.ensureNotReachHere(e2);
                return;
            }
            throw e2;
        }
    }
}
