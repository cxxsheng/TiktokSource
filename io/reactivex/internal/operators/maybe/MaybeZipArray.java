package io.reactivex.internal.operators.maybe;

import X.C1365170lWK;
import X.C1629850sPE;
import X.C19882812k3;
import X.InterfaceC1629370sOS;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class MaybeZipArray<T, R> extends Maybe<R> {
    public final MaybeSource<? extends T>[] a;
    public final Function<? super Object[], ? extends R> b;

    public static final class ZipMaybeObserver<T> extends AtomicReference<Disposable> implements InterfaceC1629370sOS<T> {
        public static final long serialVersionUID = 3323743579927613702L;
        public final int index;
        public final ZipCoordinator<T, ?> parent;

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // X.InterfaceC1629370sOS
        public void onComplete() {
            this.parent.innerComplete(this.index);
        }

        @Override // X.InterfaceC1629370sOS
        public void onSubscribe(Disposable disposable) {
            DisposableHelper.setOnce(this, disposable);
        }

        @Override // X.InterfaceC1629370sOS
        public void onError(Throwable th) {
            this.parent.innerError(th, this.index);
        }

        @Override // X.InterfaceC1629370sOS
        public void onSuccess(T t2) throws Throwable {
            this.parent.innerSuccess(t2, this.index);
        }

        public ZipMaybeObserver(ZipCoordinator<T, ?> zipCoordinator, int i) {
            this.parent = zipCoordinator;
            this.index = i;
        }
    }

    public static final class ZipCoordinator<T, R> extends AtomicInteger implements Disposable {
        public static final long serialVersionUID = -5556924161382950569L;
        public final InterfaceC1629370sOS<? super R> downstream;
        public final ZipMaybeObserver<T>[] observers;
        public final Object[] values;
        public final Function<? super Object[], ? extends R> zipper;

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            if (get() <= 0) {
                return true;
            }
            return false;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (getAndSet(0) > 0) {
                for (ZipMaybeObserver<T> zipMaybeObserver : this.observers) {
                    zipMaybeObserver.dispose();
                }
            }
        }

        public void innerComplete(int i) {
            if (getAndSet(0) > 0) {
                disposeExcept(i);
                this.downstream.onComplete();
            }
        }

        public void disposeExcept(int i) {
            ZipMaybeObserver<T>[] zipMaybeObserverArr = this.observers;
            int length = zipMaybeObserverArr.length;
            for (int i2 = 0; i2 < i; i2++) {
                zipMaybeObserverArr[i2].dispose();
            }
            while (true) {
                i++;
                if (i < length) {
                    zipMaybeObserverArr[i].dispose();
                } else {
                    return;
                }
            }
        }

        public void innerError(Throwable th, int i) {
            if (getAndSet(0) > 0) {
                disposeExcept(i);
                this.downstream.onError(th);
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }

        public void innerSuccess(T t2, int i) throws Throwable {
            this.values[i] = t2;
            if (decrementAndGet() == 0) {
                try {
                    R rApply = this.zipper.apply(this.values);
                    ObjectHelper.requireNonNull(rApply, "The zipper returned a null value");
                    this.downstream.onSuccess(rApply);
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    this.downstream.onError(th);
                }
            }
        }

        public ZipCoordinator(InterfaceC1629370sOS<? super R> interfaceC1629370sOS, int i, Function<? super Object[], ? extends R> function) {
            super(i);
            this.downstream = interfaceC1629370sOS;
            this.zipper = function;
            ZipMaybeObserver<T>[] zipMaybeObserverArr = new ZipMaybeObserver[i];
            for (int i2 = 0; i2 < i; i2++) {
                zipMaybeObserverArr[i2] = new ZipMaybeObserver<>(this, i2);
            }
            this.observers = zipMaybeObserverArr;
            this.values = new Object[i];
        }
    }

    @Override // io.reactivex.Maybe
    public final void LJIILJJIL(InterfaceC1629370sOS<? super R> interfaceC1629370sOS) {
        MaybeSource<? extends T>[] maybeSourceArr = this.a;
        int length = maybeSourceArr.length;
        if (length == 1) {
            maybeSourceArr[0].LIZLLL(new C1629850sPE(interfaceC1629370sOS, new Function<T, R>() { // from class: X.0sQu
                /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.lang.Object[]] */
                @Override // io.reactivex.functions.Function
                public final R apply(T t2) {
                    R rApply = this.a.b.apply(new Object[]{t2});
                    ObjectHelper.requireNonNull(rApply, "The zipper returned a null value");
                    return rApply;
                }
            }));
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(interfaceC1629370sOS, length, this.b);
        interfaceC1629370sOS.onSubscribe(zipCoordinator);
        for (int i = 0; i < length && !zipCoordinator.isDisposed(); i++) {
            MaybeSource<? extends T> maybeSource = maybeSourceArr[i];
            if (maybeSource == null) {
                zipCoordinator.innerError(new NullPointerException("One of the sources is null"), i);
                return;
            }
            maybeSource.LIZLLL(zipCoordinator.observers[i]);
        }
    }

    public MaybeZipArray(C1365170lWK c1365170lWK, MaybeSource[] maybeSourceArr) {
        this.a = maybeSourceArr;
        this.b = c1365170lWK;
    }
}
