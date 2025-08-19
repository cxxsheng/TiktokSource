package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.C19882812k3;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import io.reactivex.Flowable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableToList<T, U extends Collection<? super T>> extends AbstractC1632210sT2<T, U> {
    public final Callable<U> c;

    public static final class ToListSubscriber<T, U extends Collection<? super T>> extends DeferredScalarSubscription<U> implements InterfaceC1630820sQn<T>, Subscription {
        public static final long serialVersionUID = -8134157938864266736L;
        public Subscription upstream;

        @Override // X.InterfaceC1631510sRu
        public void onComplete() {
            complete(this.value);
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.upstream.cancel();
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            this.value = null;
            this.downstream.onError(th);
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(T t2) {
            Collection collection = (Collection) this.value;
            if (collection != null) {
                collection.add(t2);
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

        /* JADX WARN: Multi-variable type inference failed */
        public ToListSubscriber(InterfaceC1631510sRu<? super U> interfaceC1631510sRu, U u) {
            super(interfaceC1631510sRu);
            this.value = u;
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super U> interfaceC1631510sRu) throws Throwable {
        try {
            U uCall = this.c.call();
            ObjectHelper.requireNonNull(uCall, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.b.LJJIJIL(new ToListSubscriber(interfaceC1631510sRu, uCall));
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            EmptySubscription.error(th, interfaceC1631510sRu);
        }
    }

    public FlowableToList(Flowable<T> flowable, Callable<U> callable) {
        super(flowable);
        this.c = callable;
    }
}
