package com.google.common.util.concurrent;

import X.AbstractC2333461GFp;
import X.C1190890gzE;
import X.C2333501GFt;
import X.InterfaceC1190910gzG;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Preconditions;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* loaded from: classes47.dex */
public final class TrustedListenableFutureTask<V> extends AbstractC2333461GFp<V> implements RunnableFuture<V> {
    public CallbackRunnable _d_p;
    public volatile InterruptibleTask<?> h;

    public final class TrustedFutureInterruptibleAsyncTask extends InterruptibleTask<ListenableFuture<V>> {
        public CallbackRunnable _d_p;
        public final InterfaceC1190910gzG<V> callable;

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public final boolean isDone() {
            return TrustedListenableFutureTask.this.isDone();
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public String toPendingString() {
            return this.callable.toString();
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public ListenableFuture<V> runInterruptibly() {
            ListenableFuture<V> listenableFutureCall = this.callable.call();
            Preconditions.checkNotNull(listenableFutureCall, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)?");
            return listenableFutureCall;
        }

        public TrustedFutureInterruptibleAsyncTask(InterfaceC1190910gzG<V> interfaceC1190910gzG) {
            Preconditions.checkNotNull(interfaceC1190910gzG);
            this.callable = interfaceC1190910gzG;
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public void afterRanInterruptibly(ListenableFuture<V> listenableFuture, Throwable th) {
            if (th == null) {
                TrustedListenableFutureTask.this.LJIILIIL(listenableFuture);
            } else {
                TrustedListenableFutureTask.this.LJIIL(th);
            }
        }
    }

    public final class TrustedFutureInterruptibleTask extends InterruptibleTask<V> {
        public CallbackRunnable _d_p;
        public final Callable<V> callable;

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public final boolean isDone() {
            return TrustedListenableFutureTask.this.isDone();
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public V runInterruptibly() {
            return this.callable.call();
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public String toPendingString() {
            return this.callable.toString();
        }

        public TrustedFutureInterruptibleTask(Callable<V> callable) {
            Preconditions.checkNotNull(callable);
            this.callable = callable;
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public void afterRanInterruptibly(V v, Throwable th) {
            if (th == null) {
                TrustedListenableFutureTask.this.LJIIJJI(v);
            } else {
                TrustedListenableFutureTask.this.LJIIL(th);
            }
        }
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        InterruptibleTask<?> interruptibleTask = this.h;
        if (interruptibleTask != null) {
            interruptibleTask.run();
        }
        this.h = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final void LIZIZ() {
        InterruptibleTask<?> interruptibleTask;
        Object obj = this.a;
        if ((obj instanceof C2333501GFt) && ((C2333501GFt) obj).LIZ && (interruptibleTask = this.h) != null) {
            interruptibleTask.interruptTask();
        }
        this.h = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final String LJIIIZ() {
        InterruptibleTask<?> interruptibleTask = this.h;
        if (interruptibleTask != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("task=[");
            sb.append(interruptibleTask);
            sb.append("]");
            return StringBuilderCache.release(sb);
        }
        return super.LJIIIZ();
    }

    public TrustedListenableFutureTask(Callable<V> callable) {
        this.h = new TrustedFutureInterruptibleTask(callable);
    }

    public TrustedListenableFutureTask(C1190890gzE c1190890gzE) {
        this.h = new TrustedFutureInterruptibleAsyncTask(c1190890gzE);
    }
}
