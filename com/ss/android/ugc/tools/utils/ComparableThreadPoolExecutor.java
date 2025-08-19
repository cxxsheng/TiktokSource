package com.ss.android.ugc.tools.utils;

import X.C1259660im9;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ComparableThreadPoolExecutor extends TransmitThreadPoolExecutor {
    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor, com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor, java.util.concurrent.AbstractExecutorService
    public final <T> RunnableFuture<T> newTaskFor(Callable<T> callable) {
        Comparable comparable;
        Intrinsics.checkNotNullParameter(callable, "callable");
        if (callable instanceof Comparable) {
            comparable = (Comparable) callable;
        } else {
            comparable = null;
        }
        return new C1259660im9(callable, comparable);
    }

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor, com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor, java.util.concurrent.AbstractExecutorService
    public final <T> RunnableFuture<T> newTaskFor(Runnable runnable, T t2) {
        Comparable comparable;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (runnable instanceof Comparable) {
            comparable = (Comparable) runnable;
        } else {
            comparable = null;
        }
        return new C1259660im9(runnable, t2, comparable);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComparableThreadPoolExecutor(int i, int i2, TimeUnit unit, BlockingQueue workQueue) {
        super(i, i2, 8000L, unit, workQueue);
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(workQueue, "workQueue");
    }
}
