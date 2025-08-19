package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.C1631880sSV;
import X.C1632400sTL;
import X.C1632780sTx;
import X.C19882812k3;
import X.InterfaceC1630070sPa;
import X.InterfaceC1630650sQW;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import X.InterfaceC1632100sSr;
import X.InterfaceC1632270sT8;
import io.reactivex.Flowable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableFlatMap<T, U> extends AbstractC1632210sT2<T, U> {
    public final Function<? super T, ? extends Publisher<? extends U>> c;
    public final boolean d;
    public final int e;
    public final int f;

    public static final class InnerSubscriber<T, U> extends AtomicReference<Subscription> implements InterfaceC1630820sQn<U>, Disposable {
        public static final long serialVersionUID = -4606175640614850599L;
        public final int bufferSize;
        public volatile boolean done;
        public int fusionMode;
        public final long id;
        public final int limit;
        public final MergeSubscriber<T, U> parent;
        public long produced;
        public volatile InterfaceC1630070sPa<U> queue;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            SubscriptionHelper.cancel(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            if (get() == SubscriptionHelper.CANCELLED) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC1631510sRu
        public void onComplete() throws Throwable {
            this.done = true;
            this.parent.drain();
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) throws Throwable {
            lazySet(SubscriptionHelper.CANCELLED);
            this.parent.innerError(this, th);
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(U u) throws Throwable {
            if (this.fusionMode != 2) {
                this.parent.tryEmit(u, this);
            } else {
                this.parent.drain();
            }
        }

        public void requestMore(long j) {
            if (this.fusionMode != 1) {
                long j2 = this.produced + j;
                if (j2 >= this.limit) {
                    this.produced = 0L;
                    get().request(j2);
                } else {
                    this.produced = j2;
                }
            }
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) throws Throwable {
            if (SubscriptionHelper.setOnce(this, subscription)) {
                if (subscription instanceof InterfaceC1630650sQW) {
                    InterfaceC1632100sSr interfaceC1632100sSr = (InterfaceC1632100sSr) subscription;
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
                subscription.request(this.bufferSize);
            }
        }

        public InnerSubscriber(MergeSubscriber<T, U> mergeSubscriber, long j) {
            this.id = j;
            this.parent = mergeSubscriber;
            int i = mergeSubscriber.bufferSize;
            this.bufferSize = i;
            this.limit = i >> 2;
        }
    }

    public static final class MergeSubscriber<T, U> extends AtomicInteger implements InterfaceC1630820sQn<T>, Subscription {
        public static final long serialVersionUID = -2117620485640801370L;
        public final int bufferSize;
        public volatile boolean cancelled;
        public final boolean delayErrors;
        public volatile boolean done;
        public final InterfaceC1631510sRu<? super U> downstream;
        public final AtomicThrowable errs = new AtomicThrowable();
        public long lastId;
        public int lastIndex;
        public final Function<? super T, ? extends Publisher<? extends U>> mapper;
        public final int maxConcurrency;
        public volatile InterfaceC1632270sT8<U> queue;
        public final AtomicLong requested;
        public int scalarEmitted;
        public final int scalarLimit;
        public final AtomicReference<InnerSubscriber<?, ?>[]> subscribers;
        public long uniqueId;
        public Subscription upstream;
        public static final InnerSubscriber<?, ?>[] EMPTY = new InnerSubscriber[0];
        public static final InnerSubscriber<?, ?>[] CANCELLED = new InnerSubscriber[0];

        public void clearScalarQueue() {
            InterfaceC1632270sT8<U> interfaceC1632270sT8 = this.queue;
            if (interfaceC1632270sT8 != null) {
                interfaceC1632270sT8.clear();
            }
        }

        public void drain() throws Throwable {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onComplete() throws Throwable {
            if (this.done) {
                return;
            }
            this.done = true;
            drain();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            InterfaceC1632270sT8<U> interfaceC1632270sT8;
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                disposeAll();
                if (getAndIncrement() == 0 && (interfaceC1632270sT8 = this.queue) != null) {
                    interfaceC1632270sT8.clear();
                }
            }
        }

        public InterfaceC1630070sPa<U> getMainQueue() {
            InterfaceC1632270sT8<U> spscArrayQueue = this.queue;
            if (spscArrayQueue == null) {
                if (this.maxConcurrency == Integer.MAX_VALUE) {
                    spscArrayQueue = new C1632780sTx<>(this.bufferSize);
                } else {
                    spscArrayQueue = new SpscArrayQueue<>(this.maxConcurrency);
                }
                this.queue = spscArrayQueue;
            }
            return spscArrayQueue;
        }

        public boolean checkTerminate() {
            if (this.cancelled) {
                clearScalarQueue();
                return true;
            }
            if (!this.delayErrors && this.errs.get() != null) {
                clearScalarQueue();
                Throwable thTerminate = this.errs.terminate();
                if (thTerminate != ExceptionHelper.LIZ) {
                    this.downstream.onError(thTerminate);
                }
                return true;
            }
            return false;
        }

        public void disposeAll() {
            InnerSubscriber<?, ?>[] andSet;
            InnerSubscriber<?, ?>[] innerSubscriberArr = this.subscribers.get();
            InnerSubscriber<?, ?>[] innerSubscriberArr2 = CANCELLED;
            if (innerSubscriberArr != innerSubscriberArr2 && (andSet = this.subscribers.getAndSet(innerSubscriberArr2)) != innerSubscriberArr2) {
                for (InnerSubscriber<?, ?> innerSubscriber : andSet) {
                    innerSubscriber.dispose();
                }
                Throwable thTerminate = this.errs.terminate();
                if (thTerminate != null && thTerminate != ExceptionHelper.LIZ) {
                    RxJavaPlugins.LIZJ(thTerminate);
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:79:0x00f1, code lost:
        
            if (r2 == r17) goto L88;
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x00f3, code lost:
        
            if (r19 != false) goto L87;
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x00f5, code lost:
        
            r20 = r22.requested.addAndGet(-r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x00fc, code lost:
        
            r13.requestMore(r2);
            r1 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x0103, code lost:
        
            if (r20 == r1) goto L153;
         */
        /* JADX WARN: Code restructure failed: missing block: B:85:0x0105, code lost:
        
            if (r14 == null) goto L154;
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x0107, code lost:
        
            r17 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:87:0x010a, code lost:
        
            r20 = Long.MAX_VALUE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x0110, code lost:
        
            r1 = 0;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:142:0x0050 A[EDGE_INSN: B:142:0x0050->B:24:0x0050 BREAK  A[LOOP:1: B:11:0x0027->B:146:?], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:145:0x004e A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drainLoop() throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 397
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFlatMap.MergeSubscriber.drainLoop():void");
        }

        public InterfaceC1630070sPa<U> getInnerQueue(InnerSubscriber<T, U> innerSubscriber) {
            InterfaceC1630070sPa<U> interfaceC1630070sPa = innerSubscriber.queue;
            if (interfaceC1630070sPa == null) {
                SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.bufferSize);
                innerSubscriber.queue = spscArrayQueue;
                return spscArrayQueue;
            }
            return interfaceC1630070sPa;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) throws Throwable {
            if (SubscriptionHelper.validate(j)) {
                C1632400sTL.LIZ(this.requested, j);
                drain();
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) throws Throwable {
            if (this.done) {
                RxJavaPlugins.LIZJ(th);
            } else if (this.errs.addThrowable(th)) {
                this.done = true;
                drain();
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean addInner(InnerSubscriber<T, U> innerSubscriber) {
            while (true) {
                InnerSubscriber<?, ?>[] innerSubscriberArr = this.subscribers.get();
                if (innerSubscriberArr == CANCELLED) {
                    innerSubscriber.dispose();
                    return false;
                }
                int length = innerSubscriberArr.length;
                InnerSubscriber[] innerSubscriberArr2 = new InnerSubscriber[length + 1];
                System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr2, 0, length);
                innerSubscriberArr2[length] = innerSubscriber;
                AtomicReference<InnerSubscriber<?, ?>[]> atomicReference = this.subscribers;
                while (!atomicReference.compareAndSet(innerSubscriberArr, innerSubscriberArr2)) {
                    if (atomicReference.get() != innerSubscriberArr) {
                        break;
                    }
                }
                return true;
            }
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                if (!this.cancelled) {
                    int i = this.maxConcurrency;
                    if (i == Integer.MAX_VALUE) {
                        subscription.request(Long.MAX_VALUE);
                    } else {
                        subscription.request(i);
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void removeInner(InnerSubscriber<T, U> innerSubscriber) {
            InnerSubscriber<?, ?>[] innerSubscriberArr;
            while (true) {
                InnerSubscriber<?, ?>[] innerSubscriberArr2 = this.subscribers.get();
                int length = innerSubscriberArr2.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (innerSubscriberArr2[i] != innerSubscriber) {
                    i++;
                    if (i >= length) {
                        return;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        innerSubscriberArr = EMPTY;
                    } else {
                        innerSubscriberArr = new InnerSubscriber[length - 1];
                        System.arraycopy(innerSubscriberArr2, 0, innerSubscriberArr, 0, i);
                        System.arraycopy(innerSubscriberArr2, i + 1, innerSubscriberArr, i, (length - i) - 1);
                    }
                    AtomicReference<InnerSubscriber<?, ?>[]> atomicReference = this.subscribers;
                    while (!atomicReference.compareAndSet(innerSubscriberArr2, innerSubscriberArr)) {
                        if (atomicReference.get() != innerSubscriberArr2) {
                            break;
                        }
                    }
                    return;
                }
                return;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.InterfaceC1631510sRu
        public void onNext(T t2) throws Throwable {
            if (this.done) {
                return;
            }
            try {
                Publisher<? extends U> publisherApply = this.mapper.apply(t2);
                ObjectHelper.requireNonNull(publisherApply, "The mapper returned a null Publisher");
                Publisher<? extends U> publisher = publisherApply;
                if (publisher instanceof Callable) {
                    try {
                        Object objCall = ((Callable) publisher).call();
                        if (objCall != null) {
                            tryEmitScalar(objCall);
                            return;
                        }
                        if (this.maxConcurrency != Integer.MAX_VALUE && !this.cancelled) {
                            int i = this.scalarEmitted + 1;
                            this.scalarEmitted = i;
                            int i2 = this.scalarLimit;
                            if (i == i2) {
                                this.scalarEmitted = 0;
                                this.upstream.request(i2);
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        C19882812k3.LIZ(th);
                        this.errs.addThrowable(th);
                        drain();
                        return;
                    }
                }
                long j = this.uniqueId;
                this.uniqueId = 1 + j;
                InnerSubscriber innerSubscriber = new InnerSubscriber(this, j);
                if (addInner(innerSubscriber)) {
                    publisher.subscribe(innerSubscriber);
                }
            } catch (Throwable th2) {
                C19882812k3.LIZ(th2);
                this.upstream.cancel();
                onError(th2);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x005c A[RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void tryEmitScalar(U r9) throws java.lang.Throwable {
            /*
                r8 = this;
                int r0 = r8.get()
                java.lang.String r7 = "Scalar queue full?!"
                if (r0 != 0) goto L72
                r3 = 0
                r0 = 1
                boolean r0 = r8.compareAndSet(r3, r0)
                if (r0 == 0) goto L72
                java.util.concurrent.atomic.AtomicLong r0 = r8.requested
                long r5 = r0.get()
                X.0sT8<U> r4 = r8.queue
                r1 = 0
                int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                if (r0 == 0) goto L5d
                if (r4 == 0) goto L26
                boolean r0 = r4.isEmpty()
                if (r0 == 0) goto L63
            L26:
                X.0sRu<? super U> r0 = r8.downstream
                r0.onNext(r9)
                r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                if (r0 == 0) goto L39
                java.util.concurrent.atomic.AtomicLong r0 = r8.requested
                r0.decrementAndGet()
            L39:
                int r1 = r8.maxConcurrency
                r0 = 2147483647(0x7fffffff, float:NaN)
                if (r1 == r0) goto L56
                boolean r0 = r8.cancelled
                if (r0 != 0) goto L56
                int r0 = r8.scalarEmitted
                int r1 = r0 + 1
                r8.scalarEmitted = r1
                int r0 = r8.scalarLimit
                if (r1 != r0) goto L56
                r8.scalarEmitted = r3
                org.reactivestreams.Subscription r2 = r8.upstream
                long r0 = (long) r0
                r2.request(r0)
            L56:
                int r0 = r8.decrementAndGet()
                if (r0 != 0) goto L8c
                return
            L5d:
                if (r4 != 0) goto L63
                X.0sPa r4 = r8.getMainQueue()
            L63:
                boolean r0 = r4.offer(r9)
                if (r0 != 0) goto L56
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                r0.<init>(r7)
                r8.onError(r0)
                return
            L72:
                X.0sPa r0 = r8.getMainQueue()
                boolean r0 = r0.offer(r9)
                if (r0 != 0) goto L85
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                r0.<init>(r7)
                r8.onError(r0)
                return
            L85:
                int r0 = r8.getAndIncrement()
                if (r0 == 0) goto L8c
                return
            L8c:
                r8.drainLoop()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFlatMap.MergeSubscriber.tryEmitScalar(java.lang.Object):void");
        }

        public void innerError(InnerSubscriber<T, U> innerSubscriber, Throwable th) throws Throwable {
            if (this.errs.addThrowable(th)) {
                innerSubscriber.done = true;
                if (!this.delayErrors) {
                    this.upstream.cancel();
                    for (InnerSubscriber<?, ?> innerSubscriber2 : this.subscribers.getAndSet(CANCELLED)) {
                        innerSubscriber2.dispose();
                    }
                }
                drain();
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0044 A[RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void tryEmit(U r8, io.reactivex.internal.operators.flowable.FlowableFlatMap.InnerSubscriber<T, U> r9) throws java.lang.Throwable {
            /*
                r7 = this;
                int r0 = r7.get()
                java.lang.String r4 = "Inner queue full?!"
                if (r0 != 0) goto L5a
                r1 = 0
                r0 = 1
                boolean r0 = r7.compareAndSet(r1, r0)
                if (r0 == 0) goto L5a
                java.util.concurrent.atomic.AtomicLong r0 = r7.requested
                long r5 = r0.get()
                X.0sPa<U> r3 = r9.queue
                r1 = 0
                int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                if (r0 == 0) goto L45
                if (r3 == 0) goto L26
                boolean r0 = r3.isEmpty()
                if (r0 == 0) goto L4b
            L26:
                X.0sRu<? super U> r0 = r7.downstream
                r0.onNext(r8)
                r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                if (r0 == 0) goto L39
                java.util.concurrent.atomic.AtomicLong r0 = r7.requested
                r0.decrementAndGet()
            L39:
                r0 = 1
                r9.requestMore(r0)
            L3e:
                int r0 = r7.decrementAndGet()
                if (r0 != 0) goto L7d
                return
            L45:
                if (r3 != 0) goto L4b
                X.0sPa r3 = r7.getInnerQueue(r9)
            L4b:
                boolean r0 = r3.offer(r8)
                if (r0 != 0) goto L3e
                io.reactivex.exceptions.MissingBackpressureException r0 = new io.reactivex.exceptions.MissingBackpressureException
                r0.<init>(r4)
                r7.onError(r0)
                return
            L5a:
                X.0sPa<U> r1 = r9.queue
                if (r1 != 0) goto L67
                io.reactivex.internal.queue.SpscArrayQueue r1 = new io.reactivex.internal.queue.SpscArrayQueue
                int r0 = r7.bufferSize
                r1.<init>(r0)
                r9.queue = r1
            L67:
                boolean r0 = r1.offer(r8)
                if (r0 != 0) goto L76
                io.reactivex.exceptions.MissingBackpressureException r0 = new io.reactivex.exceptions.MissingBackpressureException
                r0.<init>(r4)
                r7.onError(r0)
                return
            L76:
                int r0 = r7.getAndIncrement()
                if (r0 == 0) goto L7d
                return
            L7d:
                r7.drainLoop()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFlatMap.MergeSubscriber.tryEmit(java.lang.Object, io.reactivex.internal.operators.flowable.FlowableFlatMap$InnerSubscriber):void");
        }

        public MergeSubscriber(InterfaceC1631510sRu<? super U> interfaceC1631510sRu, Function<? super T, ? extends Publisher<? extends U>> function, boolean z, int i, int i2) {
            AtomicReference<InnerSubscriber<?, ?>[]> atomicReference = new AtomicReference<>();
            this.subscribers = atomicReference;
            this.requested = new AtomicLong();
            this.downstream = interfaceC1631510sRu;
            this.mapper = function;
            this.delayErrors = z;
            this.maxConcurrency = i;
            this.bufferSize = i2;
            this.scalarLimit = Math.max(1, i >> 1);
            atomicReference.lazySet(EMPTY);
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super U> interfaceC1631510sRu) {
        if (C1631880sSV.LIZ(this.b, interfaceC1631510sRu, this.c)) {
            return;
        }
        this.b.LJJIJIL(new MergeSubscriber(interfaceC1631510sRu, this.c, this.d, this.e, this.f));
    }

    public FlowableFlatMap(Flowable flowable, Function function, int i, int i2) {
        super(flowable);
        this.c = function;
        this.d = false;
        this.e = i;
        this.f = i2;
    }
}
