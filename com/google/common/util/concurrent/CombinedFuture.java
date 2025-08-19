package com.google.common.util.concurrent;

import X.AnonymousClass1869;
import X.C1GG0;
import Y.ACallableS113S0200000_18;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.CombinedFuture;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes47.dex */
public final class CombinedFuture<V> extends C1GG0<Object, V> {

    public final class CallableInterruptibleTask extends CombinedFuture<V>.CombinedFutureInterruptibleTask<V> {
        public CallbackRunnable _d_p;
        public final Callable<V> callable;

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public String toPendingString() {
            return this.callable.toString();
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public V runInterruptibly() {
            this.thrownByExecute = false;
            return this.callable.call();
        }

        @Override // com.google.common.util.concurrent.CombinedFuture.CombinedFutureInterruptibleTask
        public void setValue(V v) {
            CombinedFuture.this.LJIIJJI(v);
        }

        public CallableInterruptibleTask(Callable<V> callable, Executor executor) {
            super(executor);
            Preconditions.checkNotNull(callable);
            this.callable = callable;
        }
    }

    public abstract class CombinedFutureInterruptibleTask<T> extends InterruptibleTask<T> {
        public CallbackRunnable _d_p;
        public final Executor listenerExecutor;
        public boolean thrownByExecute = true;

        public abstract void setValue(T t2);

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public final boolean isDone() {
            return CombinedFuture.this.isDone();
        }

        public final void execute() {
            try {
                this.listenerExecutor.execute(this);
            } catch (RejectedExecutionException e) {
                if (this.thrownByExecute) {
                    CombinedFuture.this.LJIIL(e);
                }
            }
        }

        public CombinedFutureInterruptibleTask(Executor executor) {
            Preconditions.checkNotNull(executor);
            this.listenerExecutor = executor;
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public final void afterRanInterruptibly(T t2, Throwable th) {
            if (th != null) {
                if (th instanceof ExecutionException) {
                    CombinedFuture.this.LJIIL(th.getCause());
                    return;
                } else if (th instanceof CancellationException) {
                    CombinedFuture.this.cancel(false);
                    return;
                } else {
                    CombinedFuture.this.LJIIL(th);
                    return;
                }
            }
            setValue(t2);
        }
    }

    public CombinedFuture(final ImmutableList immutableList, Executor executor, ACallableS113S0200000_18 aCallableS113S0200000_18) {
        final CallableInterruptibleTask callableInterruptibleTask = new CallableInterruptibleTask(aCallableS113S0200000_18, executor);
        C1GG0<Object, V>.a aVar = new C1GG0<Object, V>.a(immutableList, callableInterruptibleTask) { // from class: X.1GG1
            public CallbackRunnable _d_p;
            public CombinedFuture.CombinedFutureInterruptibleTask i;

            @Override // X.C1GG0.a
            public final void LIZIZ() {
            }

            @Override // X.C1GG0.a
            public final void LJI() {
                CombinedFuture.CombinedFutureInterruptibleTask combinedFutureInterruptibleTask = this.i;
                if (combinedFutureInterruptibleTask != null) {
                    combinedFutureInterruptibleTask.interruptTask();
                }
            }

            @Override // X.C1GG0.a
            public final void LJII() {
                this.e = null;
                this.i = null;
            }

            @Override // X.C1GG0.a
            public final void LIZLLL() {
                CombinedFuture.CombinedFutureInterruptibleTask combinedFutureInterruptibleTask = this.i;
                if (combinedFutureInterruptibleTask != null) {
                    combinedFutureInterruptibleTask.execute();
                } else {
                    Preconditions.checkState(this.j.isDone());
                }
            }

            {
                this.i = callableInterruptibleTask;
            }
        };
        this.h = aVar;
        if (aVar.e.isEmpty()) {
            aVar.LIZLLL();
            return;
        }
        AnonymousClass1869 it = aVar.e.iterator();
        while (it.hasNext()) {
            ((ListenableFuture) it.next()).LIZLLL(MoreExecutors.directExecutor(), aVar);
        }
    }
}
