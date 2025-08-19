package com.facebook.common.executors;

import X.RunnableFutureC1259650im8;
import android.os.Handler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes21.dex */
public class HandlerExecutorServiceImpl extends AbstractExecutorService implements HandlerExecutorService {
    public final Handler mHandler;

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException();
    }

    @Override // com.facebook.common.executors.HandlerExecutorService
    public void quit() {
        ThreadMethodProxy.quit(this.mHandler.getLooper());
    }

    @Override // com.facebook.common.executors.HandlerExecutorService
    public boolean isHandlerThread() {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(this.mHandler.getLooper())) {
            return true;
        }
        return false;
    }

    public HandlerExecutorServiceImpl(Handler handler) {
        this.mHandler = handler;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.mHandler.post(runnable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public ScheduledFuture<?> submit(Runnable runnable) {
        return submit(runnable, (Runnable) null);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public <T> RunnableFutureC1259650im8<T> newTaskFor(Callable<T> callable) {
        return new RunnableFutureC1259650im8<>(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> ScheduledFuture<T> submit(Callable<T> callable) {
        if (callable != null) {
            RunnableFutureC1259650im8<T> runnableFutureC1259650im8NewTaskFor = newTaskFor((Callable) callable);
            execute(runnableFutureC1259650im8NewTaskFor);
            return runnableFutureC1259650im8NewTaskFor;
        }
        throw null;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public /* bridge */ /* synthetic */ RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return newTaskFor(runnable, (Runnable) obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public /* bridge */ /* synthetic */ Future submit(Runnable runnable, Object obj) {
        return submit(runnable, (Runnable) obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public <T> RunnableFutureC1259650im8<T> newTaskFor(Runnable runnable, T t2) {
        return new RunnableFutureC1259650im8<>(runnable, t2);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> ScheduledFuture<T> submit(Runnable runnable, T t2) {
        if (runnable != null) {
            RunnableFutureC1259650im8<T> runnableFutureC1259650im8NewTaskFor = newTaskFor(runnable, (Runnable) t2);
            execute(runnableFutureC1259650im8NewTaskFor);
            return runnableFutureC1259650im8NewTaskFor;
        }
        throw null;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        RunnableFutureC1259650im8 runnableFutureC1259650im8NewTaskFor = newTaskFor(runnable, (Runnable) null);
        this.mHandler.postDelayed(runnableFutureC1259650im8NewTaskFor, timeUnit.toMillis(j));
        return runnableFutureC1259650im8NewTaskFor;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(Callable<V> callable, long j, TimeUnit timeUnit) {
        RunnableFutureC1259650im8 runnableFutureC1259650im8NewTaskFor = newTaskFor((Callable) callable);
        this.mHandler.postDelayed(runnableFutureC1259650im8NewTaskFor, timeUnit.toMillis(j));
        return runnableFutureC1259650im8NewTaskFor;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }
}
