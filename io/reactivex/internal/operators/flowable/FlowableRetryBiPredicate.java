package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.C19882812k3;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import io.reactivex.Flowable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableRetryBiPredicate<T> extends AbstractC1632210sT2<T, T> {
    public final BiPredicate<? super Integer, ? super Throwable> c;

    public static final class RetryBiSubscriber<T> extends AtomicInteger implements InterfaceC1630820sQn<T> {
        public static final long serialVersionUID = -7098360935104053232L;
        public final InterfaceC1631510sRu<? super T> downstream;
        public final BiPredicate<? super Integer, ? super Throwable> predicate;
        public long produced;
        public int retries;
        public final SubscriptionArbiter sa;
        public final Publisher<? extends T> source;

        @Override // X.InterfaceC1631510sRu
        public void onComplete() {
            this.downstream.onComplete();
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

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            this.sa.setSubscription(subscription);
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(T t2) {
            this.produced++;
            this.downstream.onNext(t2);
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) throws Throwable {
            try {
                BiPredicate<? super Integer, ? super Throwable> biPredicate = this.predicate;
                int i = this.retries + 1;
                this.retries = i;
                if (!biPredicate.test(Integer.valueOf(i), th)) {
                    this.downstream.onError(th);
                } else {
                    subscribeNext();
                }
            } catch (Throwable th2) {
                C19882812k3.LIZ(th2);
                this.downstream.onError(new CompositeException(th, th2));
            }
        }

        public RetryBiSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, BiPredicate<? super Integer, ? super Throwable> biPredicate, SubscriptionArbiter subscriptionArbiter, Publisher<? extends T> publisher) {
            this.downstream = interfaceC1631510sRu;
            this.sa = subscriptionArbiter;
            this.source = publisher;
            this.predicate = biPredicate;
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        interfaceC1631510sRu.onSubscribe(subscriptionArbiter);
        new RetryBiSubscriber(interfaceC1631510sRu, this.c, subscriptionArbiter, this.b).subscribeNext();
    }

    public FlowableRetryBiPredicate(Flowable<T> flowable, BiPredicate<? super Integer, ? super Throwable> biPredicate) {
        super(flowable);
        this.c = biPredicate;
    }
}
