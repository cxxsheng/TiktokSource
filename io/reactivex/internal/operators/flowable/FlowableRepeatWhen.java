package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.AbstractC1632920sUB;
import X.C1633030sUM;
import X.C1633040sUN;
import X.C19882812k3;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.processors.UnicastProcessor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableRepeatWhen<T> extends AbstractC1632210sT2<T, T> {
    public final Function<? super Flowable<Object>, ? extends Publisher<?>> c;

    public static final class WhenReceiver<T, U> extends AtomicInteger implements InterfaceC1630820sQn<Object>, Subscription {
        public static final long serialVersionUID = 2827772011130406689L;
        public final Publisher<T> source;
        public WhenSourceSubscriber<T, U> subscriber;
        public final AtomicReference<Subscription> upstream = new AtomicReference<>();
        public final AtomicLong requested = new AtomicLong();

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
        }

        @Override // X.InterfaceC1631510sRu
        public void onComplete() {
            this.subscriber.cancel();
            this.subscriber.downstream.onComplete();
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, subscription);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            this.subscriber.cancel();
            this.subscriber.downstream.onError(th);
        }

        public WhenReceiver(Publisher<T> publisher) {
            this.source = publisher;
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(Object obj) {
            if (getAndIncrement() == 0) {
                while (this.upstream.get() != SubscriptionHelper.CANCELLED) {
                    this.source.subscribe(this.subscriber);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }
    }

    public static final class RepeatWhenSubscriber<T> extends WhenSourceSubscriber<T, Object> {
        public static final long serialVersionUID = -2680129890138081029L;

        @Override // io.reactivex.internal.operators.flowable.FlowableRepeatWhen.WhenSourceSubscriber, X.InterfaceC1631510sRu
        public void onComplete() {
            again(0);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRepeatWhen.WhenSourceSubscriber, X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            this.receiver.cancel();
            this.downstream.onError(th);
        }

        public RepeatWhenSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, AbstractC1632920sUB<Object> abstractC1632920sUB, Subscription subscription) {
            super(interfaceC1631510sRu, abstractC1632920sUB, subscription);
        }
    }

    public static abstract class WhenSourceSubscriber<T, U> extends SubscriptionArbiter implements InterfaceC1630820sQn<T> {
        public static final long serialVersionUID = -5604623027276966720L;
        public final InterfaceC1631510sRu<? super T> downstream;
        public final AbstractC1632920sUB<U> processor;
        public long produced;
        public final Subscription receiver;

        public abstract /* synthetic */ void onComplete();

        public abstract /* synthetic */ void onError(Throwable th);

        @Override // io.reactivex.internal.subscriptions.SubscriptionArbiter, org.reactivestreams.Subscription
        public final void cancel() {
            super.cancel();
            this.receiver.cancel();
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public final void onSubscribe(Subscription subscription) {
            setSubscription(subscription);
        }

        @Override // X.InterfaceC1631510sRu
        public final void onNext(T t2) {
            this.produced++;
            this.downstream.onNext(t2);
        }

        public final void again(U u) {
            setSubscription(EmptySubscription.INSTANCE);
            long j = this.produced;
            if (j != 0) {
                this.produced = 0L;
                produced(j);
            }
            this.receiver.request(1L);
            this.processor.onNext(u);
        }

        public WhenSourceSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, AbstractC1632920sUB<U> abstractC1632920sUB, Subscription subscription) {
            super(false);
            this.downstream = interfaceC1631510sRu;
            this.processor = abstractC1632920sUB;
            this.receiver = subscription;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0sUN] */
    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) throws Throwable {
        C1633030sUM c1633030sUM = new C1633030sUM(interfaceC1631510sRu);
        UnicastProcessor unicastProcessor = new UnicastProcessor(8);
        if (!(unicastProcessor instanceof C1633040sUN)) {
            unicastProcessor = new C1633040sUN(unicastProcessor);
        }
        try {
            Publisher<?> publisherApply = this.c.apply(unicastProcessor);
            ObjectHelper.requireNonNull(publisherApply, "handler returned a null Publisher");
            Publisher<?> publisher = publisherApply;
            WhenReceiver whenReceiver = new WhenReceiver(this.b);
            RepeatWhenSubscriber repeatWhenSubscriber = new RepeatWhenSubscriber(c1633030sUM, unicastProcessor, whenReceiver);
            whenReceiver.subscriber = repeatWhenSubscriber;
            interfaceC1631510sRu.onSubscribe(repeatWhenSubscriber);
            publisher.subscribe(whenReceiver);
            whenReceiver.onNext(0);
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            EmptySubscription.error(th, interfaceC1631510sRu);
        }
    }

    public FlowableRepeatWhen(Flowable<T> flowable, Function<? super Flowable<Object>, ? extends Publisher<?>> function) {
        super(flowable);
        this.c = function;
    }
}
