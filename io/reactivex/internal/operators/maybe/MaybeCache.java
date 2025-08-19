package io.reactivex.internal.operators.maybe;

import X.InterfaceC1629370sOS;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class MaybeCache<T> extends Maybe<T> implements InterfaceC1629370sOS<T> {
    public static final CacheDisposable[] e = new CacheDisposable[0];
    public static final CacheDisposable[] f = new CacheDisposable[0];
    public final AtomicReference<MaybeSource<T>> a;
    public final AtomicReference<CacheDisposable<T>[]> b = new AtomicReference<>(e);
    public T c;
    public Throwable d;

    @Override // X.InterfaceC1629370sOS
    public final void onSubscribe(Disposable disposable) {
    }

    public static final class CacheDisposable<T> extends AtomicReference<MaybeCache<T>> implements Disposable {
        public static final long serialVersionUID = -5791853038359966195L;
        public final InterfaceC1629370sOS<? super T> downstream;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            MaybeCache<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.LJIIZILJ(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            if (get() == null) {
                return true;
            }
            return false;
        }

        public CacheDisposable(InterfaceC1629370sOS<? super T> interfaceC1629370sOS, MaybeCache<T> maybeCache) {
            super(maybeCache);
            this.downstream = interfaceC1629370sOS;
        }
    }

    @Override // X.InterfaceC1629370sOS
    public final void onComplete() {
        for (CacheDisposable<T> cacheDisposable : this.b.getAndSet(f)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.downstream.onComplete();
            }
        }
    }

    public MaybeCache(MaybeSource<T> maybeSource) {
        this.a = new AtomicReference<>(maybeSource);
    }

    public final void LJIIZILJ(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        while (true) {
            CacheDisposable<T>[] cacheDisposableArr2 = this.b.get();
            int length = cacheDisposableArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (cacheDisposableArr2[i] != cacheDisposable) {
                i++;
                if (i >= length) {
                    return;
                }
            }
            if (i >= 0) {
                if (length == 1) {
                    cacheDisposableArr = e;
                } else {
                    cacheDisposableArr = new CacheDisposable[length - 1];
                    System.arraycopy(cacheDisposableArr2, 0, cacheDisposableArr, 0, i);
                    System.arraycopy(cacheDisposableArr2, i + 1, cacheDisposableArr, i, (length - i) - 1);
                }
                AtomicReference<CacheDisposable<T>[]> atomicReference = this.b;
                while (!atomicReference.compareAndSet(cacheDisposableArr2, cacheDisposableArr)) {
                    if (atomicReference.get() != cacheDisposableArr2) {
                        break;
                    }
                }
                return;
            }
            return;
        }
    }

    @Override // X.InterfaceC1629370sOS
    public final void onError(Throwable th) {
        this.d = th;
        for (CacheDisposable<T> cacheDisposable : this.b.getAndSet(f)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.downstream.onError(th);
            }
        }
    }

    @Override // X.InterfaceC1629370sOS
    public final void onSuccess(T t2) {
        this.c = t2;
        for (CacheDisposable<T> cacheDisposable : this.b.getAndSet(f)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.downstream.onSuccess(t2);
            }
        }
    }

    @Override // io.reactivex.Maybe
    public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        CacheDisposable<T> cacheDisposable = new CacheDisposable<>(interfaceC1629370sOS, this);
        interfaceC1629370sOS.onSubscribe(cacheDisposable);
        while (true) {
            CacheDisposable<T>[] cacheDisposableArr = this.b.get();
            if (cacheDisposableArr == f) {
                if (!cacheDisposable.isDisposed()) {
                    Throwable th = this.d;
                    if (th != null) {
                        interfaceC1629370sOS.onError(th);
                        return;
                    }
                    T t2 = this.c;
                    if (t2 != null) {
                        interfaceC1629370sOS.onSuccess(t2);
                        return;
                    } else {
                        interfaceC1629370sOS.onComplete();
                        return;
                    }
                }
                return;
            }
            int length = cacheDisposableArr.length;
            CacheDisposable<T>[] cacheDisposableArr2 = new CacheDisposable[length + 1];
            System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
            cacheDisposableArr2[length] = cacheDisposable;
            AtomicReference<CacheDisposable<T>[]> atomicReference = this.b;
            while (!atomicReference.compareAndSet(cacheDisposableArr, cacheDisposableArr2)) {
                if (atomicReference.get() != cacheDisposableArr) {
                    break;
                }
            }
            if (cacheDisposable.isDisposed()) {
                LJIIZILJ(cacheDisposable);
                return;
            }
            MaybeSource<T> andSet = this.a.getAndSet(null);
            if (andSet != null) {
                andSet.LIZLLL(this);
                return;
            }
            return;
        }
    }
}
