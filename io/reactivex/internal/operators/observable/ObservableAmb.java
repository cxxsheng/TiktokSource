package io.reactivex.internal.operators.observable;

import X.C1633200sUd;
import X.C19882812k3;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ObservableAmb<T> extends Observable<T> {
    public final ObservableSource<? extends T>[] a;
    public final Iterable<? extends ObservableSource<? extends T>> b;

    public static final class AmbInnerObserver<T> extends AtomicReference<Disposable> implements Observer<T> {
        public static final long serialVersionUID = -1185974347409665484L;
        public final Observer<? super T> downstream;
        public final int index;
        public final C1633200sUd<T> parent;
        public boolean won;

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.won) {
                this.downstream.onComplete();
            } else {
                if (!this.parent.LIZ(this.index)) {
                    return;
                }
                this.won = true;
                this.downstream.onComplete();
            }
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            DisposableHelper.setOnce(this, disposable);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.won) {
                this.downstream.onError(th);
            } else if (this.parent.LIZ(this.index)) {
                this.won = true;
                this.downstream.onError(th);
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(T t2) {
            if (this.won) {
                this.downstream.onNext(t2);
            } else if (this.parent.LIZ(this.index)) {
                this.won = true;
                this.downstream.onNext(t2);
            } else {
                get().dispose();
            }
        }

        public AmbInnerObserver(C1633200sUd<T> c1633200sUd, int i, Observer<? super T> observer) {
            this.parent = c1633200sUd;
            this.index = i;
            this.downstream = observer;
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) throws Throwable {
        int length;
        ObservableSource<? extends T>[] observableSourceArr = this.a;
        if (observableSourceArr == null) {
            observableSourceArr = new Observable[8];
            try {
                length = 0;
                for (ObservableSource<? extends T> observableSource : this.b) {
                    if (observableSource == null) {
                        EmptyDisposable.error(new NullPointerException("One of the sources is null"), observer);
                        return;
                    }
                    if (length == observableSourceArr.length) {
                        ObservableSource<? extends T>[] observableSourceArr2 = new ObservableSource[(length >> 2) + length];
                        System.arraycopy(observableSourceArr, 0, observableSourceArr2, 0, length);
                        observableSourceArr = observableSourceArr2;
                    }
                    observableSourceArr[length] = observableSource;
                    length++;
                }
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                EmptyDisposable.error(th, observer);
                return;
            }
        } else {
            length = observableSourceArr.length;
        }
        if (length == 0) {
            EmptyDisposable.complete(observer);
            return;
        }
        if (length == 1) {
            observableSourceArr[0].subscribe(observer);
            return;
        }
        C1633200sUd c1633200sUd = new C1633200sUd(observer, length);
        AmbInnerObserver<T>[] ambInnerObserverArr = c1633200sUd.b;
        int length2 = ambInnerObserverArr.length;
        int i = 0;
        while (i < length2) {
            int i2 = i + 1;
            ambInnerObserverArr[i] = new AmbInnerObserver<>(c1633200sUd, i2, c1633200sUd.a);
            i = i2;
        }
        c1633200sUd.c.lazySet(0);
        c1633200sUd.a.onSubscribe(c1633200sUd);
        for (int i3 = 0; i3 < length2 && c1633200sUd.c.get() == 0; i3++) {
            observableSourceArr[i3].subscribe(ambInnerObserverArr[i3]);
        }
    }

    public ObservableAmb(ObservableSource<? extends T>[] observableSourceArr, Iterable<? extends ObservableSource<? extends T>> iterable) {
        this.a = observableSourceArr;
        this.b = iterable;
    }
}
