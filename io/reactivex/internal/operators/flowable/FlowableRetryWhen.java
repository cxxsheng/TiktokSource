package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.AbstractC1632920sUB;
import X.C1633030sUM;
import X.C1633040sUN;
import X.C19882812k3;
import X.InterfaceC1631510sRu;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableRepeatWhen;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.processors.UnicastProcessor;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableRetryWhen<T> extends AbstractC1632210sT2<T, T> {
    public final Function<? super Flowable<Throwable>, ? extends Publisher<?>> c;

    public static final class RetryWhenSubscriber<T> extends FlowableRepeatWhen.WhenSourceSubscriber<T, Throwable> {
        public static final long serialVersionUID = -2680129890138081029L;

        @Override // io.reactivex.internal.operators.flowable.FlowableRepeatWhen.WhenSourceSubscriber, X.InterfaceC1631510sRu
        public void onComplete() {
            this.receiver.cancel();
            this.downstream.onComplete();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRepeatWhen.WhenSourceSubscriber, X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            again(th);
        }

        public RetryWhenSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, AbstractC1632920sUB<Throwable> abstractC1632920sUB, Subscription subscription) {
            super(interfaceC1631510sRu, abstractC1632920sUB, subscription);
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
            FlowableRepeatWhen.WhenReceiver whenReceiver = new FlowableRepeatWhen.WhenReceiver(this.b);
            RetryWhenSubscriber retryWhenSubscriber = new RetryWhenSubscriber(c1633030sUM, unicastProcessor, whenReceiver);
            whenReceiver.subscriber = retryWhenSubscriber;
            interfaceC1631510sRu.onSubscribe(retryWhenSubscriber);
            publisher.subscribe(whenReceiver);
            whenReceiver.onNext(0);
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            EmptySubscription.error(th, interfaceC1631510sRu);
        }
    }

    public FlowableRetryWhen(Flowable<T> flowable, Function<? super Flowable<Throwable>, ? extends Publisher<?>> function) {
        super(flowable);
        this.c = function;
    }
}
