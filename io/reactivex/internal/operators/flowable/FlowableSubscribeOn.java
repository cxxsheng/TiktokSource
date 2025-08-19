package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.AbstractC1633840sVf;
import X.C1632400sTL;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableSubscribeOn<T> extends AbstractC1632210sT2<T, T> {
    public final Scheduler c;
    public final boolean d;

    public static final class SubscribeOnSubscriber<T> extends AtomicReference<Thread> implements InterfaceC1630820sQn<T>, Subscription, Runnable {
        public static final long serialVersionUID = 8094547886072529208L;
        public CallbackRunnable _d_p;
        public final InterfaceC1631510sRu<? super T> downstream;
        public final boolean nonScheduledRequests;
        public Publisher<T> source;
        public final AbstractC1633840sVf worker;
        public final AtomicReference<Subscription> upstream = new AtomicReference<>();
        public final AtomicLong requested = new AtomicLong();

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            this.worker.dispose();
        }

        @Override // X.InterfaceC1631510sRu
        public void onComplete() {
            this.downstream.onComplete();
            this.worker.dispose();
        }

        @Override // java.lang.Runnable
        public void run() {
            lazySet(ThreadMethodProxy.currentThread());
            Publisher<T> publisher = this.source;
            this.source = null;
            publisher.subscribe(this);
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(T t2) {
            this.downstream.onNext(t2);
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            this.downstream.onError(th);
            this.worker.dispose();
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.setOnce(this.upstream, subscription)) {
                long andSet = this.requested.getAndSet(0L);
                if (andSet != 0) {
                    requestUpstream(andSet, subscription);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                Subscription subscription = this.upstream.get();
                if (subscription != null) {
                    requestUpstream(j, subscription);
                    return;
                }
                C1632400sTL.LIZ(this.requested, j);
                Subscription subscription2 = this.upstream.get();
                if (subscription2 == null) {
                    return;
                }
                long andSet = this.requested.getAndSet(0L);
                if (andSet == 0) {
                    return;
                }
                requestUpstream(andSet, subscription2);
            }
        }

        public void requestUpstream(final long j, final Subscription subscription) {
            if (!this.nonScheduledRequests && ThreadMethodProxy.currentThread() != get()) {
                this.worker.LIZIZ(new Runnable(j, subscription) { // from class: X.0sU4
                    public CallbackRunnable _d_p;
                    public final Subscription a;
                    public final long b;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.request(this.b);
                    }

                    {
                        this.a = subscription;
                        this.b = j;
                    }
                });
            } else {
                subscription.request(j);
            }
        }

        public SubscribeOnSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, AbstractC1633840sVf abstractC1633840sVf, Publisher<T> publisher, boolean z) {
            this.downstream = interfaceC1631510sRu;
            this.worker = abstractC1633840sVf;
            this.source = publisher;
            this.nonScheduledRequests = !z;
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        AbstractC1633840sVf abstractC1633840sVfCreateWorker = this.c.createWorker();
        SubscribeOnSubscriber subscribeOnSubscriber = new SubscribeOnSubscriber(interfaceC1631510sRu, abstractC1633840sVfCreateWorker, this.b, this.d);
        interfaceC1631510sRu.onSubscribe(subscribeOnSubscriber);
        abstractC1633840sVfCreateWorker.LIZIZ(subscribeOnSubscriber);
    }

    public FlowableSubscribeOn(Flowable<T> flowable, Scheduler scheduler, boolean z) {
        super(flowable);
        this.c = scheduler;
        this.d = z;
    }
}
