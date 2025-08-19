package io.reactivex.internal.operators.observable;

import X.C1632780sTx;
import X.C19882812k3;
import X.InterfaceC1629370sOS;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ObservableFlatMapMaybe<T, R> extends AbstractObservableWithUpstream<T, R> {
    public final Function<? super T, ? extends MaybeSource<? extends R>> a;
    public final boolean b;

    public static final class FlatMapMaybeObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
        public static final long serialVersionUID = 8600231336733376951L;
        public volatile boolean cancelled;
        public final boolean delayErrors;
        public final Observer<? super R> downstream;
        public final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
        public Disposable upstream;
        public final CompositeDisposable set = new CompositeDisposable();
        public final AtomicThrowable errors = new AtomicThrowable();
        public final AtomicInteger active = new AtomicInteger(1);
        public final AtomicReference<C1632780sTx<R>> queue = new AtomicReference<>();

        public final class InnerObserver extends AtomicReference<Disposable> implements InterfaceC1629370sOS<R>, Disposable {
            public static final long serialVersionUID = -502562646270949838L;

            @Override // io.reactivex.disposables.Disposable
            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // X.InterfaceC1629370sOS
            public void onComplete() {
                FlatMapMaybeObserver.this.innerComplete(this);
            }

            @Override // io.reactivex.disposables.Disposable
            public boolean isDisposed() {
                return DisposableHelper.isDisposed(get());
            }

            @Override // X.InterfaceC1629370sOS
            public void onSubscribe(Disposable disposable) {
                DisposableHelper.setOnce(this, disposable);
            }

            public InnerObserver() {
            }

            @Override // X.InterfaceC1629370sOS
            public void onError(Throwable th) {
                FlatMapMaybeObserver.this.innerError(this, th);
            }

            @Override // X.InterfaceC1629370sOS
            public void onSuccess(R r) {
                FlatMapMaybeObserver.this.innerSuccess(this, r);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void clear() {
            C1632780sTx<R> c1632780sTx = this.queue.get();
            if (c1632780sTx != null) {
                c1632780sTx.clear();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.set.dispose();
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.active.decrementAndGet();
            drain();
        }

        public C1632780sTx<R> getOrCreateQueue() {
            while (true) {
                C1632780sTx<R> c1632780sTx = this.queue.get();
                if (c1632780sTx != null) {
                    return c1632780sTx;
                }
                C1632780sTx<R> c1632780sTx2 = new C1632780sTx<>(Observable.bufferSize());
                AtomicReference<C1632780sTx<R>> atomicReference = this.queue;
                while (!atomicReference.compareAndSet(null, c1632780sTx2)) {
                    if (atomicReference.get() != null) {
                        break;
                    }
                }
                return c1632780sTx2;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0041 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drainLoop() {
            /*
                r7 = this;
                io.reactivex.Observer<? super R> r3 = r7.downstream
                java.util.concurrent.atomic.AtomicInteger r6 = r7.active
                java.util.concurrent.atomic.AtomicReference<X.0sTx<R>> r5 = r7.queue
                r4 = 1
            L7:
                boolean r0 = r7.cancelled
                if (r0 == 0) goto Lf
                r7.clear()
                return
            Lf:
                boolean r0 = r7.delayErrors
                if (r0 != 0) goto L28
                io.reactivex.internal.util.AtomicThrowable r0 = r7.errors
                java.lang.Object r0 = r0.get()
                if (r0 == 0) goto L28
                io.reactivex.internal.util.AtomicThrowable r0 = r7.errors
                java.lang.Throwable r0 = r0.terminate()
                r7.clear()
                r3.onError(r0)
                return
            L28:
                int r0 = r6.get()
                r2 = 0
                if (r0 != 0) goto L51
                r1 = 1
            L30:
                java.lang.Object r0 = r5.get()
                X.0sTx r0 = (X.C1632780sTx) r0
                if (r0 == 0) goto L4f
                java.lang.Object r0 = r0.poll()
                if (r0 != 0) goto L3f
            L3e:
                r2 = 1
            L3f:
                if (r1 == 0) goto L53
                if (r2 == 0) goto L5d
                io.reactivex.internal.util.AtomicThrowable r0 = r7.errors
                java.lang.Throwable r0 = r0.terminate()
                if (r0 == 0) goto L61
                r3.onError(r0)
                return
            L4f:
                r0 = 0
                goto L3e
            L51:
                r1 = 0
                goto L30
            L53:
                if (r2 == 0) goto L5d
                int r0 = -r4
                int r4 = r7.addAndGet(r0)
                if (r4 != 0) goto L7
                return
            L5d:
                r3.onNext(r0)
                goto L7
            L61:
                r3.onComplete()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableFlatMapMaybe.FlatMapMaybeObserver.drainLoop():void");
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.active.decrementAndGet();
            if (this.errors.addThrowable(th)) {
                if (!this.delayErrors) {
                    this.set.dispose();
                }
                drain();
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(T t2) throws Throwable {
            try {
                MaybeSource<? extends R> maybeSourceApply = this.mapper.apply(t2);
                ObjectHelper.requireNonNull(maybeSourceApply, "The mapper returned a null MaybeSource");
                MaybeSource<? extends R> maybeSource = maybeSourceApply;
                this.active.getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (!this.cancelled && this.set.add(innerObserver)) {
                    maybeSource.LIZLLL(innerObserver);
                }
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                this.upstream.dispose();
                onError(th);
            }
        }

        public void innerComplete(FlatMapMaybeObserver<T, R>.InnerObserver innerObserver) {
            this.set.delete(innerObserver);
            if (get() == 0) {
                boolean z = false;
                if (compareAndSet(0, 1)) {
                    if (this.active.decrementAndGet() == 0) {
                        z = true;
                    }
                    C1632780sTx<R> c1632780sTx = this.queue.get();
                    if (z && (c1632780sTx == null || c1632780sTx.isEmpty())) {
                        Throwable thTerminate = this.errors.terminate();
                        if (thTerminate != null) {
                            this.downstream.onError(thTerminate);
                            return;
                        } else {
                            this.downstream.onComplete();
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                    drainLoop();
                    return;
                }
            }
            this.active.decrementAndGet();
            drain();
        }

        public void innerError(FlatMapMaybeObserver<T, R>.InnerObserver innerObserver, Throwable th) {
            this.set.delete(innerObserver);
            if (this.errors.addThrowable(th)) {
                if (!this.delayErrors) {
                    this.upstream.dispose();
                    this.set.dispose();
                }
                this.active.decrementAndGet();
                drain();
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void innerSuccess(io.reactivex.internal.operators.observable.ObservableFlatMapMaybe.FlatMapMaybeObserver<T, R>.InnerObserver r3, R r4) {
            /*
                r2 = this;
                io.reactivex.disposables.CompositeDisposable r0 = r2.set
                r0.delete(r3)
                int r0 = r2.get()
                if (r0 != 0) goto L4e
                r1 = 0
                r0 = 1
                boolean r0 = r2.compareAndSet(r1, r0)
                if (r0 == 0) goto L4e
                io.reactivex.Observer<? super R> r0 = r2.downstream
                r0.onNext(r4)
                java.util.concurrent.atomic.AtomicInteger r0 = r2.active
                int r0 = r0.decrementAndGet()
                if (r0 != 0) goto L21
                r1 = 1
            L21:
                java.util.concurrent.atomic.AtomicReference<X.0sTx<R>> r0 = r2.queue
                java.lang.Object r0 = r0.get()
                X.0sTx r0 = (X.C1632780sTx) r0
                if (r1 == 0) goto L47
                if (r0 == 0) goto L33
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L47
            L33:
                io.reactivex.internal.util.AtomicThrowable r0 = r2.errors
                java.lang.Throwable r1 = r0.terminate()
                if (r1 == 0) goto L41
                io.reactivex.Observer<? super R> r0 = r2.downstream
                r0.onError(r1)
                return
            L41:
                io.reactivex.Observer<? super R> r0 = r2.downstream
                r0.onComplete()
                return
            L47:
                int r0 = r2.decrementAndGet()
                if (r0 != 0) goto L63
                return
            L4e:
                X.0sTx r1 = r2.getOrCreateQueue()
                monitor-enter(r1)
                r1.offer(r4)     // Catch: java.lang.Throwable -> L67
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L67
                java.util.concurrent.atomic.AtomicInteger r0 = r2.active
                r0.decrementAndGet()
                int r0 = r2.getAndIncrement()
                if (r0 == 0) goto L63
                return
            L63:
                r2.drainLoop()
                return
            L67:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L67
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableFlatMapMaybe.FlatMapMaybeObserver.innerSuccess(io.reactivex.internal.operators.observable.ObservableFlatMapMaybe$FlatMapMaybeObserver$InnerObserver, java.lang.Object):void");
        }

        public FlatMapMaybeObserver(Observer<? super R> observer, Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z) {
            this.downstream = observer;
            this.mapper = function;
            this.delayErrors = z;
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        this.source.subscribe(new FlatMapMaybeObserver(observer, this.a, this.b));
    }

    public ObservableFlatMapMaybe(ObservableSource<T> observableSource, Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z) {
        super(observableSource);
        this.a = function;
        this.b = z;
    }
}
