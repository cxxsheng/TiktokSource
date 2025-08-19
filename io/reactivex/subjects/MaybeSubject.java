package io.reactivex.subjects;

import X.InterfaceC1629370sOS;
import io.reactivex.Maybe;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class MaybeSubject<T> extends Maybe<T> implements InterfaceC1629370sOS<T> {
    public static final MaybeDisposable[] e = new MaybeDisposable[0];
    public static final MaybeDisposable[] f = new MaybeDisposable[0];
    public T c;
    public Throwable d;
    public final AtomicBoolean b = new AtomicBoolean();
    public final AtomicReference<MaybeDisposable<T>[]> a = new AtomicReference<>(e);

    @CheckReturnValue
    public static <T> MaybeSubject<T> create() {
        return new MaybeSubject<>();
    }

    public static final class MaybeDisposable<T> extends AtomicReference<MaybeSubject<T>> implements Disposable {
        public static final long serialVersionUID = -7650903191002190468L;
        public final InterfaceC1629370sOS<? super T> downstream;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            MaybeSubject<T> andSet = getAndSet(null);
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

        public MaybeDisposable(InterfaceC1629370sOS<? super T> interfaceC1629370sOS, MaybeSubject<T> maybeSubject) {
            this.downstream = interfaceC1629370sOS;
            lazySet(maybeSubject);
        }
    }

    @Override // X.InterfaceC1629370sOS
    public final void onComplete() {
        if (this.b.compareAndSet(false, true)) {
            for (MaybeDisposable<T> maybeDisposable : this.a.getAndSet(f)) {
                maybeDisposable.downstream.onComplete();
            }
        }
    }

    @Override // X.InterfaceC1629370sOS
    public final void onSubscribe(Disposable disposable) {
        if (this.a.get() == f) {
            disposable.dispose();
        }
    }

    public final void LJIIZILJ(MaybeDisposable<T> maybeDisposable) {
        MaybeDisposable<T>[] maybeDisposableArr;
        while (true) {
            MaybeDisposable<T>[] maybeDisposableArr2 = this.a.get();
            int length = maybeDisposableArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (maybeDisposableArr2[i] != maybeDisposable) {
                i++;
                if (i >= length) {
                    return;
                }
            }
            if (i >= 0) {
                if (length == 1) {
                    maybeDisposableArr = e;
                } else {
                    maybeDisposableArr = new MaybeDisposable[length - 1];
                    System.arraycopy(maybeDisposableArr2, 0, maybeDisposableArr, 0, i);
                    System.arraycopy(maybeDisposableArr2, i + 1, maybeDisposableArr, i, (length - i) - 1);
                }
                AtomicReference<MaybeDisposable<T>[]> atomicReference = this.a;
                while (!atomicReference.compareAndSet(maybeDisposableArr2, maybeDisposableArr)) {
                    if (atomicReference.get() != maybeDisposableArr2) {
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
        ObjectHelper.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.b.compareAndSet(false, true)) {
            this.d = th;
            for (MaybeDisposable<T> maybeDisposable : this.a.getAndSet(f)) {
                maybeDisposable.downstream.onError(th);
            }
            return;
        }
        RxJavaPlugins.LIZJ(th);
    }

    @Override // X.InterfaceC1629370sOS
    public void onSuccess(T t2) {
        ObjectHelper.requireNonNull(t2, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.b.compareAndSet(false, true)) {
            this.c = t2;
            for (MaybeDisposable<T> maybeDisposable : this.a.getAndSet(f)) {
                maybeDisposable.downstream.onSuccess(t2);
            }
        }
    }

    @Override // io.reactivex.Maybe
    public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        MaybeDisposable<T> maybeDisposable = new MaybeDisposable<>(interfaceC1629370sOS, this);
        interfaceC1629370sOS.onSubscribe(maybeDisposable);
        while (true) {
            MaybeDisposable<T>[] maybeDisposableArr = this.a.get();
            if (maybeDisposableArr == f) {
                Throwable th = this.d;
                if (th != null) {
                    interfaceC1629370sOS.onError(th);
                    return;
                }
                T t2 = this.c;
                if (t2 == null) {
                    interfaceC1629370sOS.onComplete();
                    return;
                } else {
                    interfaceC1629370sOS.onSuccess(t2);
                    return;
                }
            }
            int length = maybeDisposableArr.length;
            MaybeDisposable<T>[] maybeDisposableArr2 = new MaybeDisposable[length + 1];
            System.arraycopy(maybeDisposableArr, 0, maybeDisposableArr2, 0, length);
            maybeDisposableArr2[length] = maybeDisposable;
            AtomicReference<MaybeDisposable<T>[]> atomicReference = this.a;
            while (!atomicReference.compareAndSet(maybeDisposableArr, maybeDisposableArr2)) {
                if (atomicReference.get() != maybeDisposableArr) {
                    break;
                }
            }
            if (!maybeDisposable.isDisposed()) {
                return;
            }
            LJIIZILJ(maybeDisposable);
            return;
        }
    }
}
