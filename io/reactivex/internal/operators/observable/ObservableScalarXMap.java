package io.reactivex.internal.operators.observable;

import X.C19882812k3;
import X.InterfaceC1630060sPZ;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes27.dex */
public final class ObservableScalarXMap {

    public static final class ScalarDisposable<T> extends AtomicInteger implements InterfaceC1630060sPZ<T>, Runnable {
        public static final long serialVersionUID = 3880992722410194083L;
        public CallbackRunnable _d_p;
        public final Observer<? super T> observer;
        public final T value;

        @Override // X.InterfaceC1630070sPa
        public void clear() {
            lazySet(3);
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            set(3);
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            if (get() == 3) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC1630070sPa
        public boolean isEmpty() {
            if (get() != 1) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC1630070sPa
        public T poll() {
            if (get() == 1) {
                lazySet(3);
                return this.value;
            }
            return null;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                this.observer.onNext(this.value);
                if (get() == 2) {
                    lazySet(3);
                    this.observer.onComplete();
                }
            }
        }

        @Override // X.InterfaceC1630070sPa
        public boolean offer(T t2) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // X.InterfaceC1632100sSr
        public int requestFusion(int i) {
            if ((i & 1) != 0) {
                lazySet(1);
                return 1;
            }
            return 0;
        }

        public ScalarDisposable(Observer<? super T> observer, T t2) {
            this.observer = observer;
            this.value = t2;
        }

        public boolean offer(T t2, T t3) {
            throw new UnsupportedOperationException("Should not be called!");
        }
    }

    public static boolean LIZ(Observer observer, Function function, ObservableSource observableSource) throws Throwable {
        if (observableSource instanceof Callable) {
            try {
                Object objCall = ((Callable) observableSource).call();
                if (objCall == null) {
                    EmptyDisposable.complete((Observer<?>) observer);
                    return true;
                }
                try {
                    Object objApply = function.apply(objCall);
                    ObjectHelper.requireNonNull(objApply, "The mapper returned a null ObservableSource");
                    ObservableSource observableSource2 = (ObservableSource) objApply;
                    if (observableSource2 instanceof Callable) {
                        try {
                            Object objCall2 = ((Callable) observableSource2).call();
                            if (objCall2 == null) {
                                EmptyDisposable.complete((Observer<?>) observer);
                                return true;
                            }
                            ScalarDisposable scalarDisposable = new ScalarDisposable(observer, objCall2);
                            observer.onSubscribe(scalarDisposable);
                            scalarDisposable.run();
                            return true;
                        } catch (Throwable th) {
                            C19882812k3.LIZ(th);
                            EmptyDisposable.error(th, (Observer<?>) observer);
                            return true;
                        }
                    }
                    observableSource2.subscribe(observer);
                    return true;
                } catch (Throwable th2) {
                    C19882812k3.LIZ(th2);
                    EmptyDisposable.error(th2, (Observer<?>) observer);
                    return true;
                }
            } catch (Throwable th3) {
                C19882812k3.LIZ(th3);
                EmptyDisposable.error(th3, (Observer<?>) observer);
                return true;
            }
        }
        return false;
    }
}
