package io.reactivex.internal.operators.mixed;

import X.C1630610sQS;
import X.C1632780sTx;
import X.InterfaceC1632270sT8;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ObservableConcatMapSingle<T, R> extends Observable<R> {
    public final Observable<T> a;
    public final Function<? super T, ? extends SingleSource<? extends R>> b;
    public final ErrorMode c;
    public final int d;

    public static final class ConcatMapSingleMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
        public static final long serialVersionUID = -9140123220065488293L;
        public volatile boolean cancelled;
        public volatile boolean done;
        public final Observer<? super R> downstream;
        public final ErrorMode errorMode;
        public final AtomicThrowable errors = new AtomicThrowable();
        public final ConcatMapSingleObserver<R> inner = new ConcatMapSingleObserver<>(this);
        public R item;
        public final Function<? super T, ? extends SingleSource<? extends R>> mapper;
        public final InterfaceC1632270sT8<T> queue;
        public volatile int state;
        public Disposable upstream;

        public static final class ConcatMapSingleObserver<R> extends AtomicReference<Disposable> implements SingleObserver<R> {
            public static final long serialVersionUID = -3051469169682093892L;
            public final ConcatMapSingleMainObserver<?, R> parent;

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable) {
                DisposableHelper.replace(this, disposable);
            }

            public ConcatMapSingleObserver(ConcatMapSingleMainObserver<?, R> concatMapSingleMainObserver) {
                this.parent = concatMapSingleMainObserver;
            }

            @Override // io.reactivex.SingleObserver
            public void onError(Throwable th) throws Throwable {
                this.parent.innerError(th);
            }

            @Override // io.reactivex.SingleObserver
            public void onSuccess(R r) throws Throwable {
                this.parent.innerSuccess(r);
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
            this.inner.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
                this.item = null;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0035, code lost:
        
            r6.clear();
            r10.item = null;
            r3.onError(r5.terminate());
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drain() throws java.lang.Throwable {
            /*
                r10 = this;
                int r0 = r10.getAndIncrement()
                if (r0 == 0) goto L7
                return
            L7:
                io.reactivex.Observer<? super R> r3 = r10.downstream
                io.reactivex.internal.util.ErrorMode r8 = r10.errorMode
                X.0sT8<T> r6 = r10.queue
                io.reactivex.internal.util.AtomicThrowable r5 = r10.errors
                r7 = 1
                r4 = 1
            L11:
                boolean r0 = r10.cancelled
                r9 = 0
                if (r0 == 0) goto L23
                r6.clear()
                r10.item = r9
            L1b:
                int r0 = -r4
                int r4 = r10.addAndGet(r0)
                if (r4 != 0) goto L11
                return
            L23:
                int r1 = r10.state
                java.lang.Object r0 = r5.get()
                if (r0 == 0) goto L42
                io.reactivex.internal.util.ErrorMode r0 = io.reactivex.internal.util.ErrorMode.IMMEDIATE
                if (r8 == r0) goto L35
                io.reactivex.internal.util.ErrorMode r0 = io.reactivex.internal.util.ErrorMode.BOUNDARY
                if (r8 != r0) goto L42
                if (r1 != 0) goto L42
            L35:
                r6.clear()
                r10.item = r9
                java.lang.Throwable r0 = r5.terminate()
                r3.onError(r0)
                return
            L42:
                r2 = 0
                if (r1 != 0) goto L74
                boolean r0 = r10.done
                java.lang.Object r1 = r6.poll()
                if (r1 != 0) goto L4e
                r2 = 1
            L4e:
                if (r0 == 0) goto L5c
                if (r2 == 0) goto L5f
                java.lang.Throwable r0 = r5.terminate()
                if (r0 != 0) goto L81
                r3.onComplete()
                return
            L5c:
                if (r2 == 0) goto L5f
                goto L1b
            L5f:
                io.reactivex.functions.Function<? super T, ? extends io.reactivex.SingleSource<? extends R>> r0 = r10.mapper     // Catch: java.lang.Throwable -> L85
                java.lang.Object r1 = r0.apply(r1)     // Catch: java.lang.Throwable -> L85
                java.lang.String r0 = "The mapper returned a null SingleSource"
                io.reactivex.internal.functions.ObjectHelper.requireNonNull(r1, r0)     // Catch: java.lang.Throwable -> L85
                io.reactivex.SingleSource r1 = (io.reactivex.SingleSource) r1     // Catch: java.lang.Throwable -> L85
                r10.state = r7
                io.reactivex.internal.operators.mixed.ObservableConcatMapSingle$ConcatMapSingleMainObserver$ConcatMapSingleObserver<R> r0 = r10.inner
                r1.subscribe(r0)
                goto L1b
            L74:
                r0 = 2
                if (r1 != r0) goto L1b
                R r0 = r10.item
                r10.item = r9
                r3.onNext(r0)
                r10.state = r2
                goto L11
            L81:
                r3.onError(r0)
                return
            L85:
                r1 = move-exception
                X.C19882812k3.LIZ(r1)
                io.reactivex.disposables.Disposable r0 = r10.upstream
                r0.dispose()
                r6.clear()
                r5.addThrowable(r1)
                java.lang.Throwable r0 = r5.terminate()
                r3.onError(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.mixed.ObservableConcatMapSingle.ConcatMapSingleMainObserver.drain():void");
        }

        public void innerSuccess(R r) throws Throwable {
            this.item = r;
            this.state = 2;
            drain();
        }

        @Override // io.reactivex.Observer
        public void onNext(T t2) throws Throwable {
            this.queue.offer(t2);
            drain();
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }

        public void innerError(Throwable th) throws Throwable {
            if (this.errors.addThrowable(th)) {
                if (this.errorMode != ErrorMode.END) {
                    this.upstream.dispose();
                }
                this.state = 0;
                drain();
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) throws Throwable {
            if (this.errors.addThrowable(th)) {
                if (this.errorMode == ErrorMode.IMMEDIATE) {
                    this.inner.dispose();
                }
                this.done = true;
                drain();
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }

        public ConcatMapSingleMainObserver(Observer<? super R> observer, Function<? super T, ? extends SingleSource<? extends R>> function, int i, ErrorMode errorMode) {
            this.downstream = observer;
            this.mapper = function;
            this.errorMode = errorMode;
            this.queue = new C1632780sTx(i);
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        if (!C1630610sQS.LIZJ(this.a, this.b, observer)) {
            this.a.subscribe(new ConcatMapSingleMainObserver(observer, this.b, this.d, this.c));
        }
    }

    public ObservableConcatMapSingle(Observable<T> observable, Function<? super T, ? extends SingleSource<? extends R>> function, ErrorMode errorMode, int i) {
        this.a = observable;
        this.b = function;
        this.c = errorMode;
        this.d = i;
    }
}
