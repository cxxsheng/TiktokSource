package io.reactivex.internal.operators.mixed;

import X.C1630610sQS;
import X.C1632780sTx;
import X.C19882812k3;
import X.InterfaceC1629260sOH;
import X.InterfaceC1630060sPZ;
import X.InterfaceC1630070sPa;
import X.InterfaceC1632100sSr;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ObservableConcatMapCompletable<T> extends Completable {
    public final Observable<T> a;
    public final Function<? super T, ? extends CompletableSource> b;
    public final ErrorMode c;
    public final int d;

    public static final class ConcatMapCompletableObserver<T> extends AtomicInteger implements Observer<T>, Disposable {
        public static final long serialVersionUID = 3610901111000061034L;
        public volatile boolean active;
        public volatile boolean disposed;
        public volatile boolean done;
        public final InterfaceC1629260sOH downstream;
        public final ErrorMode errorMode;
        public final AtomicThrowable errors = new AtomicThrowable();
        public final ConcatMapInnerObserver inner = new ConcatMapInnerObserver(this);
        public final Function<? super T, ? extends CompletableSource> mapper;
        public final int prefetch;
        public InterfaceC1630070sPa<T> queue;
        public Disposable upstream;

        public static final class ConcatMapInnerObserver extends AtomicReference<Disposable> implements InterfaceC1629260sOH {
            public static final long serialVersionUID = 5638352172918776687L;
            public final ConcatMapCompletableObserver<?> parent;

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // X.InterfaceC1629260sOH
            public void onComplete() throws Throwable {
                this.parent.innerComplete();
            }

            @Override // X.InterfaceC1629260sOH
            public void onSubscribe(Disposable disposable) {
                DisposableHelper.replace(this, disposable);
            }

            public ConcatMapInnerObserver(ConcatMapCompletableObserver<?> concatMapCompletableObserver) {
                this.parent = concatMapCompletableObserver;
            }

            @Override // X.InterfaceC1629260sOH
            public void onError(Throwable th) throws Throwable {
                this.parent.innerError(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.disposed;
        }

        public void innerComplete() throws Throwable {
            this.active = false;
            drain();
        }

        @Override // io.reactivex.Observer
        public void onComplete() throws Throwable {
            this.done = true;
            drain();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.disposed = true;
            this.upstream.dispose();
            this.inner.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public void drain() throws Throwable {
            CompletableSource completableSource;
            boolean z;
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicThrowable atomicThrowable = this.errors;
            ErrorMode errorMode = this.errorMode;
            while (!this.disposed) {
                if (!this.active) {
                    if (errorMode == ErrorMode.BOUNDARY && atomicThrowable.get() != null) {
                        this.disposed = true;
                        this.queue.clear();
                        this.downstream.onError(atomicThrowable.terminate());
                        return;
                    }
                    boolean z2 = this.done;
                    try {
                        T tPoll = this.queue.poll();
                        if (tPoll != null) {
                            CompletableSource completableSourceApply = this.mapper.apply(tPoll);
                            ObjectHelper.requireNonNull(completableSourceApply, "The mapper returned a null CompletableSource");
                            completableSource = completableSourceApply;
                            z = false;
                        } else {
                            completableSource = null;
                            z = true;
                        }
                        if (z2) {
                            if (z) {
                                this.disposed = true;
                                Throwable thTerminate = atomicThrowable.terminate();
                                if (thTerminate != null) {
                                    this.downstream.onError(thTerminate);
                                    return;
                                } else {
                                    this.downstream.onComplete();
                                    return;
                                }
                            }
                        } else if (!z) {
                        }
                        this.active = true;
                        completableSource.subscribe(this.inner);
                    } catch (Throwable th) {
                        C19882812k3.LIZ(th);
                        this.disposed = true;
                        this.queue.clear();
                        this.upstream.dispose();
                        atomicThrowable.addThrowable(th);
                        this.downstream.onError(atomicThrowable.terminate());
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.queue.clear();
        }

        @Override // io.reactivex.Observer
        public void onNext(T t2) throws Throwable {
            if (t2 != null) {
                this.queue.offer(t2);
            }
            drain();
        }

        public void innerError(Throwable th) throws Throwable {
            if (this.errors.addThrowable(th)) {
                if (this.errorMode == ErrorMode.IMMEDIATE) {
                    this.disposed = true;
                    this.upstream.dispose();
                    Throwable thTerminate = this.errors.terminate();
                    if (thTerminate != ExceptionHelper.LIZ) {
                        this.downstream.onError(thTerminate);
                    }
                    if (getAndIncrement() == 0) {
                        this.queue.clear();
                        return;
                    }
                    return;
                }
                this.active = false;
                drain();
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) throws Throwable {
            if (this.errors.addThrowable(th)) {
                if (this.errorMode == ErrorMode.IMMEDIATE) {
                    this.disposed = true;
                    this.inner.dispose();
                    Throwable thTerminate = this.errors.terminate();
                    if (thTerminate != ExceptionHelper.LIZ) {
                        this.downstream.onError(thTerminate);
                    }
                    if (getAndIncrement() == 0) {
                        this.queue.clear();
                        return;
                    }
                    return;
                }
                this.done = true;
                drain();
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) throws Throwable {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                if (disposable instanceof InterfaceC1630060sPZ) {
                    InterfaceC1632100sSr interfaceC1632100sSr = (InterfaceC1632100sSr) disposable;
                    int iRequestFusion = interfaceC1632100sSr.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.queue = interfaceC1632100sSr;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.queue = interfaceC1632100sSr;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new C1632780sTx(this.prefetch);
                this.downstream.onSubscribe(this);
            }
        }

        public ConcatMapCompletableObserver(InterfaceC1629260sOH interfaceC1629260sOH, Function<? super T, ? extends CompletableSource> function, ErrorMode errorMode, int i) {
            this.downstream = interfaceC1629260sOH;
            this.mapper = function;
            this.errorMode = errorMode;
            this.prefetch = i;
        }
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
        if (!C1630610sQS.LIZ(this.a, this.b, interfaceC1629260sOH)) {
            this.a.subscribe(new ConcatMapCompletableObserver(interfaceC1629260sOH, this.b, this.c, this.d));
        }
    }

    public ObservableConcatMapCompletable(Observable<T> observable, Function<? super T, ? extends CompletableSource> function, ErrorMode errorMode, int i) {
        this.a = observable;
        this.b = function;
        this.c = errorMode;
        this.d = i;
    }
}
