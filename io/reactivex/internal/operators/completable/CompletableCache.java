package io.reactivex.internal.operators.completable;

import X.InterfaceC1629260sOH;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class CompletableCache extends Completable implements InterfaceC1629260sOH {
    public static final InnerCompletableCache[] e = new InnerCompletableCache[0];
    public static final InnerCompletableCache[] f = new InnerCompletableCache[0];
    public final CompletableSource a;
    public final AtomicReference<InnerCompletableCache[]> b = new AtomicReference<>(e);
    public final AtomicBoolean c = new AtomicBoolean();
    public Throwable d;

    @Override // X.InterfaceC1629260sOH
    public final void onSubscribe(Disposable disposable) {
    }

    public final class InnerCompletableCache extends AtomicBoolean implements Disposable {
        public static final long serialVersionUID = 8943152917179642732L;
        public final InterfaceC1629260sOH downstream;

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return get();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (compareAndSet(false, true)) {
                CompletableCache.this.LIZIZ(this);
            }
        }

        public InnerCompletableCache(InterfaceC1629260sOH interfaceC1629260sOH) {
            this.downstream = interfaceC1629260sOH;
        }
    }

    @Override // X.InterfaceC1629260sOH
    public final void onComplete() {
        for (InnerCompletableCache innerCompletableCache : this.b.getAndSet(f)) {
            if (!innerCompletableCache.get()) {
                innerCompletableCache.downstream.onComplete();
            }
        }
    }

    public CompletableCache(CompletableSource completableSource) {
        this.a = completableSource;
    }

    public final void LIZIZ(InnerCompletableCache innerCompletableCache) {
        InnerCompletableCache[] innerCompletableCacheArr;
        while (true) {
            InnerCompletableCache[] innerCompletableCacheArr2 = this.b.get();
            int length = innerCompletableCacheArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (innerCompletableCacheArr2[i] != innerCompletableCache) {
                i++;
                if (i >= length) {
                    return;
                }
            }
            if (i >= 0) {
                if (length == 1) {
                    innerCompletableCacheArr = e;
                } else {
                    innerCompletableCacheArr = new InnerCompletableCache[length - 1];
                    System.arraycopy(innerCompletableCacheArr2, 0, innerCompletableCacheArr, 0, i);
                    System.arraycopy(innerCompletableCacheArr2, i + 1, innerCompletableCacheArr, i, (length - i) - 1);
                }
                AtomicReference<InnerCompletableCache[]> atomicReference = this.b;
                while (!atomicReference.compareAndSet(innerCompletableCacheArr2, innerCompletableCacheArr)) {
                    if (atomicReference.get() != innerCompletableCacheArr2) {
                        break;
                    }
                }
                return;
            }
            return;
        }
    }

    @Override // X.InterfaceC1629260sOH
    public final void onError(Throwable th) {
        this.d = th;
        for (InnerCompletableCache innerCompletableCache : this.b.getAndSet(f)) {
            if (!innerCompletableCache.get()) {
                innerCompletableCache.downstream.onError(th);
            }
        }
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
        InnerCompletableCache innerCompletableCache = new InnerCompletableCache(interfaceC1629260sOH);
        interfaceC1629260sOH.onSubscribe(innerCompletableCache);
        while (true) {
            InnerCompletableCache[] innerCompletableCacheArr = this.b.get();
            if (innerCompletableCacheArr == f) {
                Throwable th = this.d;
                if (th != null) {
                    interfaceC1629260sOH.onError(th);
                    return;
                } else {
                    interfaceC1629260sOH.onComplete();
                    return;
                }
            }
            int length = innerCompletableCacheArr.length;
            InnerCompletableCache[] innerCompletableCacheArr2 = new InnerCompletableCache[length + 1];
            System.arraycopy(innerCompletableCacheArr, 0, innerCompletableCacheArr2, 0, length);
            innerCompletableCacheArr2[length] = innerCompletableCache;
            AtomicReference<InnerCompletableCache[]> atomicReference = this.b;
            while (!atomicReference.compareAndSet(innerCompletableCacheArr, innerCompletableCacheArr2)) {
                if (atomicReference.get() != innerCompletableCacheArr) {
                    break;
                }
            }
            if (innerCompletableCache.isDisposed()) {
                LIZIZ(innerCompletableCache);
            }
            if (!this.c.compareAndSet(false, true)) {
                return;
            }
            this.a.subscribe(this);
            return;
        }
    }
}
