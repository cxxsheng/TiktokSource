package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import io.reactivex.Flowable;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableSingle<T> extends AbstractC1632210sT2<T, T> {
    public final T c;
    public final boolean d;

    public static final class SingleElementSubscriber<T> extends DeferredScalarSubscription<T> implements InterfaceC1630820sQn<T> {
        public static final long serialVersionUID = -5526049321428043809L;
        public final T defaultValue;
        public boolean done;
        public final boolean failOnEmpty;
        public Subscription upstream;

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.upstream.cancel();
        }

        @Override // X.InterfaceC1631510sRu
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            T t2 = this.value;
            this.value = null;
            if (t2 == null && (t2 = this.defaultValue) == null) {
                if (this.failOnEmpty) {
                    this.downstream.onError(new NoSuchElementException());
                    return;
                } else {
                    this.downstream.onComplete();
                    return;
                }
            }
            complete(t2);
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
            if (this.value != null) {
                this.done = true;
                this.upstream.cancel();
                this.downstream.onError(new IllegalArgumentException("Sequence contains more than one element!"));
                return;
            }
            this.value = t2;
        }

        public SingleElementSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, T t2, boolean z) {
            super(interfaceC1631510sRu);
            this.defaultValue = t2;
            this.failOnEmpty = z;
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.b.LJJIJIL(new SingleElementSubscriber(interfaceC1631510sRu, this.c, this.d));
    }

    public FlowableSingle(Flowable<T> flowable, T t2, boolean z) {
        super(flowable);
        this.c = t2;
        this.d = z;
    }
}
