package io.reactivex.internal.operators.observable;

import X.C1632780sTx;
import X.InterfaceC1630060sPZ;
import X.InterfaceC1630070sPa;
import X.InterfaceC1632100sSr;
import X.InterfaceC1632310sTC;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.InnerQueuedObserver;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes27.dex */
public final class ObservableConcatMapEager<T, R> extends AbstractObservableWithUpstream<T, R> {
    public final Function<? super T, ? extends ObservableSource<? extends R>> a;
    public final ErrorMode b;
    public final int c;
    public final int d;

    public static final class ConcatMapEagerMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable, InterfaceC1632310sTC<R> {
        public static final long serialVersionUID = 8080567949447303262L;
        public int activeCount;
        public volatile boolean cancelled;
        public InnerQueuedObserver<R> current;
        public volatile boolean done;
        public final Observer<? super R> downstream;
        public final ErrorMode errorMode;
        public final Function<? super T, ? extends ObservableSource<? extends R>> mapper;
        public final int maxConcurrency;
        public final int prefetch;
        public InterfaceC1630070sPa<T> queue;
        public int sourceMode;
        public Disposable upstream;
        public final AtomicThrowable error = new AtomicThrowable();
        public final ArrayDeque<InnerQueuedObserver<R>> observers = new ArrayDeque<>();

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
            if (getAndIncrement() == 0) {
                this.queue.clear();
                disposeAll();
            }
        }

        public void disposeAll() {
            InnerQueuedObserver<R> innerQueuedObserver = this.current;
            if (innerQueuedObserver != null) {
                innerQueuedObserver.dispose();
            }
            while (true) {
                InnerQueuedObserver<R> innerQueuedObserverPoll = this.observers.poll();
                if (innerQueuedObserverPoll == null) {
                    return;
                } else {
                    innerQueuedObserverPoll.dispose();
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:102:0x0011 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00d9 A[PHI: r10
          0x00d9: PHI (r10v1 io.reactivex.internal.observers.InnerQueuedObserver<R>) = 
          (r10v0 io.reactivex.internal.observers.InnerQueuedObserver<R>)
          (r10v3 io.reactivex.internal.observers.InnerQueuedObserver<R>)
         binds: [B:34:0x008c, B:53:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:98:0x0128 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:99:0x0121 A[SYNTHETIC] */
        @Override // X.InterfaceC1632310sTC
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drain() throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 353
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableConcatMapEager.ConcatMapEagerMainObserver.drain():void");
        }

        @Override // X.InterfaceC1632310sTC
        public void innerComplete(InnerQueuedObserver<R> innerQueuedObserver) throws Throwable {
            innerQueuedObserver.setDone();
            drain();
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
                this.queue = new C1632780sTx(this.prefetch);
                this.downstream.onSubscribe(this);
            }
        }

        @Override // X.InterfaceC1632310sTC
        public void innerNext(InnerQueuedObserver<R> innerQueuedObserver, R r) throws Throwable {
            innerQueuedObserver.queue().offer(r);
            drain();
        }

        @Override // X.InterfaceC1632310sTC
        public void innerError(InnerQueuedObserver<R> innerQueuedObserver, Throwable th) throws Throwable {
            if (this.error.addThrowable(th)) {
                if (this.errorMode == ErrorMode.IMMEDIATE) {
                    this.upstream.dispose();
                }
                innerQueuedObserver.setDone();
                drain();
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }

        public ConcatMapEagerMainObserver(Observer<? super R> observer, Function<? super T, ? extends ObservableSource<? extends R>> function, int i, int i2, ErrorMode errorMode) {
            this.downstream = observer;
            this.mapper = function;
            this.maxConcurrency = i;
            this.prefetch = i2;
            this.errorMode = errorMode;
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        this.source.subscribe(new ConcatMapEagerMainObserver(observer, this.a, this.c, this.d, this.b));
    }

    public ObservableConcatMapEager(ObservableSource<T> observableSource, Function<? super T, ? extends ObservableSource<? extends R>> function, ErrorMode errorMode, int i, int i2) {
        super(observableSource);
        this.a = function;
        this.b = errorMode;
        this.c = i;
        this.d = i2;
    }
}
