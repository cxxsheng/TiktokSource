package io.reactivex.internal.operators.maybe;

import X.InterfaceC1629370sOS;
import X.InterfaceC1631510sRu;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;

/* loaded from: classes27.dex */
public final class MaybeToFlowable<T> extends Flowable<T> {
    public final MaybeSource<T> b;

    public static final class MaybeToFlowableSubscriber<T> extends DeferredScalarSubscription<T> implements InterfaceC1629370sOS<T> {
        public static final long serialVersionUID = 7603343402964826922L;
        public Disposable upstream;

        @Override // X.InterfaceC1629370sOS
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.upstream.dispose();
        }

        public MaybeToFlowableSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
            super(interfaceC1631510sRu);
        }

        @Override // X.InterfaceC1629370sOS
        public void onSuccess(T t2) {
            complete(t2);
        }

        @Override // X.InterfaceC1629370sOS
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // X.InterfaceC1629370sOS
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public MaybeToFlowable(Maybe maybe) {
        this.b = maybe;
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.b.LIZLLL(new MaybeToFlowableSubscriber(interfaceC1631510sRu));
    }
}
