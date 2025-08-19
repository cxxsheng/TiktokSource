package io.reactivex.subjects;

import X.AbstractC1633080sUR;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class AsyncSubject<T> extends AbstractC1633080sUR<T> {
    public static final AsyncDisposable[] d = new AsyncDisposable[0];
    public static final AsyncDisposable[] e = new AsyncDisposable[0];
    public final AtomicReference<AsyncDisposable<T>[]> a = new AtomicReference<>(d);
    public Throwable b;
    public T c;

    public static final class AsyncDisposable<T> extends DeferredScalarDisposable<T> {
        public static final long serialVersionUID = 5629876084736248016L;
        public final AsyncSubject<T> parent;

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.Disposable
        public void dispose() {
            if (tryDispose()) {
                this.parent.LIZJ(this);
            }
        }

        public void onComplete() {
            if (!isDisposed()) {
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th) {
            if (isDisposed()) {
                RxJavaPlugins.LIZJ(th);
            } else {
                this.downstream.onError(th);
            }
        }

        public AsyncDisposable(Observer<? super T> observer, AsyncSubject<T> asyncSubject) {
            super(observer);
            this.parent = asyncSubject;
        }
    }

    @Override // X.AbstractC1633080sUR
    public final Throwable getThrowable() {
        if (this.a.get() == e) {
            return this.b;
        }
        return null;
    }

    public final T getValue() {
        if (this.a.get() == e) {
            return this.c;
        }
        return null;
    }

    @Override // X.AbstractC1633080sUR
    public final boolean hasObservers() {
        if (this.a.get().length != 0) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1633080sUR
    public final boolean hasComplete() {
        if (this.a.get() == e && this.b == null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1633080sUR
    public final boolean hasThrowable() {
        if (this.a.get() == e && this.b != null) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        AsyncDisposable<T>[] asyncDisposableArr = this.a.get();
        AsyncDisposable<T>[] asyncDisposableArr2 = e;
        if (asyncDisposableArr == asyncDisposableArr2) {
            return;
        }
        T t2 = this.c;
        AsyncDisposable<T>[] andSet = this.a.getAndSet(asyncDisposableArr2);
        int i = 0;
        if (t2 == null) {
            int length = andSet.length;
            while (i < length) {
                andSet[i].onComplete();
                i++;
            }
            return;
        }
        int length2 = andSet.length;
        while (i < length2) {
            andSet[i].complete(t2);
            i++;
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (this.a.get() == e) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        ObjectHelper.requireNonNull(t2, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.a.get() == e) {
            return;
        }
        this.c = t2;
    }

    public final void LIZJ(AsyncDisposable<T> asyncDisposable) {
        AsyncDisposable<T>[] asyncDisposableArr;
        while (true) {
            AsyncDisposable<T>[] asyncDisposableArr2 = this.a.get();
            int length = asyncDisposableArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (asyncDisposableArr2[i] != asyncDisposable) {
                i++;
                if (i >= length) {
                    return;
                }
            }
            if (i >= 0) {
                if (length == 1) {
                    asyncDisposableArr = d;
                } else {
                    asyncDisposableArr = new AsyncDisposable[length - 1];
                    System.arraycopy(asyncDisposableArr2, 0, asyncDisposableArr, 0, i);
                    System.arraycopy(asyncDisposableArr2, i + 1, asyncDisposableArr, i, (length - i) - 1);
                }
                AtomicReference<AsyncDisposable<T>[]> atomicReference = this.a;
                while (!atomicReference.compareAndSet(asyncDisposableArr2, asyncDisposableArr)) {
                    if (atomicReference.get() != asyncDisposableArr2) {
                        break;
                    }
                }
                return;
            }
            return;
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        ObjectHelper.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AsyncDisposable<T>[] asyncDisposableArr = this.a.get();
        AsyncDisposable<T>[] asyncDisposableArr2 = e;
        if (asyncDisposableArr == asyncDisposableArr2) {
            RxJavaPlugins.LIZJ(th);
            return;
        }
        this.c = null;
        this.b = th;
        AsyncDisposable<T>[] andSet = this.a.getAndSet(asyncDisposableArr2);
        for (AsyncDisposable<T> asyncDisposable : andSet) {
            asyncDisposable.onError(th);
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        AsyncDisposable<T> asyncDisposable = new AsyncDisposable<>(observer, this);
        observer.onSubscribe(asyncDisposable);
        while (true) {
            AsyncDisposable<T>[] asyncDisposableArr = this.a.get();
            if (asyncDisposableArr == e) {
                Throwable th = this.b;
                if (th != null) {
                    observer.onError(th);
                    return;
                }
                T t2 = this.c;
                if (t2 != null) {
                    asyncDisposable.complete(t2);
                    return;
                } else {
                    asyncDisposable.onComplete();
                    return;
                }
            }
            int length = asyncDisposableArr.length;
            AsyncDisposable<T>[] asyncDisposableArr2 = new AsyncDisposable[length + 1];
            System.arraycopy(asyncDisposableArr, 0, asyncDisposableArr2, 0, length);
            asyncDisposableArr2[length] = asyncDisposable;
            AtomicReference<AsyncDisposable<T>[]> atomicReference = this.a;
            while (!atomicReference.compareAndSet(asyncDisposableArr, asyncDisposableArr2)) {
                if (atomicReference.get() != asyncDisposableArr) {
                    break;
                }
            }
            if (!asyncDisposable.isDisposed()) {
                return;
            }
            LIZJ(asyncDisposable);
            return;
        }
    }
}
