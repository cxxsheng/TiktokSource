package io.reactivex.internal.operators.observable;

import X.C1632780sTx;
import X.C1633020sUL;
import X.C19882812k3;
import X.InterfaceC1630060sPZ;
import X.InterfaceC1630070sPa;
import X.InterfaceC1632100sSr;
import defpackage.DuxComposeApiImplAndroid;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ObservableConcatMap<T, U> extends AbstractObservableWithUpstream<T, U> {
    public final Function<? super T, ? extends ObservableSource<? extends U>> a;
    public final int b;
    public final ErrorMode c;

    public static final class ConcatMapDelayErrorObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
        public static final long serialVersionUID = -6951100001833242599L;
        public volatile boolean active;
        public final int bufferSize;
        public volatile boolean cancelled;
        public volatile boolean done;
        public final Observer<? super R> downstream;
        public final AtomicThrowable error = new AtomicThrowable();
        public final Function<? super T, ? extends ObservableSource<? extends R>> mapper;
        public final DelayErrorInnerObserver<R> observer;
        public InterfaceC1630070sPa<T> queue;
        public int sourceMode;
        public final boolean tillTheEnd;
        public Disposable upstream;

        public static final class DelayErrorInnerObserver<R> extends AtomicReference<Disposable> implements Observer<R> {
            public static final long serialVersionUID = 2620149119579502636L;
            public final Observer<? super R> downstream;
            public final ConcatMapDelayErrorObserver<?, R> parent;

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // io.reactivex.Observer
            public void onComplete() throws Throwable {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.parent;
                concatMapDelayErrorObserver.active = false;
                concatMapDelayErrorObserver.drain();
            }

            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
                DisposableHelper.replace(this, disposable);
            }

            @Override // io.reactivex.Observer
            public void onNext(R r) {
                this.downstream.onNext(r);
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) throws Throwable {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.parent;
                if (concatMapDelayErrorObserver.error.addThrowable(th)) {
                    if (!concatMapDelayErrorObserver.tillTheEnd) {
                        concatMapDelayErrorObserver.upstream.dispose();
                    }
                    concatMapDelayErrorObserver.active = false;
                    concatMapDelayErrorObserver.drain();
                    return;
                }
                RxJavaPlugins.LIZJ(th);
            }

            public DelayErrorInnerObserver(Observer<? super R> observer, ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver) {
                this.downstream = observer;
                this.parent = concatMapDelayErrorObserver;
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.Observer
        public void onComplete() throws Throwable {
            this.done = true;
            drain();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.observer.dispose();
        }

        public void drain() throws Throwable {
            boolean z;
            if (getAndIncrement() != 0) {
                return;
            }
            Observer<? super R> observer = this.downstream;
            InterfaceC1630070sPa<T> interfaceC1630070sPa = this.queue;
            AtomicThrowable atomicThrowable = this.error;
            while (true) {
                if (!this.active) {
                    if (this.cancelled) {
                        interfaceC1630070sPa.clear();
                        return;
                    }
                    if (!this.tillTheEnd && atomicThrowable.get() != null) {
                        interfaceC1630070sPa.clear();
                        this.cancelled = true;
                        observer.onError(atomicThrowable.terminate());
                        return;
                    }
                    boolean z2 = this.done;
                    try {
                        T tPoll = interfaceC1630070sPa.poll();
                        if (tPoll == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z2) {
                            if (z) {
                                this.cancelled = true;
                                Throwable thTerminate = atomicThrowable.terminate();
                                if (thTerminate != null) {
                                    observer.onError(thTerminate);
                                    return;
                                } else {
                                    observer.onComplete();
                                    return;
                                }
                            }
                        } else if (!z) {
                        }
                        try {
                            ObservableSource<? extends R> observableSourceApply = this.mapper.apply(tPoll);
                            ObjectHelper.requireNonNull(observableSourceApply, "The mapper returned a null ObservableSource");
                            ObservableSource<? extends R> observableSource = observableSourceApply;
                            if (observableSource instanceof Callable) {
                                try {
                                    DuxComposeApiImplAndroid duxComposeApiImplAndroid = (Object) ((Callable) observableSource).call();
                                    if (duxComposeApiImplAndroid != null && !this.cancelled) {
                                        observer.onNext(duxComposeApiImplAndroid);
                                    }
                                } catch (Throwable th) {
                                    C19882812k3.LIZ(th);
                                    atomicThrowable.addThrowable(th);
                                }
                            } else {
                                this.active = true;
                                observableSource.subscribe(this.observer);
                            }
                        } catch (Throwable th2) {
                            C19882812k3.LIZ(th2);
                            this.cancelled = true;
                            this.upstream.dispose();
                            interfaceC1630070sPa.clear();
                            atomicThrowable.addThrowable(th2);
                            observer.onError(atomicThrowable.terminate());
                            return;
                        }
                    } catch (Throwable th3) {
                        C19882812k3.LIZ(th3);
                        this.cancelled = true;
                        this.upstream.dispose();
                        atomicThrowable.addThrowable(th3);
                        observer.onError(atomicThrowable.terminate());
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(T t2) throws Throwable {
            if (this.sourceMode == 0) {
                this.queue.offer(t2);
            }
            drain();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) throws Throwable {
            if (this.error.addThrowable(th)) {
                this.done = true;
                drain();
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) throws Throwable {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                if (disposable instanceof InterfaceC1630060sPZ) {
                    InterfaceC1632100sSr interfaceC1632100sSr = (InterfaceC1632100sSr) disposable;
                    int iRequestFusion = interfaceC1632100sSr.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.sourceMode = iRequestFusion;
                        this.queue = interfaceC1632100sSr;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = iRequestFusion;
                        this.queue = interfaceC1632100sSr;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new C1632780sTx(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }

        public ConcatMapDelayErrorObserver(Observer<? super R> observer, Function<? super T, ? extends ObservableSource<? extends R>> function, int i, boolean z) {
            this.downstream = observer;
            this.mapper = function;
            this.bufferSize = i;
            this.tillTheEnd = z;
            this.observer = new DelayErrorInnerObserver<>(observer, this);
        }
    }

    public static final class SourceObserver<T, U> extends AtomicInteger implements Observer<T>, Disposable {
        public static final long serialVersionUID = 8828587559905699186L;
        public volatile boolean active;
        public final int bufferSize;
        public volatile boolean disposed;
        public volatile boolean done;
        public final Observer<? super U> downstream;
        public int fusionMode;
        public final InnerObserver<U> inner;
        public final Function<? super T, ? extends ObservableSource<? extends U>> mapper;
        public InterfaceC1630070sPa<T> queue;
        public Disposable upstream;

        public static final class InnerObserver<U> extends AtomicReference<Disposable> implements Observer<U> {
            public static final long serialVersionUID = -7449079488798789337L;
            public final Observer<? super U> downstream;
            public final SourceObserver<?, ?> parent;

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // io.reactivex.Observer
            public void onComplete() throws Throwable {
                this.parent.innerComplete();
            }

            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
                DisposableHelper.replace(this, disposable);
            }

            @Override // io.reactivex.Observer
            public void onNext(U u) {
                this.downstream.onNext(u);
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                this.parent.dispose();
                this.downstream.onError(th);
            }

            public InnerObserver(Observer<? super U> observer, SourceObserver<?, ?> sourceObserver) {
                this.downstream = observer;
                this.parent = sourceObserver;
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
            if (this.done) {
                return;
            }
            this.done = true;
            drain();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.disposed = true;
            this.inner.dispose();
            this.upstream.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public void drain() throws Throwable {
            boolean z;
            if (getAndIncrement() != 0) {
                return;
            }
            while (!this.disposed) {
                if (!this.active) {
                    boolean z2 = this.done;
                    try {
                        T tPoll = this.queue.poll();
                        if (tPoll == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z2) {
                            if (z) {
                                this.disposed = true;
                                this.downstream.onComplete();
                                return;
                            }
                        } else if (!z) {
                        }
                        try {
                            ObservableSource<? extends U> observableSourceApply = this.mapper.apply(tPoll);
                            ObjectHelper.requireNonNull(observableSourceApply, "The mapper returned a null ObservableSource");
                            ObservableSource<? extends U> observableSource = observableSourceApply;
                            this.active = true;
                            observableSource.subscribe(this.inner);
                        } catch (Throwable th) {
                            C19882812k3.LIZ(th);
                            dispose();
                            this.queue.clear();
                            this.downstream.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        C19882812k3.LIZ(th2);
                        dispose();
                        this.queue.clear();
                        this.downstream.onError(th2);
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
        public void onError(Throwable th) {
            if (this.done) {
                RxJavaPlugins.LIZJ(th);
                return;
            }
            this.done = true;
            dispose();
            this.downstream.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(T t2) throws Throwable {
            if (this.done) {
                return;
            }
            if (this.fusionMode == 0) {
                this.queue.offer(t2);
            }
            drain();
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) throws Throwable {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                if (disposable instanceof InterfaceC1630060sPZ) {
                    InterfaceC1632100sSr interfaceC1632100sSr = (InterfaceC1632100sSr) disposable;
                    int iRequestFusion = interfaceC1632100sSr.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.fusionMode = iRequestFusion;
                        this.queue = interfaceC1632100sSr;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.fusionMode = iRequestFusion;
                        this.queue = interfaceC1632100sSr;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new C1632780sTx(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }

        public SourceObserver(Observer<? super U> observer, Function<? super T, ? extends ObservableSource<? extends U>> function, int i) {
            this.downstream = observer;
            this.mapper = function;
            this.bufferSize = i;
            this.inner = new InnerObserver<>(observer, this);
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super U> observer) {
        boolean z;
        if (ObservableScalarXMap.LIZ(observer, this.a, this.source)) {
            return;
        }
        if (this.c == ErrorMode.IMMEDIATE) {
            this.source.subscribe(new SourceObserver(new C1633020sUL(observer), this.a, this.b));
            return;
        }
        ObservableSource<T> observableSource = this.source;
        Function<? super T, ? extends ObservableSource<? extends U>> function = this.a;
        int i = this.b;
        if (this.c == ErrorMode.END) {
            z = true;
        } else {
            z = false;
        }
        observableSource.subscribe(new ConcatMapDelayErrorObserver(observer, function, i, z));
    }

    public ObservableConcatMap(ObservableSource<T> observableSource, Function<? super T, ? extends ObservableSource<? extends U>> function, int i, ErrorMode errorMode) {
        super(observableSource);
        this.a = function;
        this.c = errorMode;
        this.b = Math.max(8, i);
    }
}
