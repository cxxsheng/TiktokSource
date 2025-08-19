package io.reactivex.internal.operators.observable;

import X.C1633820sVd;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ObservableCache<T> extends AbstractObservableWithUpstream<T, T> implements Observer<T> {
    public static final CacheDisposable[] j = new CacheDisposable[0];
    public static final CacheDisposable[] k = new CacheDisposable[0];
    public final AtomicBoolean a;
    public final int b;
    public final AtomicReference<CacheDisposable<T>[]> c;
    public volatile long d;
    public final C1633820sVd<T> e;
    public C1633820sVd<T> f;
    public int g;
    public Throwable h;
    public volatile boolean i;

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
    }

    public static final class CacheDisposable<T> extends AtomicInteger implements Disposable {
        public static final long serialVersionUID = 6770240836423125754L;
        public volatile boolean disposed;
        public final Observer<? super T> downstream;
        public long index;
        public C1633820sVd<T> node;
        public int offset;
        public final ObservableCache<T> parent;

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            CacheDisposable<T>[] cacheDisposableArr;
            if (!this.disposed) {
                this.disposed = true;
                ObservableCache<T> observableCache = this.parent;
                while (true) {
                    CacheDisposable<T>[] cacheDisposableArr2 = observableCache.c.get();
                    int length = cacheDisposableArr2.length;
                    if (length != 0) {
                        int i = 0;
                        while (cacheDisposableArr2[i] != this) {
                            i++;
                            if (i >= length) {
                                return;
                            }
                        }
                        if (i >= 0) {
                            if (length == 1) {
                                cacheDisposableArr = ObservableCache.j;
                            } else {
                                cacheDisposableArr = new CacheDisposable[length - 1];
                                System.arraycopy(cacheDisposableArr2, 0, cacheDisposableArr, 0, i);
                                System.arraycopy(cacheDisposableArr2, i + 1, cacheDisposableArr, i, (length - i) - 1);
                            }
                            AtomicReference<CacheDisposable<T>[]> atomicReference = observableCache.c;
                            while (!atomicReference.compareAndSet(cacheDisposableArr2, cacheDisposableArr)) {
                                if (atomicReference.get() != cacheDisposableArr2) {
                                    break;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }

        public CacheDisposable(Observer<? super T> observer, ObservableCache<T> observableCache) {
            this.downstream = observer;
            this.parent = observableCache;
            this.node = observableCache.e;
        }
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.i = true;
        for (CacheDisposable<T> cacheDisposable : this.c.getAndSet(k)) {
            LIZJ(cacheDisposable);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.h = th;
        this.i = true;
        for (CacheDisposable<T> cacheDisposable : this.c.getAndSet(k)) {
            LIZJ(cacheDisposable);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        int i = this.g;
        if (i == this.b) {
            C1633820sVd<T> c1633820sVd = new C1633820sVd<>(i);
            c1633820sVd.LIZ[0] = t2;
            this.g = 1;
            this.f.LIZIZ = c1633820sVd;
            this.f = c1633820sVd;
        } else {
            this.f.LIZ[i] = t2;
            this.g = i + 1;
        }
        this.d++;
        for (CacheDisposable<T> cacheDisposable : this.c.get()) {
            LIZJ(cacheDisposable);
        }
    }

    public final void LIZJ(CacheDisposable<T> cacheDisposable) {
        boolean z;
        if (cacheDisposable.getAndIncrement() != 0) {
            return;
        }
        long j2 = cacheDisposable.index;
        int i = cacheDisposable.offset;
        C1633820sVd<T> c1633820sVd = cacheDisposable.node;
        Observer<? super T> observer = cacheDisposable.downstream;
        int i2 = this.b;
        int iAddAndGet = 1;
        while (!cacheDisposable.disposed) {
            boolean z2 = this.i;
            if (this.d == j2) {
                z = true;
            } else {
                z = false;
            }
            if (z2) {
                if (z) {
                    cacheDisposable.node = null;
                    Throwable th = this.h;
                    if (th != null) {
                        observer.onError(th);
                        return;
                    } else {
                        observer.onComplete();
                        return;
                    }
                }
            } else if (z) {
                cacheDisposable.index = j2;
                cacheDisposable.offset = i;
                cacheDisposable.node = c1633820sVd;
                iAddAndGet = cacheDisposable.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            if (i == i2) {
                c1633820sVd = c1633820sVd.LIZIZ;
                i = 0;
            }
            observer.onNext(c1633820sVd.LIZ[i]);
            i++;
            j2++;
        }
        cacheDisposable.node = null;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        CacheDisposable<T> cacheDisposable = new CacheDisposable<>(observer, this);
        observer.onSubscribe(cacheDisposable);
        loop0: while (true) {
            CacheDisposable<T>[] cacheDisposableArr = this.c.get();
            if (cacheDisposableArr == k) {
                break;
            }
            int length = cacheDisposableArr.length;
            CacheDisposable<T>[] cacheDisposableArr2 = new CacheDisposable[length + 1];
            System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
            cacheDisposableArr2[length] = cacheDisposable;
            AtomicReference<CacheDisposable<T>[]> atomicReference = this.c;
            while (!atomicReference.compareAndSet(cacheDisposableArr, cacheDisposableArr2)) {
                if (atomicReference.get() != cacheDisposableArr) {
                    break;
                }
            }
            break loop0;
        }
        if (!this.a.get() && this.a.compareAndSet(false, true)) {
            this.source.subscribe(this);
        } else {
            LIZJ(cacheDisposable);
        }
    }

    public ObservableCache(int i, Observable observable) {
        super(observable);
        this.b = i;
        this.a = new AtomicBoolean();
        C1633820sVd<T> c1633820sVd = new C1633820sVd<>(i);
        this.e = c1633820sVd;
        this.f = c1633820sVd;
        this.c = new AtomicReference<>(j);
    }
}
