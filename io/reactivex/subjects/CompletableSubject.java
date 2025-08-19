package io.reactivex.subjects;

import X.InterfaceC1629260sOH;
import io.reactivex.Completable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class CompletableSubject extends Completable implements InterfaceC1629260sOH {
    public static final CompletableDisposable[] d = new CompletableDisposable[0];
    public static final CompletableDisposable[] e = new CompletableDisposable[0];
    public Throwable c;
    public final AtomicBoolean b = new AtomicBoolean();
    public final AtomicReference<CompletableDisposable[]> a = new AtomicReference<>(d);

    public static final class CompletableDisposable extends AtomicReference<CompletableSubject> implements Disposable {
        public static final long serialVersionUID = -7650903191002190468L;
        public final InterfaceC1629260sOH downstream;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            CompletableSubject andSet = getAndSet(null);
            if (andSet != null) {
                andSet.LIZLLL(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            if (get() == null) {
                return true;
            }
            return false;
        }

        public CompletableDisposable(InterfaceC1629260sOH interfaceC1629260sOH, CompletableSubject completableSubject) {
            this.downstream = interfaceC1629260sOH;
            lazySet(completableSubject);
        }
    }

    public final boolean LIZIZ() {
        if (this.a.get() == e && this.c == null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1629260sOH
    public final void onComplete() {
        if (this.b.compareAndSet(false, true)) {
            for (CompletableDisposable completableDisposable : this.a.getAndSet(e)) {
                completableDisposable.downstream.onComplete();
            }
        }
    }

    @Override // X.InterfaceC1629260sOH
    public final void onSubscribe(Disposable disposable) {
        if (this.a.get() == e) {
            disposable.dispose();
        }
    }

    public final void LIZLLL(CompletableDisposable completableDisposable) {
        CompletableDisposable[] completableDisposableArr;
        while (true) {
            CompletableDisposable[] completableDisposableArr2 = this.a.get();
            int length = completableDisposableArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (completableDisposableArr2[i] != completableDisposable) {
                i++;
                if (i >= length) {
                    return;
                }
            }
            if (i >= 0) {
                if (length == 1) {
                    completableDisposableArr = d;
                } else {
                    completableDisposableArr = new CompletableDisposable[length - 1];
                    System.arraycopy(completableDisposableArr2, 0, completableDisposableArr, 0, i);
                    System.arraycopy(completableDisposableArr2, i + 1, completableDisposableArr, i, (length - i) - 1);
                }
                AtomicReference<CompletableDisposable[]> atomicReference = this.a;
                while (!atomicReference.compareAndSet(completableDisposableArr2, completableDisposableArr)) {
                    if (atomicReference.get() != completableDisposableArr2) {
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
        ObjectHelper.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.b.compareAndSet(false, true)) {
            this.c = th;
            for (CompletableDisposable completableDisposable : this.a.getAndSet(e)) {
                completableDisposable.downstream.onError(th);
            }
            return;
        }
        RxJavaPlugins.LIZJ(th);
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
        CompletableDisposable completableDisposable = new CompletableDisposable(interfaceC1629260sOH, this);
        interfaceC1629260sOH.onSubscribe(completableDisposable);
        while (true) {
            CompletableDisposable[] completableDisposableArr = this.a.get();
            if (completableDisposableArr == e) {
                Throwable th = this.c;
                if (th != null) {
                    interfaceC1629260sOH.onError(th);
                    return;
                } else {
                    interfaceC1629260sOH.onComplete();
                    return;
                }
            }
            int length = completableDisposableArr.length;
            CompletableDisposable[] completableDisposableArr2 = new CompletableDisposable[length + 1];
            System.arraycopy(completableDisposableArr, 0, completableDisposableArr2, 0, length);
            completableDisposableArr2[length] = completableDisposable;
            AtomicReference<CompletableDisposable[]> atomicReference = this.a;
            while (!atomicReference.compareAndSet(completableDisposableArr, completableDisposableArr2)) {
                if (atomicReference.get() != completableDisposableArr) {
                    break;
                }
            }
            if (!completableDisposable.isDisposed()) {
                return;
            }
            LIZLLL(completableDisposable);
            return;
        }
    }
}
