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
public final class FlowableElementAt<T> extends AbstractC1632210sT2<T, T> {
    public final long c;
    public final T d;
    public final boolean e;

    public static final class ElementAtSubscriber<T> extends DeferredScalarSubscription<T> implements InterfaceC1630820sQn<T> {
        public static final long serialVersionUID = 4066607327284737757L;
        public long count;
        public final T defaultValue;
        public boolean done;
        public final boolean errorOnFewer;
        public final long index;
        public Subscription upstream;

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.upstream.cancel();
        }

        @Override // X.InterfaceC1631510sRu
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                T t2 = this.defaultValue;
                if (t2 == null) {
                    if (this.errorOnFewer) {
                        this.downstream.onError(new NoSuchElementException());
                        return;
                    } else {
                        this.downstream.onComplete();
                        return;
                    }
                }
                complete(t2);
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

        @Override // X.InterfaceC1631510sRu
        public void onNext(T t2) {
            if (this.done) {
                return;
            }
            long j = this.count;
            if (j == this.index) {
                this.done = true;
                this.upstream.cancel();
                complete(t2);
                return;
            }
            this.count = j + 1;
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public ElementAtSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, long j, T t2, boolean z) {
            super(interfaceC1631510sRu);
            this.index = j;
            this.defaultValue = t2;
            this.errorOnFewer = z;
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.b.LJJIJIL(new ElementAtSubscriber(interfaceC1631510sRu, this.c, this.d, this.e));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlowableElementAt(Flowable flowable, long j, Object obj) {
        super(flowable);
        this.c = j;
        this.d = obj;
        this.e = true;
    }
}
