package io.reactivex.internal.operators.observable;

import X.C1633210sUe;
import X.C19882812k3;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes27.dex */
public final class ObservableZip<T, R> extends Observable<R> {
    public final ObservableSource<? extends T>[] a;
    public final Iterable<? extends ObservableSource<? extends T>> b;
    public final Function<? super Object[], ? extends R> c;
    public final int d;
    public final boolean e;

    public static final class ZipCoordinator<T, R> extends AtomicInteger implements Disposable {
        public static final long serialVersionUID = 2983708048395377667L;
        public volatile boolean cancelled;
        public final boolean delayError;
        public final Observer<? super R> downstream;
        public final C1633210sUe<T, R>[] observers;
        public final T[] row;
        public final Function<? super Object[], ? extends R> zipper;

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void cancel() {
            clear();
            cancelSources();
        }

        public void cancelSources() {
            for (C1633210sUe<T, R> c1633210sUe : this.observers) {
                DisposableHelper.dispose(c1633210sUe.e);
            }
        }

        public void clear() {
            for (C1633210sUe<T, R> c1633210sUe : this.observers) {
                c1633210sUe.b.clear();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                cancelSources();
                if (getAndIncrement() == 0) {
                    clear();
                }
            }
        }

        public void drain() {
            Throwable th;
            boolean z;
            if (getAndIncrement() != 0) {
                return;
            }
            C1633210sUe<T, R>[] c1633210sUeArr = this.observers;
            Observer<? super R> observer = this.downstream;
            T[] tArr = this.row;
            boolean z2 = this.delayError;
            int iAddAndGet = 1;
            while (true) {
                int i = 0;
                int i2 = 0;
                for (C1633210sUe<T, R> c1633210sUe : c1633210sUeArr) {
                    if (tArr[i2] == null) {
                        boolean z3 = c1633210sUe.c;
                        T tPoll = c1633210sUe.b.poll();
                        if (tPoll == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (checkTerminated(z3, z, observer, z2, c1633210sUe)) {
                            return;
                        }
                        if (!z) {
                            tArr[i2] = tPoll;
                        } else {
                            i++;
                        }
                    } else if (c1633210sUe.c && !z2 && (th = c1633210sUe.d) != null) {
                        cancel();
                        observer.onError(th);
                        return;
                    }
                    i2++;
                }
                if (i != 0) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        R rApply = this.zipper.apply(tArr.clone());
                        ObjectHelper.requireNonNull(rApply, "The zipper returned a null value");
                        observer.onNext(rApply);
                        Arrays.fill(tArr, (Object) null);
                    } catch (Throwable th2) {
                        C19882812k3.LIZ(th2);
                        cancel();
                        observer.onError(th2);
                        return;
                    }
                }
            }
        }

        public void subscribe(ObservableSource<? extends T>[] observableSourceArr, int i) {
            C1633210sUe<T, R>[] c1633210sUeArr = this.observers;
            int length = c1633210sUeArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                c1633210sUeArr[i2] = new C1633210sUe<>(this, i);
            }
            lazySet(0);
            this.downstream.onSubscribe(this);
            for (int i3 = 0; i3 < length && !this.cancelled; i3++) {
                observableSourceArr[i3].subscribe(c1633210sUeArr[i3]);
            }
        }

        public ZipCoordinator(Observer<? super R> observer, Function<? super Object[], ? extends R> function, int i, boolean z) {
            this.downstream = observer;
            this.zipper = function;
            this.observers = new C1633210sUe[i];
            this.row = (T[]) new Object[i];
            this.delayError = z;
        }

        public boolean checkTerminated(boolean z, boolean z2, Observer<? super R> observer, boolean z3, C1633210sUe<?, ?> c1633210sUe) {
            if (this.cancelled) {
                cancel();
                return true;
            }
            if (z) {
                if (z3) {
                    if (z2) {
                        Throwable th = c1633210sUe.d;
                        cancel();
                        if (th != null) {
                            observer.onError(th);
                            return true;
                        }
                        observer.onComplete();
                        return true;
                    }
                    return false;
                }
                Throwable th2 = c1633210sUe.d;
                if (th2 != null) {
                    cancel();
                    observer.onError(th2);
                    return true;
                }
                if (z2) {
                    cancel();
                    observer.onComplete();
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        int length;
        ObservableSource<? extends T>[] observableSourceArr = this.a;
        if (observableSourceArr == null) {
            observableSourceArr = new Observable[8];
            length = 0;
            for (ObservableSource<? extends T> observableSource : this.b) {
                if (length == observableSourceArr.length) {
                    ObservableSource<? extends T>[] observableSourceArr2 = new ObservableSource[(length >> 2) + length];
                    System.arraycopy(observableSourceArr, 0, observableSourceArr2, 0, length);
                    observableSourceArr = observableSourceArr2;
                }
                observableSourceArr[length] = observableSource;
                length++;
            }
        } else {
            length = observableSourceArr.length;
        }
        if (length == 0) {
            EmptyDisposable.complete(observer);
        } else {
            new ZipCoordinator(observer, this.c, length, this.e).subscribe(observableSourceArr, this.d);
        }
    }

    public ObservableZip(ObservableSource<? extends T>[] observableSourceArr, Iterable<? extends ObservableSource<? extends T>> iterable, Function<? super Object[], ? extends R> function, int i, boolean z) {
        this.a = observableSourceArr;
        this.b = iterable;
        this.c = function;
        this.d = i;
        this.e = z;
    }
}
