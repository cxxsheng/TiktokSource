package io.reactivex.internal.operators.maybe;

import X.InterfaceC1629370sOS;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;

/* loaded from: classes27.dex */
public final class MaybeToObservable<T> extends Observable<T> {
    public final MaybeSource<T> a;

    public static final class MaybeToObservableObserver<T> extends DeferredScalarDisposable<T> implements InterfaceC1629370sOS<T> {
        public static final long serialVersionUID = 7603343402964826922L;
        public Disposable upstream;

        @Override // X.InterfaceC1629370sOS
        public void onComplete() {
            complete();
        }

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.Disposable
        public void dispose() {
            super.dispose();
            this.upstream.dispose();
        }

        public MaybeToObservableObserver(Observer<? super T> observer) {
            super(observer);
        }

        @Override // X.InterfaceC1629370sOS
        public void onError(Throwable th) {
            error(th);
        }

        @Override // X.InterfaceC1629370sOS
        public void onSuccess(T t2) {
            complete(t2);
        }

        @Override // X.InterfaceC1629370sOS
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public MaybeToObservable(Maybe maybe) {
        this.a = maybe;
    }

    public static <T> InterfaceC1629370sOS<T> LIZJ(Observer<? super T> observer) {
        return new MaybeToObservableObserver(observer);
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.a.LIZLLL(new MaybeToObservableObserver(observer));
    }
}
