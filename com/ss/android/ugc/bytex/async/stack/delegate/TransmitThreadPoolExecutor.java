package com.ss.android.ugc.bytex.async.stack.delegate;

import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.delegate.ThreadPoolRunnableFuture;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IDelegate;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class TransmitThreadPoolExecutor extends PThreadPoolExecutor {
    @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor
    public boolean remove(Runnable runnable) {
        Runnable runnableFindWrappedRunnable = findWrappedRunnable(runnable);
        if (runnableFindWrappedRunnable != null) {
            runnable = runnableFindWrappedRunnable;
        }
        return super.remove(runnable);
    }

    private final Runnable findWrappedRunnable(Runnable runnable) {
        if (runnable == null) {
            return null;
        }
        BlockingQueue<Runnable> queue = getQueue();
        Intrinsics.checkExpressionValueIsNotNull(queue, "this.queue");
        for (Runnable runnable2 : queue) {
            if ((runnable2 instanceof IDelegate) && Intrinsics.areEqual(((IDelegate) runnable2).origin(), runnable)) {
                return runnable2;
            }
        }
        return runnable;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        Runnable runnable2;
        if (runnable == null) {
            super.execute(null);
            return;
        }
        if (ConfigCenter.enable) {
            runnable2 = ThreadPoolRunnable.Companion.get(runnable);
        } else {
            runnable2 = runnable;
        }
        if (runnable instanceof Comparable) {
            super.execute(new ThreadPoolComparableRunnable((Comparable) runnable, runnable2));
        } else {
            super.execute(runnable2);
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor, java.util.concurrent.AbstractExecutorService
    public <T> RunnableFuture<T> newTaskFor(Callable<T> callable) {
        RunnableFuture<T> realExecuteRunnable = super.newTaskFor(callable);
        if (ConfigCenter.enable) {
            ThreadPoolRunnableFuture.Companion companion = ThreadPoolRunnableFuture.Companion;
            Intrinsics.checkExpressionValueIsNotNull(realExecuteRunnable, "origin");
            realExecuteRunnable = companion.get(realExecuteRunnable);
        }
        Intrinsics.checkExpressionValueIsNotNull(realExecuteRunnable, "realExecuteRunnable");
        return realExecuteRunnable;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor, java.util.concurrent.AbstractExecutorService
    public <T> RunnableFuture<T> newTaskFor(Runnable runnable, T t2) {
        RunnableFuture<T> realExecuteRunnable = super.newTaskFor(runnable, t2);
        if (ConfigCenter.enable) {
            ThreadPoolRunnableFuture.Companion companion = ThreadPoolRunnableFuture.Companion;
            Intrinsics.checkExpressionValueIsNotNull(realExecuteRunnable, "origin");
            realExecuteRunnable = companion.get(realExecuteRunnable);
        }
        Intrinsics.checkExpressionValueIsNotNull(realExecuteRunnable, "realExecuteRunnable");
        return realExecuteRunnable;
    }

    public TransmitThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue) {
        super(i, i2, j, timeUnit, blockingQueue, new DefaultThreadFactory("TransmitThreadPoolExecutor"));
    }

    public TransmitThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory);
    }

    public TransmitThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, blockingQueue, new DefaultThreadFactory("TransmitThreadPoolExecutor"), rejectedExecutionHandler);
    }

    public TransmitThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
    }
}
