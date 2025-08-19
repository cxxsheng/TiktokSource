package io.reactivex.internal.operators.flowable;

import X.C1632400sTL;
import X.C19882812k3;
import X.InterfaceC1631510sRu;
import io.reactivex.Emitter;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableGenerate$GeneratorSubscription<T, S> extends AtomicLong implements Emitter<T>, Subscription {
    public static final long serialVersionUID = 7565982551505011832L;
    public volatile boolean cancelled;
    public final Consumer<? super S> disposeState;
    public final InterfaceC1631510sRu<? super T> downstream;
    public final BiFunction<S, ? super Emitter<T>, S> generator;
    public boolean hasNext;
    public S state;
    public boolean terminate;

    @Override // io.reactivex.Emitter
    public void onComplete() {
        if (!this.terminate) {
            this.terminate = true;
            this.downstream.onComplete();
        }
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() throws Throwable {
        if (!this.cancelled) {
            this.cancelled = true;
            if (C1632400sTL.LIZ(this, 1L) == 0) {
                S s = this.state;
                this.state = null;
                dispose(s);
            }
        }
    }

    private void dispose(S s) throws Throwable {
        try {
            this.disposeState.accept(s);
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            RxJavaPlugins.LIZJ(th);
        }
    }

    @Override // io.reactivex.Emitter
    public void onError(Throwable th) {
        if (this.terminate) {
            RxJavaPlugins.LIZJ(th);
            return;
        }
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        this.terminate = true;
        this.downstream.onError(th);
    }

    @Override // io.reactivex.Emitter
    public void onNext(T t2) {
        if (!this.terminate) {
            if (this.hasNext) {
                onError(new IllegalStateException("onNext already called in this generate turn"));
            } else if (t2 == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.hasNext = true;
                this.downstream.onNext(t2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0047, code lost:
    
        r9.state = r4;
        r10 = addAndGet(-r2);
     */
    @Override // org.reactivestreams.Subscription
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void request(long r10) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = io.reactivex.internal.subscriptions.SubscriptionHelper.validate(r10)
            if (r0 != 0) goto L7
            return
        L7:
            long r1 = X.C1632400sTL.LIZ(r9, r10)
            r7 = 0
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 == 0) goto L12
            return
        L12:
            S r4 = r9.state
            io.reactivex.functions.BiFunction<S, ? super io.reactivex.Emitter<T>, S> r5 = r9.generator
        L16:
            r2 = 0
        L18:
            int r0 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r0 == 0) goto L3f
            boolean r0 = r9.cancelled
            r6 = 0
            if (r0 == 0) goto L27
            r9.state = r6
            r9.dispose(r4)
            return
        L27:
            r0 = 0
            r9.hasNext = r0
            r1 = 1
            java.lang.Object r4 = r5.apply(r4, r9)     // Catch: java.lang.Throwable -> L53
            boolean r0 = r9.terminate
            if (r0 == 0) goto L3b
            r9.cancelled = r1
            r9.state = r6
            r9.dispose(r4)
            return
        L3b:
            r0 = 1
            long r2 = r2 + r0
            goto L18
        L3f:
            long r10 = r9.get()
            int r0 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r0 != 0) goto L18
            r9.state = r4
            long r0 = -r2
            long r10 = r9.addAndGet(r0)
            int r0 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r0 != 0) goto L16
            return
        L53:
            r0 = move-exception
            X.C19882812k3.LIZ(r0)
            r9.cancelled = r1
            r9.state = r6
            r9.onError(r0)
            r9.dispose(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableGenerate$GeneratorSubscription.request(long):void");
    }

    public FlowableGenerate$GeneratorSubscription(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, BiFunction<S, ? super Emitter<T>, S> biFunction, Consumer<? super S> consumer, S s) {
        this.downstream = interfaceC1631510sRu;
        this.generator = biFunction;
        this.disposeState = consumer;
        this.state = s;
    }
}
