package io.reactivex.internal.operators.observable;

import X.C1632780sTx;
import X.C19882812k3;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ObservableCombineLatest<T, R> extends Observable<R> {
    public final ObservableSource<? extends T>[] a;
    public final Iterable<? extends ObservableSource<? extends T>> b;
    public final Function<? super Object[], ? extends R> c;
    public final int d;
    public final boolean e;

    public static final class CombinerObserver<T, R> extends AtomicReference<Disposable> implements Observer<T> {
        public static final long serialVersionUID = -4823716997131257941L;
        public final int index;
        public final LatestCoordinator<T, R> parent;

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.Observer
        public void onComplete() throws Throwable {
            this.parent.innerComplete(this.index);
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            DisposableHelper.setOnce(this, disposable);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) throws Throwable {
            this.parent.innerError(this.index, th);
        }

        @Override // io.reactivex.Observer
        public void onNext(T t2) throws Throwable {
            this.parent.innerNext(this.index, t2);
        }

        public CombinerObserver(LatestCoordinator<T, R> latestCoordinator, int i) {
            this.parent = latestCoordinator;
            this.index = i;
        }
    }

    public static final class LatestCoordinator<T, R> extends AtomicInteger implements Disposable {
        public static final long serialVersionUID = 8567835998786448817L;
        public int active;
        public volatile boolean cancelled;
        public final Function<? super Object[], ? extends R> combiner;
        public int complete;
        public final boolean delayError;
        public volatile boolean done;
        public final Observer<? super R> downstream;
        public final AtomicThrowable errors = new AtomicThrowable();
        public Object[] latest;
        public final CombinerObserver<T, R>[] observers;
        public final C1632780sTx<Object[]> queue;

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void cancelSources() {
            for (CombinerObserver<T, R> combinerObserver : this.observers) {
                combinerObserver.dispose();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                cancelSources();
                if (getAndIncrement() == 0) {
                    clear(this.queue);
                }
            }
        }

        public void drain() throws Throwable {
            boolean z;
            if (getAndIncrement() != 0) {
                return;
            }
            C1632780sTx<Object[]> c1632780sTx = this.queue;
            Observer<? super R> observer = this.downstream;
            boolean z2 = this.delayError;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                if (!z2 && this.errors.get() != null) {
                    cancelSources();
                    clear(c1632780sTx);
                    observer.onError(this.errors.terminate());
                    return;
                }
                boolean z3 = this.done;
                Object[] objArrPoll = c1632780sTx.poll();
                if (objArrPoll == null) {
                    z = true;
                } else {
                    z = false;
                }
                try {
                    if (z3) {
                        if (z) {
                            clear(c1632780sTx);
                            Throwable thTerminate = this.errors.terminate();
                            if (thTerminate == null) {
                                observer.onComplete();
                                return;
                            } else {
                                observer.onError(thTerminate);
                                return;
                            }
                        }
                    } else if (z) {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                    R rApply = this.combiner.apply(objArrPoll);
                    ObjectHelper.requireNonNull(rApply, "The combiner returned a null value");
                    observer.onNext(rApply);
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    this.errors.addThrowable(th);
                    cancelSources();
                    clear(c1632780sTx);
                    observer.onError(this.errors.terminate());
                    return;
                }
            }
            clear(c1632780sTx);
        }

        public void clear(C1632780sTx<?> c1632780sTx) {
            synchronized (this) {
                this.latest = null;
            }
            c1632780sTx.clear();
        }

        public void subscribe(ObservableSource<? extends T>[] observableSourceArr) {
            CombinerObserver<T, R>[] combinerObserverArr = this.observers;
            int length = combinerObserverArr.length;
            this.downstream.onSubscribe(this);
            for (int i = 0; i < length && !this.done && !this.cancelled; i++) {
                observableSourceArr[i].subscribe(combinerObserverArr[i]);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void innerComplete(int r6) throws java.lang.Throwable {
            /*
                r5 = this;
                monitor-enter(r5)
                java.lang.Object[] r4 = r5.latest     // Catch: java.lang.Throwable -> L24
                if (r4 != 0) goto L7
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L24
                return
            L7:
                r0 = r4[r6]     // Catch: java.lang.Throwable -> L24
                r3 = 1
                if (r0 != 0) goto Le
                r2 = 1
                goto L18
            Le:
                r2 = 0
                int r0 = r5.complete     // Catch: java.lang.Throwable -> L24
                int r1 = r0 + 1
                r5.complete = r1     // Catch: java.lang.Throwable -> L24
                int r0 = r4.length     // Catch: java.lang.Throwable -> L24
                if (r1 != r0) goto L1a
            L18:
                r5.done = r3     // Catch: java.lang.Throwable -> L24
            L1a:
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L24
                if (r2 == 0) goto L20
                r5.cancelSources()
            L20:
                r5.drain()
                return
            L24:
                r0 = move-exception
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L24
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableCombineLatest.LatestCoordinator.innerComplete(int):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x002d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void innerError(int r6, java.lang.Throwable r7) throws java.lang.Throwable {
            /*
                r5 = this;
                io.reactivex.internal.util.AtomicThrowable r0 = r5.errors
                boolean r0 = r0.addThrowable(r7)
                if (r0 == 0) goto L34
                boolean r0 = r5.delayError
                r4 = 1
                if (r0 == 0) goto L2d
                monitor-enter(r5)
                java.lang.Object[] r3 = r5.latest     // Catch: java.lang.Throwable -> L28
                if (r3 != 0) goto L14
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L28
                return
            L14:
                r0 = r3[r6]     // Catch: java.lang.Throwable -> L28
                if (r0 != 0) goto L1a
                r2 = 1
                goto L24
            L1a:
                r2 = 0
                int r0 = r5.complete     // Catch: java.lang.Throwable -> L28
                int r1 = r0 + 1
                r5.complete = r1     // Catch: java.lang.Throwable -> L28
                int r0 = r3.length     // Catch: java.lang.Throwable -> L28
                if (r1 != r0) goto L26
            L24:
                r5.done = r4     // Catch: java.lang.Throwable -> L28
            L26:
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L28
                goto L2b
            L28:
                r0 = move-exception
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L28
                throw r0
            L2b:
                if (r2 == 0) goto L30
            L2d:
                r5.cancelSources()
            L30:
                r5.drain()
                return
            L34:
                io.reactivex.plugins.RxJavaPlugins.LIZJ(r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableCombineLatest.LatestCoordinator.innerError(int, java.lang.Throwable):void");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void innerNext(int i, T t2) throws Throwable {
            boolean z;
            synchronized (this) {
                Object[] objArr = this.latest;
                if (objArr == null) {
                    return;
                }
                Object obj = objArr[i];
                int i2 = this.active;
                if (obj == null) {
                    i2++;
                    this.active = i2;
                }
                objArr[i] = t2;
                if (i2 == objArr.length) {
                    this.queue.offer(objArr.clone());
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    drain();
                }
            }
        }

        public LatestCoordinator(Observer<? super R> observer, Function<? super Object[], ? extends R> function, int i, int i2, boolean z) {
            this.downstream = observer;
            this.combiner = function;
            this.delayError = z;
            this.latest = new Object[i];
            CombinerObserver<T, R>[] combinerObserverArr = new CombinerObserver[i];
            for (int i3 = 0; i3 < i; i3++) {
                combinerObserverArr[i3] = new CombinerObserver<>(this, i3);
            }
            this.observers = combinerObserverArr;
            this.queue = new C1632780sTx<>(i2);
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
            new LatestCoordinator(observer, this.c, length, this.d, this.e).subscribe(observableSourceArr);
        }
    }

    public ObservableCombineLatest(ObservableSource<? extends T>[] observableSourceArr, Iterable<? extends ObservableSource<? extends T>> iterable, Function<? super Object[], ? extends R> function, int i, boolean z) {
        this.a = observableSourceArr;
        this.b = iterable;
        this.c = function;
        this.d = i;
        this.e = z;
    }
}
