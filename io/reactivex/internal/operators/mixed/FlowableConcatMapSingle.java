package io.reactivex.internal.operators.mixed;

import X.C1632400sTL;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import X.InterfaceC1632270sT8;
import Y.AFunctionS452S0100000_19;
import io.reactivex.Flowable;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableConcatMapSingle<T, R> extends Flowable<R> {
    public final Flowable<T> b;
    public final Function<? super T, ? extends SingleSource<? extends R>> c;
    public final ErrorMode d;
    public final int e = 2;

    public static final class ConcatMapSingleSubscriber<T, R> extends AtomicInteger implements InterfaceC1630820sQn<T>, Subscription {
        public static final long serialVersionUID = -9140123220065488293L;
        public volatile boolean cancelled;
        public int consumed;
        public volatile boolean done;
        public final InterfaceC1631510sRu<? super R> downstream;
        public long emitted;
        public final ErrorMode errorMode;
        public R item;
        public final Function<? super T, ? extends SingleSource<? extends R>> mapper;
        public final int prefetch;
        public final InterfaceC1632270sT8<T> queue;
        public volatile int state;
        public Subscription upstream;
        public final AtomicLong requested = new AtomicLong();
        public final AtomicThrowable errors = new AtomicThrowable();
        public final ConcatMapSingleObserver<R> inner = new ConcatMapSingleObserver<>(this);

        public static final class ConcatMapSingleObserver<R> extends AtomicReference<Disposable> implements SingleObserver<R> {
            public static final long serialVersionUID = -3051469169682093892L;
            public final ConcatMapSingleSubscriber<?, R> parent;

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable) {
                DisposableHelper.replace(this, disposable);
            }

            public ConcatMapSingleObserver(ConcatMapSingleSubscriber<?, R> concatMapSingleSubscriber) {
                this.parent = concatMapSingleSubscriber;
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

        @Override // X.InterfaceC1631510sRu
        public void onComplete() throws Throwable {
            this.done = true;
            drain();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            this.inner.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
                this.item = null;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
        
            r9.clear();
            r15.item = null;
            r8.onError(r7.terminate());
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drain() throws java.lang.Throwable {
            /*
                r15 = this;
                int r0 = r15.getAndIncrement()
                if (r0 == 0) goto L7
                return
            L7:
                X.0sRu<? super R> r8 = r15.downstream
                io.reactivex.internal.util.ErrorMode r11 = r15.errorMode
                X.0sT8<T> r9 = r15.queue
                io.reactivex.internal.util.AtomicThrowable r7 = r15.errors
                java.util.concurrent.atomic.AtomicLong r10 = r15.requested
                int r6 = r15.prefetch
                int r0 = r6 >> 1
                int r6 = r6 - r0
                r5 = 1
                r4 = 1
            L18:
                boolean r0 = r15.cancelled
                r1 = 0
                if (r0 == 0) goto L2a
                r9.clear()
                r15.item = r1
            L22:
                int r0 = -r4
                int r4 = r15.addAndGet(r0)
                if (r4 != 0) goto L18
                return
            L2a:
                int r2 = r15.state
                java.lang.Object r0 = r7.get()
                if (r0 == 0) goto L49
                io.reactivex.internal.util.ErrorMode r0 = io.reactivex.internal.util.ErrorMode.IMMEDIATE
                if (r11 == r0) goto L3c
                io.reactivex.internal.util.ErrorMode r0 = io.reactivex.internal.util.ErrorMode.BOUNDARY
                if (r11 != r0) goto L49
                if (r2 != 0) goto L49
            L3c:
                r9.clear()
                r15.item = r1
                java.lang.Throwable r0 = r7.terminate()
                r8.onError(r0)
                return
            L49:
                r12 = 0
                if (r2 != 0) goto L8e
                boolean r1 = r15.done
                java.lang.Object r3 = r9.poll()
                if (r3 != 0) goto L63
                r0 = 1
            L55:
                if (r1 == 0) goto L65
                if (r0 == 0) goto L68
                java.lang.Throwable r0 = r7.terminate()
                if (r0 != 0) goto Lab
                r8.onComplete()
                return
            L63:
                r0 = 0
                goto L55
            L65:
                if (r0 == 0) goto L68
                goto L22
            L68:
                int r0 = r15.consumed
                int r0 = r0 + 1
                if (r0 != r6) goto L77
                r15.consumed = r12
                org.reactivestreams.Subscription r2 = r15.upstream
                long r0 = (long) r6
                r2.request(r0)
                goto L79
            L77:
                r15.consumed = r0
            L79:
                io.reactivex.functions.Function<? super T, ? extends io.reactivex.SingleSource<? extends R>> r0 = r15.mapper     // Catch: java.lang.Throwable -> Laf
                java.lang.Object r1 = r0.apply(r3)     // Catch: java.lang.Throwable -> Laf
                java.lang.String r0 = "The mapper returned a null SingleSource"
                io.reactivex.internal.functions.ObjectHelper.requireNonNull(r1, r0)     // Catch: java.lang.Throwable -> Laf
                io.reactivex.SingleSource r1 = (io.reactivex.SingleSource) r1     // Catch: java.lang.Throwable -> Laf
                r15.state = r5
                io.reactivex.internal.operators.mixed.FlowableConcatMapSingle$ConcatMapSingleSubscriber$ConcatMapSingleObserver<R> r0 = r15.inner
                r1.subscribe(r0)
                goto L22
            L8e:
                r0 = 2
                if (r2 != r0) goto L22
                long r2 = r15.emitted
                long r13 = r10.get()
                int r0 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
                if (r0 == 0) goto L22
                R r0 = r15.item
                r15.item = r1
                r8.onNext(r0)
                r0 = 1
                long r2 = r2 + r0
                r15.emitted = r2
                r15.state = r12
                goto L18
            Lab:
                r8.onError(r0)
                return
            Laf:
                r1 = move-exception
                X.C19882812k3.LIZ(r1)
                org.reactivestreams.Subscription r0 = r15.upstream
                r0.cancel()
                r9.clear()
                r7.addThrowable(r1)
                java.lang.Throwable r0 = r7.terminate()
                r8.onError(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.mixed.FlowableConcatMapSingle.ConcatMapSingleSubscriber.drain():void");
        }

        public void innerSuccess(R r) throws Throwable {
            this.item = r;
            this.state = 2;
            drain();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) throws Throwable {
            C1632400sTL.LIZ(this.requested, j);
            drain();
        }

        public void innerError(Throwable th) throws Throwable {
            if (this.errors.addThrowable(th)) {
                if (this.errorMode != ErrorMode.END) {
                    this.upstream.cancel();
                }
                this.state = 0;
                drain();
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }

        @Override // X.InterfaceC1631510sRu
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

        @Override // X.InterfaceC1631510sRu
        public void onNext(T t2) throws Throwable {
            if (!this.queue.offer(t2)) {
                this.upstream.cancel();
                onError(new MissingBackpressureException("queue full?!"));
            } else {
                drain();
            }
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(this.prefetch);
            }
        }

        public ConcatMapSingleSubscriber(InterfaceC1631510sRu<? super R> interfaceC1631510sRu, Function<? super T, ? extends SingleSource<? extends R>> function, int i, ErrorMode errorMode) {
            this.downstream = interfaceC1631510sRu;
            this.mapper = function;
            this.prefetch = i;
            this.errorMode = errorMode;
            this.queue = new SpscArrayQueue(i);
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super R> interfaceC1631510sRu) {
        this.b.LJJIJIL(new ConcatMapSingleSubscriber(interfaceC1631510sRu, this.c, this.e, this.d));
    }

    public FlowableConcatMapSingle(Flowable flowable, AFunctionS452S0100000_19 aFunctionS452S0100000_19, ErrorMode errorMode) {
        this.b = flowable;
        this.c = aFunctionS452S0100000_19;
        this.d = errorMode;
    }
}
