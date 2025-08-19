package io.reactivex.internal.operators.mixed;

import X.C1630610sQS;
import X.C19882812k3;
import X.InterfaceC1629370sOS;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ObservableSwitchMapMaybe<T, R> extends Observable<R> {
    public final Observable<T> a;
    public final Function<? super T, ? extends MaybeSource<? extends R>> b;
    public final boolean c;

    public static final class SwitchMapMaybeMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
        public static final SwitchMapMaybeObserver<Object> INNER_DISPOSED = new SwitchMapMaybeObserver<>(null);
        public static final long serialVersionUID = -5402190102429853762L;
        public volatile boolean cancelled;
        public final boolean delayErrors;
        public volatile boolean done;
        public final Observer<? super R> downstream;
        public final AtomicThrowable errors = new AtomicThrowable();
        public final AtomicReference<SwitchMapMaybeObserver<R>> inner = new AtomicReference<>();
        public final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
        public Disposable upstream;

        public static final class SwitchMapMaybeObserver<R> extends AtomicReference<Disposable> implements InterfaceC1629370sOS<R> {
            public static final long serialVersionUID = 8042919737683345351L;
            public volatile R item;
            public final SwitchMapMaybeMainObserver<?, R> parent;

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // X.InterfaceC1629370sOS
            public void onComplete() {
                this.parent.innerComplete(this);
            }

            @Override // X.InterfaceC1629370sOS
            public void onSubscribe(Disposable disposable) {
                DisposableHelper.setOnce(this, disposable);
            }

            public SwitchMapMaybeObserver(SwitchMapMaybeMainObserver<?, R> switchMapMaybeMainObserver) {
                this.parent = switchMapMaybeMainObserver;
            }

            @Override // X.InterfaceC1629370sOS
            public void onError(Throwable th) {
                this.parent.innerError(this, th);
            }

            @Override // X.InterfaceC1629370sOS
            public void onSuccess(R r) {
                this.item = r;
                this.parent.drain();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            disposeInner();
        }

        public void disposeInner() {
            AtomicReference<SwitchMapMaybeObserver<R>> atomicReference = this.inner;
            SwitchMapMaybeObserver<Object> switchMapMaybeObserver = INNER_DISPOSED;
            SwitchMapMaybeObserver<Object> switchMapMaybeObserver2 = (SwitchMapMaybeObserver) atomicReference.getAndSet(switchMapMaybeObserver);
            if (switchMapMaybeObserver2 != null && switchMapMaybeObserver2 != switchMapMaybeObserver) {
                switchMapMaybeObserver2.dispose();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:42:0x004d A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x000e A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drain() {
            /*
                r7 = this;
                int r0 = r7.getAndIncrement()
                if (r0 == 0) goto L7
                return
            L7:
                io.reactivex.Observer<? super R> r3 = r7.downstream
                io.reactivex.internal.util.AtomicThrowable r5 = r7.errors
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.mixed.ObservableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver<R>> r4 = r7.inner
                r6 = 1
            Le:
                boolean r0 = r7.cancelled
                if (r0 == 0) goto L13
                return
            L13:
                java.lang.Object r0 = r5.get()
                if (r0 == 0) goto L25
                boolean r0 = r7.delayErrors
                if (r0 != 0) goto L25
                java.lang.Throwable r0 = r5.terminate()
                r3.onError(r0)
                return
            L25:
                boolean r2 = r7.done
                java.lang.Object r1 = r4.get()
                io.reactivex.internal.operators.mixed.ObservableSwitchMapMaybe$SwitchMapMaybeMainObserver$SwitchMapMaybeObserver r1 = (io.reactivex.internal.operators.mixed.ObservableSwitchMapMaybe.SwitchMapMaybeMainObserver.SwitchMapMaybeObserver) r1
                if (r1 != 0) goto L3e
                r0 = 1
            L30:
                if (r2 == 0) goto L40
                if (r0 == 0) goto L42
                java.lang.Throwable r0 = r5.terminate()
                if (r0 == 0) goto L61
                r3.onError(r0)
                return
            L3e:
                r0 = 0
                goto L30
            L40:
                if (r0 != 0) goto L46
            L42:
                R r0 = r1.item
                if (r0 != 0) goto L4e
            L46:
                int r0 = -r6
                int r6 = r7.addAndGet(r0)
                if (r6 != 0) goto Le
                return
            L4e:
                r0 = 0
                boolean r0 = r4.compareAndSet(r1, r0)
                if (r0 != 0) goto L5b
                java.lang.Object r0 = r4.get()
                if (r0 == r1) goto L4e
            L5b:
                R r0 = r1.item
                r3.onNext(r0)
                goto Le
            L61:
                r3.onComplete()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.mixed.ObservableSwitchMapMaybe.SwitchMapMaybeMainObserver.drain():void");
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }

        public void innerComplete(SwitchMapMaybeObserver<R> switchMapMaybeObserver) {
            AtomicReference<SwitchMapMaybeObserver<R>> atomicReference = this.inner;
            while (!atomicReference.compareAndSet(switchMapMaybeObserver, null)) {
                if (atomicReference.get() != switchMapMaybeObserver) {
                    return;
                }
            }
            drain();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.errors.addThrowable(th)) {
                if (!this.delayErrors) {
                    disposeInner();
                }
                this.done = true;
                drain();
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(T t2) throws Throwable {
            SwitchMapMaybeObserver<R> switchMapMaybeObserver = this.inner.get();
            if (switchMapMaybeObserver != null) {
                switchMapMaybeObserver.dispose();
            }
            try {
                MaybeSource<? extends R> maybeSourceApply = this.mapper.apply(t2);
                ObjectHelper.requireNonNull(maybeSourceApply, "The mapper returned a null MaybeSource");
                MaybeSource<? extends R> maybeSource = maybeSourceApply;
                SwitchMapMaybeObserver<R> switchMapMaybeObserver2 = new SwitchMapMaybeObserver<>(this);
                while (true) {
                    SwitchMapMaybeObserver<R> switchMapMaybeObserver3 = this.inner.get();
                    if (switchMapMaybeObserver3 != INNER_DISPOSED) {
                        AtomicReference<SwitchMapMaybeObserver<R>> atomicReference = this.inner;
                        while (!atomicReference.compareAndSet(switchMapMaybeObserver3, switchMapMaybeObserver2)) {
                            if (atomicReference.get() != switchMapMaybeObserver3) {
                                break;
                            }
                        }
                        maybeSource.LIZLLL(switchMapMaybeObserver2);
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                this.upstream.dispose();
                this.inner.getAndSet(INNER_DISPOSED);
                onError(th);
            }
        }

        public void innerError(SwitchMapMaybeObserver<R> switchMapMaybeObserver, Throwable th) {
            AtomicReference<SwitchMapMaybeObserver<R>> atomicReference = this.inner;
            while (true) {
                if (atomicReference.compareAndSet(switchMapMaybeObserver, null)) {
                    if (this.errors.addThrowable(th)) {
                        if (!this.delayErrors) {
                            this.upstream.dispose();
                            disposeInner();
                        }
                        drain();
                        return;
                    }
                } else if (atomicReference.get() != switchMapMaybeObserver) {
                    break;
                }
            }
            RxJavaPlugins.LIZJ(th);
        }

        public SwitchMapMaybeMainObserver(Observer<? super R> observer, Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z) {
            this.downstream = observer;
            this.mapper = function;
            this.delayErrors = z;
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        if (!C1630610sQS.LIZIZ(this.a, this.b, observer)) {
            this.a.subscribe(new SwitchMapMaybeMainObserver(observer, this.b, this.c));
        }
    }

    public ObservableSwitchMapMaybe(Observable<T> observable, Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z) {
        this.a = observable;
        this.b = function;
        this.c = z;
    }
}
