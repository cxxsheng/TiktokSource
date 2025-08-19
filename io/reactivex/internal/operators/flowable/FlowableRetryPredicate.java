package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.C19882812k3;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import io.reactivex.Flowable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableRetryPredicate<T> extends AbstractC1632210sT2<T, T> {
    public final Predicate<? super Throwable> c;
    public final long d;

    public static final class RetrySubscriber<T> extends AtomicInteger implements InterfaceC1630820sQn<T> {
        public static final long serialVersionUID = -7098360935104053232L;
        public final InterfaceC1631510sRu<? super T> downstream;
        public final Predicate<? super Throwable> predicate;
        public long produced;
        public long remaining;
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
            long j = this.remaining;
            if (j != Long.MAX_VALUE) {
                this.remaining = j - 1;
            }
            if (j == 0) {
                this.downstream.onError(th);
                return;
            }
            try {
                if (!this.predicate.test(th)) {
                    this.downstream.onError(th);
                } else {
                    subscribeNext();
                }
            } catch (Throwable th2) {
                C19882812k3.LIZ(th2);
                this.downstream.onError(new CompositeException(th, th2));
            }
        }

        public RetrySubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, long j, Predicate<? super Throwable> predicate, SubscriptionArbiter subscriptionArbiter, Publisher<? extends T> publisher) {
            this.downstream = interfaceC1631510sRu;
            this.sa = subscriptionArbiter;
            this.source = publisher;
            this.predicate = predicate;
            this.remaining = j;
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        interfaceC1631510sRu.onSubscribe(subscriptionArbiter);
        new RetrySubscriber(interfaceC1631510sRu, this.d, this.c, subscriptionArbiter, this.b).subscribeNext();
    }

    public FlowableRetryPredicate(Flowable<T> flowable, long j, Predicate<? super Throwable> predicate) {
        super(flowable);
        this.c = predicate;
        this.d = j;
    }
}
