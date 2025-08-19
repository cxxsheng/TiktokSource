package io.reactivex.internal.operators.observable;

import X.C1632780sTx;
import X.C1632990sUI;
import X.C19882812k3;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes27.dex */
public final class ObservableSequenceEqual<T> extends Observable<Boolean> {
    public final ObservableSource<? extends T> a;
    public final ObservableSource<? extends T> b;
    public final BiPredicate<? super T, ? super T> c;
    public final int d;

    public static final class EqualCoordinator<T> extends AtomicInteger implements Disposable {
        public static final long serialVersionUID = -6178010334400373240L;
        public volatile boolean cancelled;
        public final BiPredicate<? super T, ? super T> comparer;
        public final Observer<? super Boolean> downstream;
        public final ObservableSource<? extends T> first;
        public final C1632990sUI<T>[] observers;
        public final ArrayCompositeDisposable resources = new ArrayCompositeDisposable(2);
        public final ObservableSource<? extends T> second;
        public T v1;
        public T v2;

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void subscribe() {
            C1632990sUI<T>[] c1632990sUIArr = this.observers;
            this.first.subscribe(c1632990sUIArr[0]);
            this.second.subscribe(c1632990sUIArr[1]);
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.resources.dispose();
                if (getAndIncrement() == 0) {
                    C1632990sUI<T>[] c1632990sUIArr = this.observers;
                    c1632990sUIArr[0].b.clear();
                    c1632990sUIArr[1].b.clear();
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
            C1632990sUI<T>[] c1632990sUIArr = this.observers;
            C1632990sUI<T> c1632990sUI = c1632990sUIArr[0];
            C1632780sTx<T> c1632780sTx = c1632990sUI.b;
            C1632990sUI<T> c1632990sUI2 = c1632990sUIArr[1];
            C1632780sTx<T> c1632780sTx2 = c1632990sUI2.b;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                boolean z3 = c1632990sUI.d;
                if (z3 && (th2 = c1632990sUI.e) != null) {
                    cancel(c1632780sTx, c1632780sTx2);
                    this.downstream.onError(th2);
                    return;
                }
                boolean z4 = c1632990sUI2.d;
                if (z4 && (th = c1632990sUI2.e) != null) {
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
                            this.downstream.onNext(Boolean.TRUE);
                            this.downstream.onComplete();
                            return;
                        }
                    } else if (z != z2) {
                    }
                    cancel(c1632780sTx, c1632780sTx2);
                    this.downstream.onNext(Boolean.FALSE);
                    this.downstream.onComplete();
                    return;
                }
                if (!z && !z2) {
                    try {
                        if (this.comparer.test(this.v1, t2)) {
                            this.v1 = null;
                            this.v2 = null;
                        } else {
                            cancel(c1632780sTx, c1632780sTx2);
                            this.downstream.onNext(Boolean.FALSE);
                            this.downstream.onComplete();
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

        public EqualCoordinator(Observer<? super Boolean> observer, int i, ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2, BiPredicate<? super T, ? super T> biPredicate) {
            this.downstream = observer;
            this.first = observableSource;
            this.second = observableSource2;
            this.comparer = biPredicate;
            this.observers = new C1632990sUI[]{new C1632990sUI<>(this, 0, i), new C1632990sUI<>(this, 1, i)};
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Boolean> observer) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(observer, this.d, this.a, this.b, this.c);
        observer.onSubscribe(equalCoordinator);
        equalCoordinator.subscribe();
    }

    public ObservableSequenceEqual(ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2, BiPredicate<? super T, ? super T> biPredicate, int i) {
        this.a = observableSource;
        this.b = observableSource2;
        this.c = biPredicate;
        this.d = i;
    }
}
