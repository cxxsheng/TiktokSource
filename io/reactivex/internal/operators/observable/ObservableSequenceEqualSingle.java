package io.reactivex.internal.operators.observable;

import X.C1632780sTx;
import X.C1633000sUJ;
import X.C19882812k3;
import X.InterfaceC1358750lLy;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes27.dex */
public final class ObservableSequenceEqualSingle<T> extends Single<Boolean> implements InterfaceC1358750lLy<Boolean> {
    public final ObservableSource<? extends T> a;
    public final ObservableSource<? extends T> b;
    public final BiPredicate<? super T, ? super T> c;
    public final int d;

    public static final class EqualCoordinator<T> extends AtomicInteger implements Disposable {
        public static final long serialVersionUID = -6178010334400373240L;
        public volatile boolean cancelled;
        public final BiPredicate<? super T, ? super T> comparer;
        public final SingleObserver<? super Boolean> downstream;
        public final ObservableSource<? extends T> first;
        public final C1633000sUJ<T>[] observers;
        public final ArrayCompositeDisposable resources = new ArrayCompositeDisposable(2);
        public final ObservableSource<? extends T> second;
        public T v1;
        public T v2;

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void subscribe() {
            C1633000sUJ<T>[] c1633000sUJArr = this.observers;
            this.first.subscribe(c1633000sUJArr[0]);
            this.second.subscribe(c1633000sUJArr[1]);
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.resources.dispose();
                if (getAndIncrement() == 0) {
                    C1633000sUJ<T>[] c1633000sUJArr = this.observers;
                    c1633000sUJArr[0].b.clear();
                    c1633000sUJArr[1].b.clear();
                }
            }
        }

        public void drain() {
            boolean z;
            boolean z2;
            Throwable th;
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            C1633000sUJ<T>[] c1633000sUJArr = this.observers;
            C1633000sUJ<T> c1633000sUJ = c1633000sUJArr[0];
            C1632780sTx<T> c1632780sTx = c1633000sUJ.b;
            C1633000sUJ<T> c1633000sUJ2 = c1633000sUJArr[1];
            C1632780sTx<T> c1632780sTx2 = c1633000sUJ2.b;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                boolean z3 = c1633000sUJ.d;
                if (z3 && (th2 = c1633000sUJ.e) != null) {
                    cancel(c1632780sTx, c1632780sTx2);
                    this.downstream.onError(th2);
                    return;
                }
                boolean z4 = c1633000sUJ2.d;
                if (z4 && (th = c1633000sUJ2.e) != null) {
                    cancel(c1632780sTx, c1632780sTx2);
                    this.downstream.onError(th);
                    return;
                }
                if (this.v1 == null) {
                    this.v1 = c1632780sTx.poll();
                }
                if (this.v1 == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.v2 == null) {
                    this.v2 = c1632780sTx2.poll();
                }
                T t2 = this.v2;
                if (t2 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z3 && z4) {
                    if (z) {
                        if (z2) {
                            this.downstream.onSuccess(Boolean.TRUE);
                            return;
                        }
                    } else if (z != z2) {
                    }
                    cancel(c1632780sTx, c1632780sTx2);
                    this.downstream.onSuccess(Boolean.FALSE);
                    return;
                }
                if (!z && !z2) {
                    try {
                        if (this.comparer.test(this.v1, t2)) {
                            this.v1 = null;
                            this.v2 = null;
                        } else {
                            cancel(c1632780sTx, c1632780sTx2);
                            this.downstream.onSuccess(Boolean.FALSE);
                            return;
                        }
                    } catch (Throwable th3) {
                        C19882812k3.LIZ(th3);
                        cancel(c1632780sTx, c1632780sTx2);
                        this.downstream.onError(th3);
                        return;
                    }
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            c1632780sTx.clear();
            c1632780sTx2.clear();
        }

        public boolean setDisposable(Disposable disposable, int i) {
            return this.resources.setResource(i, disposable);
        }

        public void cancel(C1632780sTx<T> c1632780sTx, C1632780sTx<T> c1632780sTx2) {
            this.cancelled = true;
            c1632780sTx.clear();
            c1632780sTx2.clear();
        }

        public EqualCoordinator(SingleObserver<? super Boolean> singleObserver, int i, ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2, BiPredicate<? super T, ? super T> biPredicate) {
            this.downstream = singleObserver;
            this.first = observableSource;
            this.second = observableSource2;
            this.comparer = biPredicate;
            this.observers = new C1633000sUJ[]{new C1633000sUJ<>(this, 0, i), new C1633000sUJ<>(this, 1, i)};
        }
    }

    @Override // X.InterfaceC1358750lLy
    public final Observable<Boolean> LIZJ() {
        ObservableSequenceEqual observableSequenceEqual = new ObservableSequenceEqual(this.a, this.b, this.c, this.d);
        RxJavaPlugins.onAssembly(observableSequenceEqual);
        return observableSequenceEqual;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Boolean> singleObserver) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(singleObserver, this.d, this.a, this.b, this.c);
        singleObserver.onSubscribe(equalCoordinator);
        equalCoordinator.subscribe();
    }

    public ObservableSequenceEqualSingle(ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2, BiPredicate<? super T, ? super T> biPredicate, int i) {
        this.a = observableSource;
        this.b = observableSource2;
        this.c = biPredicate;
        this.d = i;
    }
}
