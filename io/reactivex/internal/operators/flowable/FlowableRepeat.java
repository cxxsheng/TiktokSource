package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import io.reactivex.Flowable;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableRepeat<T> extends AbstractC1632210sT2<T, T> {
    public final long c;

    public static final class RepeatSubscriber<T> extends AtomicInteger implements InterfaceC1630820sQn<T> {
        public static final long serialVersionUID = -7098360935104053232L;
        public final InterfaceC1631510sRu<? super T> downstream;
        public long produced;
        public long remaining;
        public final SubscriptionArbiter sa;
        public final Publisher<? extends T> source;

        @Override // X.InterfaceC1631510sRu
        public void onComplete() {
            long j = this.remaining;
            if (j != Long.MAX_VALUE) {
                this.remaining = j - 1;
            }
            if (j != 0) {
                subscribeNext();
            } else {
                this.downstream.onComplete();
            }
        }

        public void subscribeNext() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.sa.isCancelled()) {
                    long j = this.produced;
                    if (j != 0) {
                        this.produced = 0L;
                        this.sa.produced(j);
                    }
                    this.source.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            this.sa.setSubscription(subscription);
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(T t2) {
            this.produced++;
            this.downstream.onNext(t2);
        }

        public RepeatSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, long j, SubscriptionArbiter subscriptionArbiter, Publisher<? extends T> publisher) {
            this.downstream = interfaceC1631510sRu;
            this.sa = subscriptionArbiter;
            this.source = publisher;
            this.remaining = j;
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        interfaceC1631510sRu.onSubscribe(subscriptionArbiter);
        long j = this.c;
        long j2 = Long.MAX_VALUE;
        if (j != Long.MAX_VALUE) {
            j2 = j - 1;
        }
        new RepeatSubscriber(interfaceC1631510sRu, j2, subscriptionArbiter, this.b).subscribeNext();
    }

    public FlowableRepeat(Flowable<T> flowable, long j) {
        super(flowable);
        this.c = j;
    }
}
