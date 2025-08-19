package io.reactivex.internal.operators.mixed;

import X.InterfaceC1629260sOH;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class CompletableAndThenPublisher<R> extends Flowable<R> {
    public final CompletableSource b;
    public final Publisher<? extends R> c;

    public static final class AndThenPublisherSubscriber<R> extends AtomicReference<Subscription> implements InterfaceC1630820sQn<R>, InterfaceC1629260sOH, Subscription {
        public static final long serialVersionUID = -8948264376121066672L;
        public final InterfaceC1631510sRu<? super R> downstream;
        public Publisher<? extends R> other;
        public final AtomicLong requested = new AtomicLong();
        public Disposable upstream;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.upstream.dispose();
            SubscriptionHelper.cancel(this);
        }

        @Override // X.InterfaceC1631510sRu
        public void onComplete() {
            Publisher<? extends R> publisher = this.other;
            if (publisher == null) {
                this.downstream.onComplete();
            } else {
                this.other = null;
                publisher.subscribe(this);
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(R r) {
            this.downstream.onNext(r);
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            SubscriptionHelper.deferredSetOnce(this, this.requested, subscription);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            SubscriptionHelper.deferredRequest(this, this.requested, j);
        }

        @Override // X.InterfaceC1629260sOH
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }

        public AndThenPublisherSubscriber(InterfaceC1631510sRu<? super R> interfaceC1631510sRu, Publisher<? extends R> publisher) {
            this.downstream = interfaceC1631510sRu;
            this.other = publisher;
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super R> interfaceC1631510sRu) {
        this.b.subscribe(new AndThenPublisherSubscriber(interfaceC1631510sRu, this.c));
    }

    public CompletableAndThenPublisher(CompletableSource completableSource, Publisher<? extends R> publisher) {
        this.b = completableSource;
        this.c = publisher;
    }
}
