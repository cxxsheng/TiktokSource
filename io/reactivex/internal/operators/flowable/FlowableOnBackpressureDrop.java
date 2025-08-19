package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.C1632400sTL;
import X.C19882812k3;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import Y.AConsumerS117S0100000_30;
import io.reactivex.Flowable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableOnBackpressureDrop<T> extends AbstractC1632210sT2<T, T> implements Consumer<T> {
    public final Consumer<? super T> c;

    @Override // io.reactivex.functions.Consumer
    public final void accept(T t2) {
    }

    public static final class BackpressureDropSubscriber<T> extends AtomicLong implements InterfaceC1630820sQn<T>, Subscription {
        public static final long serialVersionUID = -6246093802440953054L;
        public boolean done;
        public final InterfaceC1631510sRu<? super T> downstream;
        public final Consumer<? super T> onDrop;
        public Subscription upstream;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.upstream.cancel();
        }

        @Override // X.InterfaceC1631510sRu
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.downstream.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C1632400sTL.LIZ(this, j);
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            if (this.done) {
                RxJavaPlugins.LIZJ(th);
            } else {
                this.done = true;
                this.downstream.onError(th);
            }
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(T t2) throws Throwable {
            if (this.done) {
                return;
            }
            if (get() != 0) {
                this.downstream.onNext(t2);
                C1632400sTL.LIZLLL(this, 1L);
                return;
            }
            try {
                this.onDrop.accept(t2);
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                cancel();
                onError(th);
            }
        }

        public BackpressureDropSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, Consumer<? super T> consumer) {
            this.downstream = interfaceC1631510sRu;
            this.onDrop = consumer;
        }
    }

    public FlowableOnBackpressureDrop(Flowable<T> flowable) {
        super(flowable);
        this.c = this;
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.b.LJJIJIL(new BackpressureDropSubscriber(interfaceC1631510sRu, this.c));
    }

    public FlowableOnBackpressureDrop(Flowable flowable, AConsumerS117S0100000_30 aConsumerS117S0100000_30) {
        super(flowable);
        this.c = aConsumerS117S0100000_30;
    }
}
