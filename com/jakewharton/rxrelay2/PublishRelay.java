package com.jakewharton.rxrelay2;

import X.AbstractC359300Dw5;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class PublishRelay<T> extends AbstractC359300Dw5<T> {
    public static final PublishDisposable[] b = new PublishDisposable[0];
    public final AtomicReference<PublishDisposable<T>[]> a = new AtomicReference<>(b);

    public static final class PublishDisposable<T> extends AtomicBoolean implements Disposable {
        public static final long serialVersionUID = 3562861878281475070L;
        public final Observer<? super T> downstream;
        public final PublishRelay<T> parent;

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return get();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.parent.LIZJ(this);
            }
        }

        public void onNext(T t2) {
            if (!get()) {
                this.downstream.onNext(t2);
            }
        }

        public PublishDisposable(Observer<? super T> observer, PublishRelay<T> publishRelay) {
            this.downstream = observer;
            this.parent = publishRelay;
        }
    }

    @Override // X.AbstractC359300Dw5, io.reactivex.functions.Consumer
    public final void accept(T t2) {
        if (t2 != null) {
            for (PublishDisposable<T> publishDisposable : this.a.get()) {
                publishDisposable.onNext(t2);
            }
            return;
        }
        throw new NullPointerException("value == null");
    }

    public final void LIZJ(PublishDisposable<T> publishDisposable) {
        while (true) {
            PublishDisposable<T>[] publishDisposableArr = this.a.get();
            PublishDisposable<T>[] publishDisposableArr2 = b;
            if (publishDisposableArr == publishDisposableArr2) {
                return;
            }
            int length = publishDisposableArr.length;
            for (int i = 0; i < length; i++) {
                if (publishDisposableArr[i] == publishDisposable) {
                    if (i >= 0) {
                        if (length != 1) {
                            publishDisposableArr2 = new PublishDisposable[length - 1];
                            System.arraycopy(publishDisposableArr, 0, publishDisposableArr2, 0, i);
                            System.arraycopy(publishDisposableArr, i + 1, publishDisposableArr2, i, (length - i) - 1);
                        }
                        AtomicReference<PublishDisposable<T>[]> atomicReference = this.a;
                        while (!atomicReference.compareAndSet(publishDisposableArr, publishDisposableArr2)) {
                            if (atomicReference.get() != publishDisposableArr) {
                                break;
                            }
                        }
                        return;
                    }
                    return;
                }
            }
            return;
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        PublishDisposable<T> publishDisposable = new PublishDisposable<>(observer, this);
        observer.onSubscribe(publishDisposable);
        loop0: while (true) {
            PublishDisposable<T>[] publishDisposableArr = this.a.get();
            int length = publishDisposableArr.length;
            PublishDisposable<T>[] publishDisposableArr2 = new PublishDisposable[length + 1];
            System.arraycopy(publishDisposableArr, 0, publishDisposableArr2, 0, length);
            publishDisposableArr2[length] = publishDisposable;
            AtomicReference<PublishDisposable<T>[]> atomicReference = this.a;
            while (!atomicReference.compareAndSet(publishDisposableArr, publishDisposableArr2)) {
                if (atomicReference.get() != publishDisposableArr) {
                    break;
                }
            }
        }
        if (publishDisposable.isDisposed()) {
            LIZJ(publishDisposable);
        }
    }
}
