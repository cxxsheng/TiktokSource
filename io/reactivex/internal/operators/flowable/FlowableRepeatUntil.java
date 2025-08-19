package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.C19882812k3;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import X.InterfaceC1632220sT3;
import io.reactivex.Flowable;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableRepeatUntil<T> extends AbstractC1632210sT2<T, T> {
    public final InterfaceC1632220sT3 c;

    public static final class RepeatSubscriber<T> extends AtomicInteger implements InterfaceC1630820sQn<T> {
        public static final long serialVersionUID = -7098360935104053232L;
        public final InterfaceC1631510sRu<? super T> downstream;
        public long produced;
        public final SubscriptionArbiter sa;
        public final Publisher<? extends T> source;
        public final InterfaceC1632220sT3 stop;

        @Override // X.InterfaceC1631510sRu
        public void onComplete() throws Throwable {
            try {
                if (this.stop.getAsBoolean()) {
                    this.downstream.onComplete();
                } else {
                    subscribeNext();
                }
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                this.downstream.onError(th);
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

        public RepeatSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, InterfaceC1632220sT3 interfaceC1632220sT3, SubscriptionArbiter subscriptionArbiter, Publisher<? extends T> publisher) {
            this.downstream = interfaceC1631510sRu;
            this.sa = subscriptionArbiter;
            this.source = publisher;
            this.stop = interfaceC1632220sT3;
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        interfaceC1631510sRu.onSubscribe(subscriptionArbiter);
        new RepeatSubscriber(interfaceC1631510sRu, this.c, subscriptionArbiter, this.b).subscribeNext();
    }

    public FlowableRepeatUntil(Flowable<T> flowable, InterfaceC1632220sT3 interfaceC1632220sT3) {
        super(flowable);
        this.c = interfaceC1632220sT3;
    }
}
