package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.C19882812k3;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import io.reactivex.Flowable;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableAll<T> extends AbstractC1632210sT2<T, Boolean> {
    public final Predicate<? super T> c;

    public static final class AllSubscriber<T> extends DeferredScalarSubscription<Boolean> implements InterfaceC1630820sQn<T> {
        public static final long serialVersionUID = -3521127104134758517L;
        public boolean done;
        public final Predicate<? super T> predicate;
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
            complete(Boolean.TRUE);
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
            try {
                if (!this.predicate.test(t2)) {
                    this.done = true;
                    this.upstream.cancel();
                    complete(Boolean.FALSE);
                }
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                this.upstream.cancel();
                onError(th);
            }
        }

        public AllSubscriber(InterfaceC1631510sRu<? super Boolean> interfaceC1631510sRu, Predicate<? super T> predicate) {
            super(interfaceC1631510sRu);
            this.predicate = predicate;
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super Boolean> interfaceC1631510sRu) {
        this.b.LJJIJIL(new AllSubscriber(interfaceC1631510sRu, this.c));
    }

    public FlowableAll(Flowable<T> flowable, Predicate<? super T> predicate) {
        super(flowable);
        this.c = predicate;
    }
}
