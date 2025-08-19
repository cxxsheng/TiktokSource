package com.ss.android.ugc.bytex.async.stack.delegate;

import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes21.dex */
public final class ThreadPoolRunnableFuture<V> extends ThreadPoolRunnable implements RunnableFuture<V> {
    public static final Companion Companion = new Companion();
    public final RunnableFuture<V> originFuture;

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.originFuture.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.originFuture.isDone();
    }

    @Override // java.util.concurrent.Future
    public V get() {
        return this.originFuture.get();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.originFuture.cancel(z);
    }

    public static final class Companion {
        public final <T> RunnableFuture<T> get(RunnableFuture<T> runnableFuture) {
            AsyncContext asyncContextCaptureLegacy;
            if (runnableFuture instanceof ThreadPoolRunnable) {
                return runnableFuture;
            }
            AsyncContext asyncContextCapture = AsyncContextManager.capture();
            if (ConfigCenter.testMode()) {
                asyncContextCaptureLegacy = AsyncContextManager.captureLegacy();
            } else {
                asyncContextCaptureLegacy = null;
            }
            if (asyncContextCapture == null && asyncContextCaptureLegacy == null) {
                return runnableFuture;
            }
            return new ThreadPoolRunnableFuture(runnableFuture, asyncContextCapture, asyncContextCaptureLegacy);
        }
    }

    @Override // java.util.concurrent.Future
    public V get(long j, TimeUnit timeUnit) {
        return this.originFuture.get(j, timeUnit);
    }

    public ThreadPoolRunnableFuture(RunnableFuture<V> runnableFuture, AsyncContext asyncContext, AsyncContext asyncContext2) {
        super(runnableFuture, asyncContext, asyncContext2);
        this.originFuture = runnableFuture;
    }
}
