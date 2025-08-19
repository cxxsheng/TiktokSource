package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.C1632400sTL;
import X.C1632780sTx;
import X.C19882812k3;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import X.InterfaceC1632320sTD;
import io.reactivex.Flowable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscribers.InnerQueuedSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableConcatMapEager<T, R> extends AbstractC1632210sT2<T, R> {
    public final Function<? super T, ? extends Publisher<? extends R>> c;
    public final int d;
    public final int e;
    public final ErrorMode f;

    public static final class ConcatMapEagerDelayErrorSubscriber<T, R> extends AtomicInteger implements InterfaceC1630820sQn<T>, Subscription, InterfaceC1632320sTD<R> {
        public static final long serialVersionUID = -4255299542215038287L;
        public volatile boolean cancelled;
        public volatile InnerQueuedSubscriber<R> current;
        public volatile boolean done;
        public final InterfaceC1631510sRu<? super R> downstream;
        public final ErrorMode errorMode;
        public final Function<? super T, ? extends Publisher<? extends R>> mapper;
        public final int maxConcurrency;
        public final int prefetch;
        public final C1632780sTx<InnerQueuedSubscriber<R>> subscribers;
        public Subscription upstream;
        public final AtomicThrowable errors = new AtomicThrowable();
        public final AtomicLong requested = new AtomicLong();

        @Override // X.InterfaceC1631510sRu
        public void onComplete() throws Throwable {
            this.done = true;
            drain();
        }

        public void cancelAll() {
            while (true) {
                InnerQueuedSubscriber<R> innerQueuedSubscriberPoll = this.subscribers.poll();
                if (innerQueuedSubscriberPoll != null) {
                    innerQueuedSubscriberPoll.cancel();
                } else {
                    return;
                }
            }
        }

        public void drainAndCancel() {
            if (getAndIncrement() == 0) {
                do {
                    cancelAll();
                } while (decrementAndGet() != 0);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            drainAndCancel();
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0109 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0102 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:93:0x0010 A[SYNTHETIC] */
        @Override // X.InterfaceC1632320sTD
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drain() throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 286
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableConcatMapEager.ConcatMapEagerDelayErrorSubscriber.drain():void");
        }

        @Override // X.InterfaceC1632320sTD
        public void innerComplete(InnerQueuedSubscriber<R> innerQueuedSubscriber) throws Throwable {
            innerQueuedSubscriber.setDone();
            drain();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) throws Throwable {
            if (SubscriptionHelper.validate(j)) {
                C1632400sTL.LIZ(this.requested, j);
                drain();
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) throws Throwable {
            if (this.errors.addThrowable(th)) {
                this.done = true;
                drain();
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(T t2) throws Throwable {
            try {
                Publisher<? extends R> publisherApply = this.mapper.apply(t2);
                ObjectHelper.requireNonNull(publisherApply, "The mapper returned a null Publisher");
                Publisher<? extends R> publisher = publisherApply;
                InnerQueuedSubscriber<R> innerQueuedSubscriber = new InnerQueuedSubscriber<>(this, this.prefetch);
                if (this.cancelled) {
                    return;
                }
                this.subscribers.offer(innerQueuedSubscriber);
                publisher.subscribe(innerQueuedSubscriber);
                if (this.cancelled) {
                    innerQueuedSubscriber.cancel();
                    drainAndCancel();
                }
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                this.upstream.cancel();
                onError(th);
            }
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            long j;
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                int i = this.maxConcurrency;
                if (i == Integer.MAX_VALUE) {
                    j = Long.MAX_VALUE;
                } else {
                    j = i;
                }
                subscription.request(j);
            }
        }

        @Override // X.InterfaceC1632320sTD
        public void innerError(InnerQueuedSubscriber<R> innerQueuedSubscriber, Throwable th) throws Throwable {
            if (this.errors.addThrowable(th)) {
                innerQueuedSubscriber.setDone();
                if (this.errorMode != ErrorMode.END) {
                    this.upstream.cancel();
                }
                drain();
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }

        @Override // X.InterfaceC1632320sTD
        public void innerNext(InnerQueuedSubscriber<R> innerQueuedSubscriber, R r) throws Throwable {
            if (innerQueuedSubscriber.queue().offer(r)) {
                drain();
            } else {
                innerQueuedSubscriber.cancel();
                innerError(innerQueuedSubscriber, new MissingBackpressureException());
            }
        }

        public ConcatMapEagerDelayErrorSubscriber(InterfaceC1631510sRu<? super R> interfaceC1631510sRu, Function<? super T, ? extends Publisher<? extends R>> function, int i, int i2, ErrorMode errorMode) {
            this.downstream = interfaceC1631510sRu;
            this.mapper = function;
            this.maxConcurrency = i;
            this.prefetch = i2;
            this.errorMode = errorMode;
            this.subscribers = new C1632780sTx<>(Math.min(i2, i));
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super R> interfaceC1631510sRu) {
        this.b.LJJIJIL(new ConcatMapEagerDelayErrorSubscriber(interfaceC1631510sRu, this.c, this.d, this.e, this.f));
    }

    public FlowableConcatMapEager(Flowable<T> flowable, Function<? super T, ? extends Publisher<? extends R>> function, int i, int i2, ErrorMode errorMode) {
        super(flowable);
        this.c = function;
        this.d = i;
        this.e = i2;
        this.f = errorMode;
    }
}
