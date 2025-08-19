package io.reactivex.internal.operators.observable;

import X.C1632780sTx;
import X.InterfaceC1629370sOS;
import X.InterfaceC1632270sT8;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ObservableMergeWithMaybe<T> extends AbstractObservableWithUpstream<T, T> {
    public final MaybeSource<? extends T> a;

    public static final class MergeWithObserver<T> extends AtomicInteger implements Observer<T>, Disposable {
        public static final long serialVersionUID = -4592979584110982903L;
        public volatile boolean disposed;
        public final Observer<? super T> downstream;
        public volatile boolean mainDone;
        public volatile int otherState;
        public volatile InterfaceC1632270sT8<T> queue;
        public T singleItem;
        public final AtomicReference<Disposable> mainDisposable = new AtomicReference<>();
        public final OtherObserver<T> otherObserver = new OtherObserver<>(this);
        public final AtomicThrowable error = new AtomicThrowable();

        public static final class OtherObserver<T> extends AtomicReference<Disposable> implements InterfaceC1629370sOS<T> {
            public static final long serialVersionUID = -2935427570954647017L;
            public final MergeWithObserver<T> parent;

            @Override // X.InterfaceC1629370sOS
            public void onComplete() {
                this.parent.otherComplete();
            }

            @Override // X.InterfaceC1629370sOS
            public void onSubscribe(Disposable disposable) {
                DisposableHelper.setOnce(this, disposable);
            }

            public OtherObserver(MergeWithObserver<T> mergeWithObserver) {
                this.parent = mergeWithObserver;
            }

            @Override // X.InterfaceC1629370sOS
            public void onError(Throwable th) {
                this.parent.otherError(th);
            }

            @Override // X.InterfaceC1629370sOS
            public void onSuccess(T t2) {
                this.parent.otherSuccess(t2);
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.mainDone = true;
            drain();
        }

        public void otherComplete() {
            this.otherState = 2;
            drain();
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        public InterfaceC1632270sT8<T> getOrCreateQueue() {
            InterfaceC1632270sT8<T> interfaceC1632270sT8 = this.queue;
            if (interfaceC1632270sT8 == null) {
                C1632780sTx c1632780sTx = new C1632780sTx(Observable.bufferSize());
                this.queue = c1632780sTx;
                return c1632780sTx;
            }
            return interfaceC1632270sT8;
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.mainDisposable.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.disposed = true;
            DisposableHelper.dispose(this.mainDisposable);
            DisposableHelper.dispose(this.otherObserver);
            if (getAndIncrement() == 0) {
                this.queue = null;
                this.singleItem = null;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0058 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0004 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drainLoop() {
            /*
                r9 = this;
                io.reactivex.Observer<? super T> r6 = r9.downstream
                r8 = 1
                r7 = 1
            L4:
                boolean r0 = r9.disposed
                r5 = 0
                if (r0 == 0) goto Le
                r9.singleItem = r5
                r9.queue = r5
                return
            Le:
                io.reactivex.internal.util.AtomicThrowable r0 = r9.error
                java.lang.Object r0 = r0.get()
                if (r0 == 0) goto L24
                r9.singleItem = r5
                r9.queue = r5
                io.reactivex.internal.util.AtomicThrowable r0 = r9.error
                java.lang.Throwable r0 = r0.terminate()
                r6.onError(r0)
                return
            L24:
                int r4 = r9.otherState
                r3 = 2
                if (r4 != r8) goto L33
                T r0 = r9.singleItem
                r9.singleItem = r5
                r9.otherState = r3
                r6.onNext(r0)
                r4 = 2
            L33:
                boolean r2 = r9.mainDone
                X.0sT8<T> r0 = r9.queue
                if (r0 == 0) goto L4c
                java.lang.Object r1 = r0.poll()
                if (r1 == 0) goto L4d
                r0 = 0
            L40:
                if (r2 == 0) goto L4f
                if (r0 == 0) goto L59
                if (r4 != r3) goto L51
                r9.queue = r5
                r6.onComplete()
                return
            L4c:
                r1 = r5
            L4d:
                r0 = 1
                goto L40
            L4f:
                if (r0 == 0) goto L59
            L51:
                int r0 = -r7
                int r7 = r9.addAndGet(r0)
                if (r7 != 0) goto L4
                return
            L59:
                r6.onNext(r1)
                goto L4
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableMergeWithMaybe.MergeWithObserver.drainLoop():void");
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            DisposableHelper.setOnce(this.mainDisposable, disposable);
        }

        public MergeWithObserver(Observer<? super T> observer) {
            this.downstream = observer;
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.error.addThrowable(th)) {
                DisposableHelper.dispose(this.mainDisposable);
                drain();
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }

        public void otherError(Throwable th) {
            if (this.error.addThrowable(th)) {
                DisposableHelper.dispose(this.mainDisposable);
                drain();
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }

        public void otherSuccess(T t2) {
            if (compareAndSet(0, 1)) {
                this.downstream.onNext(t2);
                this.otherState = 2;
            } else {
                this.singleItem = t2;
                this.otherState = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }

        @Override // io.reactivex.Observer
        public void onNext(T t2) {
            if (compareAndSet(0, 1)) {
                this.downstream.onNext(t2);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                getOrCreateQueue().offer(t2);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(observer);
        observer.onSubscribe(mergeWithObserver);
        this.source.subscribe(mergeWithObserver);
        this.a.LIZLLL(mergeWithObserver.otherObserver);
    }

    public ObservableMergeWithMaybe(Observable<T> observable, MaybeSource<? extends T> maybeSource) {
        super(observable);
        this.a = maybeSource;
    }
}
