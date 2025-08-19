package io.reactivex.internal.operators.observable;

import X.C1632780sTx;
import X.C19882812k3;
import X.InterfaceC1630060sPZ;
import X.InterfaceC1630070sPa;
import X.InterfaceC1632100sSr;
import X.InterfaceC1632270sT8;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ObservableFlatMap<T, U> extends AbstractObservableWithUpstream<T, U> {
    public final Function<? super T, ? extends ObservableSource<? extends U>> a;
    public final boolean b;
    public final int c;
    public final int d;

    public static final class InnerObserver<T, U> extends AtomicReference<Disposable> implements Observer<U> {
        public static final long serialVersionUID = -4606175640614850599L;
        public volatile boolean done;
        public int fusionMode;
        public final long id;
        public final MergeObserver<T, U> parent;
        public volatile InterfaceC1630070sPa<U> queue;

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.Observer
        public void onComplete() throws Throwable {
            this.done = true;
            this.parent.drain();
        }

        @Override // io.reactivex.Observer
        public void onNext(U u) throws Throwable {
            if (this.fusionMode == 0) {
                this.parent.tryEmit(u, this);
            } else {
                this.parent.drain();
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) throws Throwable {
            if (this.parent.errors.addThrowable(th)) {
                MergeObserver<T, U> mergeObserver = this.parent;
                if (!mergeObserver.delayErrors) {
                    mergeObserver.disposeAll();
                }
                this.done = true;
                this.parent.drain();
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) throws Throwable {
            if (DisposableHelper.setOnce(this, disposable) && (disposable instanceof InterfaceC1630060sPZ)) {
                InterfaceC1632100sSr interfaceC1632100sSr = (InterfaceC1632100sSr) disposable;
                int iRequestFusion = interfaceC1632100sSr.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.fusionMode = iRequestFusion;
                    this.queue = interfaceC1632100sSr;
                    this.done = true;
                    this.parent.drain();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.fusionMode = iRequestFusion;
                    this.queue = interfaceC1632100sSr;
                }
            }
        }

        public InnerObserver(MergeObserver<T, U> mergeObserver, long j) {
            this.id = j;
            this.parent = mergeObserver;
        }
    }

    public static final class MergeObserver<T, U> extends AtomicInteger implements Disposable, Observer<T> {
        public static final long serialVersionUID = -2117620485640801370L;
        public final int bufferSize;
        public volatile boolean cancelled;
        public final boolean delayErrors;
        public volatile boolean done;
        public final Observer<? super U> downstream;
        public final AtomicThrowable errors = new AtomicThrowable();
        public long lastId;
        public int lastIndex;
        public final Function<? super T, ? extends ObservableSource<? extends U>> mapper;
        public final int maxConcurrency;
        public final AtomicReference<InnerObserver<?, ?>[]> observers;
        public volatile InterfaceC1632270sT8<U> queue;
        public Queue<ObservableSource<? extends U>> sources;
        public long uniqueId;
        public Disposable upstream;
        public int wip;
        public static final InnerObserver<?, ?>[] EMPTY = new InnerObserver[0];
        public static final InnerObserver<?, ?>[] CANCELLED = new InnerObserver[0];

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void drain() throws Throwable {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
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
            Throwable thTerminate;
            if (!this.cancelled) {
                this.cancelled = true;
                if (disposeAll() && (thTerminate = this.errors.terminate()) != null && thTerminate != ExceptionHelper.LIZ) {
                    RxJavaPlugins.LIZJ(thTerminate);
                }
            }
        }

        public boolean checkTerminate() {
            if (this.cancelled) {
                return true;
            }
            Throwable th = this.errors.get();
            if (!this.delayErrors && th != null) {
                disposeAll();
                Throwable thTerminate = this.errors.terminate();
                if (thTerminate != ExceptionHelper.LIZ) {
                    this.downstream.onError(thTerminate);
                }
                return true;
            }
            return false;
        }

        public boolean disposeAll() {
            InnerObserver<?, ?>[] andSet;
            this.upstream.dispose();
            InnerObserver<?, ?>[] innerObserverArr = this.observers.get();
            InnerObserver<?, ?>[] innerObserverArr2 = CANCELLED;
            if (innerObserverArr == innerObserverArr2 || (andSet = this.observers.getAndSet(innerObserverArr2)) == innerObserverArr2) {
                return false;
            }
            for (InnerObserver<?, ?> innerObserver : andSet) {
                innerObserver.dispose();
            }
            return true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:128:0x0004, code lost:
        
            continue;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:119:0x00d3 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:121:0x011a A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:129:0x0004 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:131:0x00e9 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:132:? A[LOOP:2: B:50:0x008c->B:132:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:33:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x00d4  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x00e4 A[PHI: r10
          0x00e4: PHI (r10v4 int) = (r10v3 int), (r10v8 int) binds: [B:77:0x00e2, B:74:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drainLoop() throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 293
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableFlatMap.MergeObserver.drainLoop():void");
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) throws Throwable {
            if (this.done) {
                RxJavaPlugins.LIZJ(th);
            } else if (this.errors.addThrowable(th)) {
                this.done = true;
                drain();
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean addInner(InnerObserver<T, U> innerObserver) {
            while (true) {
                InnerObserver<?, ?>[] innerObserverArr = this.observers.get();
                if (innerObserverArr == CANCELLED) {
                    innerObserver.dispose();
                    return false;
                }
                int length = innerObserverArr.length;
                InnerObserver[] innerObserverArr2 = new InnerObserver[length + 1];
                System.arraycopy(innerObserverArr, 0, innerObserverArr2, 0, length);
                innerObserverArr2[length] = innerObserver;
                AtomicReference<InnerObserver<?, ?>[]> atomicReference = this.observers;
                while (!atomicReference.compareAndSet(innerObserverArr, innerObserverArr2)) {
                    if (atomicReference.get() != innerObserverArr) {
                        break;
                    }
                }
                return true;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void removeInner(InnerObserver<T, U> innerObserver) {
            InnerObserver<?, ?>[] innerObserverArr;
            while (true) {
                InnerObserver<?, ?>[] innerObserverArr2 = this.observers.get();
                int length = innerObserverArr2.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (innerObserverArr2[i] != innerObserver) {
                    i++;
                    if (i >= length) {
                        return;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        innerObserverArr = EMPTY;
                    } else {
                        innerObserverArr = new InnerObserver[length - 1];
                        System.arraycopy(innerObserverArr2, 0, innerObserverArr, 0, i);
                        System.arraycopy(innerObserverArr2, i + 1, innerObserverArr, i, (length - i) - 1);
                    }
                    AtomicReference<InnerObserver<?, ?>[]> atomicReference = this.observers;
                    while (!atomicReference.compareAndSet(innerObserverArr2, innerObserverArr)) {
                        if (atomicReference.get() != innerObserverArr2) {
                            break;
                        }
                    }
                    return;
                }
                return;
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(T t2) throws Throwable {
            if (this.done) {
                return;
            }
            try {
                ObservableSource<? extends U> observableSourceApply = this.mapper.apply(t2);
                ObjectHelper.requireNonNull(observableSourceApply, "The mapper returned a null ObservableSource");
                ObservableSource<? extends U> observableSource = observableSourceApply;
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    synchronized (this) {
                        int i = this.wip;
                        if (i == this.maxConcurrency) {
                            this.sources.offer(observableSource);
                            return;
                        }
                        this.wip = i + 1;
                    }
                }
                subscribeInner(observableSource);
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                this.upstream.dispose();
                onError(th);
            }
        }

        public void subscribeInner(ObservableSource<? extends U> observableSource) {
            boolean z;
            while (observableSource instanceof Callable) {
                if (tryEmitScalar((Callable) observableSource) && this.maxConcurrency != Integer.MAX_VALUE) {
                    synchronized (this) {
                        observableSource = this.sources.poll();
                        if (observableSource == null) {
                            z = true;
                            this.wip--;
                        } else {
                            z = false;
                        }
                    }
                    if (z) {
                        drain();
                        return;
                    }
                } else {
                    return;
                }
            }
            long j = this.uniqueId;
            this.uniqueId = 1 + j;
            InnerObserver<T, U> innerObserver = new InnerObserver<>(this, j);
            if (addInner(innerObserver)) {
                observableSource.subscribe(innerObserver);
            }
        }

        public boolean tryEmitScalar(Callable<? extends U> callable) throws Throwable {
            try {
                U uCall = callable.call();
                if (uCall == null) {
                    return true;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.downstream.onNext(uCall);
                    if (decrementAndGet() == 0) {
                        return true;
                    }
                } else {
                    InterfaceC1632270sT8<U> spscArrayQueue = this.queue;
                    if (spscArrayQueue == null) {
                        if (this.maxConcurrency == Integer.MAX_VALUE) {
                            spscArrayQueue = new C1632780sTx<>(this.bufferSize);
                        } else {
                            spscArrayQueue = new SpscArrayQueue<>(this.maxConcurrency);
                        }
                        this.queue = spscArrayQueue;
                    }
                    if (!spscArrayQueue.offer(uCall)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return true;
                    }
                    if (getAndIncrement() != 0) {
                        return false;
                    }
                }
                drainLoop();
                return true;
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                this.errors.addThrowable(th);
                drain();
                return true;
            }
        }

        public void tryEmit(U u, InnerObserver<T, U> innerObserver) throws Throwable {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.downstream.onNext(u);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                InterfaceC1630070sPa c1632780sTx = innerObserver.queue;
                if (c1632780sTx == null) {
                    c1632780sTx = new C1632780sTx(this.bufferSize);
                    innerObserver.queue = c1632780sTx;
                }
                c1632780sTx.offer(u);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }

        public MergeObserver(Observer<? super U> observer, Function<? super T, ? extends ObservableSource<? extends U>> function, boolean z, int i, int i2) {
            this.downstream = observer;
            this.mapper = function;
            this.delayErrors = z;
            this.maxConcurrency = i;
            this.bufferSize = i2;
            if (i != Integer.MAX_VALUE) {
                this.sources = new ArrayDeque(i);
            }
            this.observers = new AtomicReference<>(EMPTY);
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super U> observer) {
        if (ObservableScalarXMap.LIZ(observer, this.a, this.source)) {
            return;
        }
        this.source.subscribe(new MergeObserver(observer, this.a, this.b, this.c, this.d));
    }

    public ObservableFlatMap(ObservableSource<T> observableSource, Function<? super T, ? extends ObservableSource<? extends U>> function, boolean z, int i, int i2) {
        super(observableSource);
        this.a = function;
        this.b = z;
        this.c = i;
        this.d = i2;
    }
}
