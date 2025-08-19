package io.reactivex.internal.operators.observable;

import X.C1633020sUL;
import X.C19882812k3;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.ObservableWithLatestFrom;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ObservableWithLatestFrom<T, U, R> extends AbstractObservableWithUpstream<T, R> {
    public final BiFunction<? super T, ? super U, ? extends R> a;
    public final ObservableSource<? extends U> b;

    public static final class WithLatestFromObserver<T, U, R> extends AtomicReference<U> implements Observer<T>, Disposable {
        public static final long serialVersionUID = -312246233408980075L;
        public final BiFunction<? super T, ? super U, ? extends R> combiner;
        public final Observer<? super R> downstream;
        public final AtomicReference<Disposable> upstream = new AtomicReference<>();
        public final AtomicReference<Disposable> other = new AtomicReference<>();

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this.other);
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            DisposableHelper.dispose(this.other);
            this.downstream.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            DisposableHelper.setOnce(this.upstream, disposable);
        }

        public boolean setOther(Disposable disposable) {
            return DisposableHelper.setOnce(this.other, disposable);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            DisposableHelper.dispose(this.other);
            this.downstream.onError(th);
        }

        public void otherError(Throwable th) {
            DisposableHelper.dispose(this.upstream);
            this.downstream.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(T t2) throws Throwable {
            U u = get();
            if (u != null) {
                try {
                    R rApply = this.combiner.apply(t2, u);
                    ObjectHelper.requireNonNull(rApply, "The combiner returned a null value");
                    this.downstream.onNext(rApply);
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    dispose();
                    this.downstream.onError(th);
                }
            }
        }

        public WithLatestFromObserver(Observer<? super R> observer, BiFunction<? super T, ? super U, ? extends R> biFunction) {
            this.downstream = observer;
            this.combiner = biFunction;
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        C1633020sUL c1633020sUL = new C1633020sUL(observer);
        final WithLatestFromObserver withLatestFromObserver = new WithLatestFromObserver(c1633020sUL, this.a);
        c1633020sUL.onSubscribe(withLatestFromObserver);
        this.b.subscribe(new Observer<U>(withLatestFromObserver) { // from class: X.0sTy
            public final ObservableWithLatestFrom.WithLatestFromObserver<T, U, R> a;

            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            {
                this.a = withLatestFromObserver;
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                this.a.otherError(th);
            }

            @Override // io.reactivex.Observer
            public final void onNext(U u) {
                this.a.lazySet(u);
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
                this.a.setOther(disposable);
            }
        });
        this.source.subscribe(withLatestFromObserver);
    }

    public ObservableWithLatestFrom(ObservableSource observableSource, ObservableSource observableSource2, BiFunction biFunction) {
        super(observableSource);
        this.a = biFunction;
        this.b = observableSource2;
    }
}
