package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import io.reactivex.Flowable;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableTake<T> extends AbstractC1632210sT2<T, T> {
    public final long c;

    public static final class TakeSubscriber<T> extends AtomicBoolean implements InterfaceC1630820sQn<T>, Subscription {
        public static final long serialVersionUID = -5636543848937116287L;
        public boolean done;
        public final InterfaceC1631510sRu<? super T> downstream;
        public final long limit;
        public long remaining;
        public Subscription upstream;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.upstream.cancel();
        }

        @Override // X.InterfaceC1631510sRu
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.downstream.onComplete();
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            if (!this.done) {
                this.done = true;
                this.upstream.cancel();
                this.downstream.onError(th);
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(T t2) {
            boolean z;
            if (!this.done) {
                long j = this.remaining;
                long j2 = j - 1;
                this.remaining = j2;
                if (j > 0) {
                    if (j2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.downstream.onNext(t2);
                    if (z) {
                        this.upstream.cancel();
                        onComplete();
                    }
                }
            }
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                if (this.limit == 0) {
                    subscription.cancel();
                    this.done = true;
                    EmptySubscription.complete(this.downstream);
                    return;
                }
                this.downstream.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (!SubscriptionHelper.validate(j)) {
                return;
            }
            if (!get() && compareAndSet(false, true) && j >= this.limit) {
                this.upstream.request(Long.MAX_VALUE);
            } else {
                this.upstream.request(j);
            }
        }

        public TakeSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, long j) {
            this.downstream = interfaceC1631510sRu;
            this.limit = j;
            this.remaining = j;
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.b.LJJIJIL(new TakeSubscriber(interfaceC1631510sRu, this.c));
    }

    public FlowableTake(Flowable<T> flowable, long j) {
        super(flowable);
        this.c = j;
    }
}
