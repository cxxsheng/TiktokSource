package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.C1631910sSY;
import X.C1632400sTL;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableOnBackpressureError<T> extends AbstractC1632210sT2<T, T> {

    public static final class BackpressureErrorSubscriber<T> extends AtomicLong implements InterfaceC1630820sQn<T>, Subscription {
        public static final long serialVersionUID = -3176480756392482682L;
        public boolean done;
        public final InterfaceC1631510sRu<? super T> downstream;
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

        public BackpressureErrorSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
            this.downstream = interfaceC1631510sRu;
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
        public void onNext(T t2) {
            if (this.done) {
                return;
            }
            if (get() != 0) {
                this.downstream.onNext(t2);
                C1632400sTL.LIZLLL(this, 1L);
            } else {
                onError(new MissingBackpressureException("could not emit value due to lack of requests"));
            }
        }
    }

    public FlowableOnBackpressureError(C1631910sSY c1631910sSY) {
        super(c1631910sSY);
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.b.LJJIJIL(new BackpressureErrorSubscriber(interfaceC1631510sRu));
    }
}
