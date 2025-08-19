package com.google.common.util.concurrent;

import X.AbstractC2333511GFu;
import X.C1634590sWs;
import X.C2333421GFl;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* loaded from: classes47.dex */
public final class Futures extends AbstractC2333511GFu {
    public static <V> V LIZIZ(Future<V> future) {
        Preconditions.checkState(future.isDone(), "Future was expected to be done: %s", future);
        return (V) C1634590sWs.LIZ(future);
    }

    public static C2333421GFl LIZJ(Object obj) {
        if (obj == null) {
            return C2333421GFl.c;
        }
        return new C2333421GFl(obj);
    }

    public static <V> void LIZ(ListenableFuture<V> listenableFuture, FutureCallback<? super V> futureCallback) {
        addCallback(listenableFuture, futureCallback, MoreExecutors.directExecutor());
    }

    public static <V> void addCallback(final ListenableFuture<V> listenableFuture, final FutureCallback<? super V> futureCallback, Executor executor) {
        Preconditions.checkNotNull(futureCallback);
        listenableFuture.LIZLLL(executor, new Runnable(listenableFuture, futureCallback) { // from class: X.187g
            public CallbackRunnable _d_p;
            public final Future<V> a;
            public final FutureCallback<? super V> b;

            public final String toString() {
                MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
                stringHelper.addValue(this.b);
                return stringHelper.toString();
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.b.onSuccess(Futures.LIZIZ(this.a));
                } catch (Error e) {
                    e = e;
                    this.b.onFailure(e);
                } catch (RuntimeException e2) {
                    e = e2;
                    this.b.onFailure(e);
                } catch (ExecutionException e3) {
                    this.b.onFailure(e3.getCause());
                }
            }

            {
                this.a = listenableFuture;
                this.b = futureCallback;
            }
        });
    }
}
