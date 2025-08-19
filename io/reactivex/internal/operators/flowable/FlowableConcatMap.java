package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.C1631880sSV;
import X.C1632330sTE;
import X.C1632390sTK;
import X.C19882812k3;
import X.InterfaceC1630070sPa;
import X.InterfaceC1630650sQW;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import X.InterfaceC1632100sSr;
import X.InterfaceC1632340sTF;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableConcatMap<T, R> extends AbstractC1632210sT2<T, R> {
    public final Function<? super T, ? extends Publisher<? extends R>> c;
    public final int d;
    public final ErrorMode e;

    public static abstract class BaseConcatMapSubscriber<T, R> extends AtomicInteger implements InterfaceC1630820sQn<T>, InterfaceC1632340sTF<R>, Subscription {
        public static final long serialVersionUID = -3511336836796789179L;
        public volatile boolean active;
        public volatile boolean cancelled;
        public int consumed;
        public volatile boolean done;
        public final int limit;
        public final Function<? super T, ? extends Publisher<? extends R>> mapper;
        public final int prefetch;
        public InterfaceC1630070sPa<T> queue;
        public int sourceMode;
        public Subscription upstream;
        public final ConcatMapInner<R> inner = new ConcatMapInner<>(this);
        public final AtomicThrowable errors = new AtomicThrowable();

        @Override // org.reactivestreams.Subscription
        public abstract /* synthetic */ void cancel();

        public abstract void drain();

        @Override // X.InterfaceC1632340sTF
        public abstract /* synthetic */ void innerError(Throwable th);

        @Override // X.InterfaceC1632340sTF
        public abstract /* synthetic */ void innerNext(T t2);

        @Override // X.InterfaceC1631510sRu
        public abstract /* synthetic */ void onError(Throwable th);

        @Override // org.reactivestreams.Subscription
        public abstract /* synthetic */ void request(long j);

        public abstract void subscribeActual();

        @Override // X.InterfaceC1632340sTF
        public final void innerComplete() {
            this.active = false;
            drain();
        }

        @Override // X.InterfaceC1631510sRu
        public final void onComplete() {
            this.done = true;
            drain();
        }

        @Override // X.InterfaceC1631510sRu
        public final void onNext(T t2) {
            if (this.sourceMode != 2 && !this.queue.offer(t2)) {
                this.upstream.cancel();
                onError(new IllegalStateException("Queue full?!"));
            } else {
                drain();
            }
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                if (subscription instanceof InterfaceC1630650sQW) {
                    InterfaceC1632100sSr interfaceC1632100sSr = (InterfaceC1632100sSr) subscription;
                    int iRequestFusion = interfaceC1632100sSr.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.sourceMode = iRequestFusion;
                        this.queue = interfaceC1632100sSr;
                        this.done = true;
                        subscribeActual();
                        drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = iRequestFusion;
                        this.queue = interfaceC1632100sSr;
                        subscribeActual();
                        subscription.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                subscribeActual();
                subscription.request(this.prefetch);
            }
        }

        public BaseConcatMapSubscriber(Function<? super T, ? extends Publisher<? extends R>> function, int i) {
            this.mapper = function;
            this.prefetch = i;
            this.limit = i - (i >> 2);
        }
    }

    public static final class ConcatMapDelayed<T, R> extends BaseConcatMapSubscriber<T, R> {
        public static final long serialVersionUID = -2945777694260521066L;
        public final InterfaceC1631510sRu<? super R> downstream;
        public final boolean veryEnd;

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        public void subscribeActual() {
            this.downstream.onSubscribe(this);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.inner.cancel();
                this.upstream.cancel();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        public void drain() throws Throwable {
            boolean z;
            if (getAndIncrement() == 0) {
                while (!this.cancelled) {
                    if (!this.active) {
                        boolean z2 = this.done;
                        if (z2 && !this.veryEnd && this.errors.get() != null) {
                            this.downstream.onError(this.errors.terminate());
                            return;
                        }
                        try {
                            T tPoll = this.queue.poll();
                            if (tPoll == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z2) {
                                if (z) {
                                    Throwable thTerminate = this.errors.terminate();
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
                            try {
                                Publisher<? extends R> publisherApply = this.mapper.apply(tPoll);
                                ObjectHelper.requireNonNull(publisherApply, "The mapper returned a null Publisher");
                                Publisher<? extends R> publisher = publisherApply;
                                if (this.sourceMode != 1) {
                                    int i = this.consumed + 1;
                                    if (i == this.limit) {
                                        this.consumed = 0;
                                        this.upstream.request(i);
                                    } else {
                                        this.consumed = i;
                                    }
                                }
                                if (publisher instanceof Callable) {
                                    try {
                                        Object objCall = ((Callable) publisher).call();
                                        if (objCall == null) {
                                            continue;
                                        } else if (this.inner.isUnbounded()) {
                                            this.downstream.onNext(objCall);
                                        } else {
                                            this.active = true;
                                            ConcatMapInner<R> concatMapInner = this.inner;
                                            concatMapInner.setSubscription(new C1632390sTK(objCall, concatMapInner));
                                        }
                                    } catch (Throwable th) {
                                        C19882812k3.LIZ(th);
                                        this.upstream.cancel();
                                        this.errors.addThrowable(th);
                                        this.downstream.onError(this.errors.terminate());
                                        return;
                                    }
                                } else {
                                    this.active = true;
                                    publisher.subscribe(this.inner);
                                }
                            } catch (Throwable th2) {
                                C19882812k3.LIZ(th2);
                                this.upstream.cancel();
                                this.errors.addThrowable(th2);
                                this.downstream.onError(this.errors.terminate());
                                return;
                            }
                        } catch (Throwable th3) {
                            C19882812k3.LIZ(th3);
                            this.upstream.cancel();
                            this.errors.addThrowable(th3);
                            this.downstream.onError(this.errors.terminate());
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber, X.InterfaceC1632340sTF
        public void innerNext(R r) {
            this.downstream.onNext(r);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber, org.reactivestreams.Subscription
        public void request(long j) {
            this.inner.request(j);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber, X.InterfaceC1632340sTF
        public void innerError(Throwable th) {
            if (this.errors.addThrowable(th)) {
                if (!this.veryEnd) {
                    this.upstream.cancel();
                    this.done = true;
                }
                this.active = false;
                drain();
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber, X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            if (this.errors.addThrowable(th)) {
                this.done = true;
                drain();
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }

        public ConcatMapDelayed(InterfaceC1631510sRu<? super R> interfaceC1631510sRu, Function<? super T, ? extends Publisher<? extends R>> function, int i, boolean z) {
            super(function, i);
            this.downstream = interfaceC1631510sRu;
            this.veryEnd = z;
        }
    }

    public static final class ConcatMapImmediate<T, R> extends BaseConcatMapSubscriber<T, R> {
        public static final long serialVersionUID = 7898995095634264146L;
        public final InterfaceC1631510sRu<? super R> downstream;
        public final AtomicInteger wip;

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        public void subscribeActual() {
            this.downstream.onSubscribe(this);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.inner.cancel();
                this.upstream.cancel();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        public void drain() throws Throwable {
            boolean z;
            if (this.wip.getAndIncrement() == 0) {
                while (!this.cancelled) {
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
                                    this.downstream.onComplete();
                                    return;
                                }
                            } else if (!z) {
                            }
                            try {
                                Publisher<? extends R> publisherApply = this.mapper.apply(tPoll);
                                ObjectHelper.requireNonNull(publisherApply, "The mapper returned a null Publisher");
                                Publisher<? extends R> publisher = publisherApply;
                                if (this.sourceMode != 1) {
                                    int i = this.consumed + 1;
                                    if (i == this.limit) {
                                        this.consumed = 0;
                                        this.upstream.request(i);
                                    } else {
                                        this.consumed = i;
                                    }
                                }
                                if (publisher instanceof Callable) {
                                    try {
                                        Object objCall = ((Callable) publisher).call();
                                        if (objCall == null) {
                                            continue;
                                        } else if (this.inner.isUnbounded()) {
                                            if (get() == 0 && compareAndSet(0, 1)) {
                                                this.downstream.onNext(objCall);
                                                if (!compareAndSet(1, 0)) {
                                                    this.downstream.onError(this.errors.terminate());
                                                    return;
                                                }
                                            }
                                        } else {
                                            this.active = true;
                                            ConcatMapInner<R> concatMapInner = this.inner;
                                            concatMapInner.setSubscription(new C1632390sTK(objCall, concatMapInner));
                                        }
                                    } catch (Throwable th) {
                                        C19882812k3.LIZ(th);
                                        this.upstream.cancel();
                                        this.errors.addThrowable(th);
                                        this.downstream.onError(this.errors.terminate());
                                        return;
                                    }
                                } else {
                                    this.active = true;
                                    publisher.subscribe(this.inner);
                                }
                            } catch (Throwable th2) {
                                C19882812k3.LIZ(th2);
                                this.upstream.cancel();
                                this.errors.addThrowable(th2);
                                this.downstream.onError(this.errors.terminate());
                                return;
                            }
                        } catch (Throwable th3) {
                            C19882812k3.LIZ(th3);
                            this.upstream.cancel();
                            this.errors.addThrowable(th3);
                            this.downstream.onError(this.errors.terminate());
                            return;
                        }
                    }
                    if (this.wip.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber, org.reactivestreams.Subscription
        public void request(long j) {
            this.inner.request(j);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber, X.InterfaceC1632340sTF
        public void innerError(Throwable th) {
            if (this.errors.addThrowable(th)) {
                this.upstream.cancel();
                if (getAndIncrement() == 0) {
                    this.downstream.onError(this.errors.terminate());
                    return;
                }
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber, X.InterfaceC1632340sTF
        public void innerNext(R r) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.downstream.onNext(r);
                if (compareAndSet(1, 0)) {
                    return;
                }
                this.downstream.onError(this.errors.terminate());
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber, X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            if (this.errors.addThrowable(th)) {
                this.inner.cancel();
                if (getAndIncrement() == 0) {
                    this.downstream.onError(this.errors.terminate());
                    return;
                }
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }

        public ConcatMapImmediate(InterfaceC1631510sRu<? super R> interfaceC1631510sRu, Function<? super T, ? extends Publisher<? extends R>> function, int i) {
            super(function, i);
            this.downstream = interfaceC1631510sRu;
            this.wip = new AtomicInteger();
        }
    }

    public static final class ConcatMapInner<R> extends SubscriptionArbiter implements InterfaceC1630820sQn<R> {
        public static final long serialVersionUID = 897683679971470653L;
        public final InterfaceC1632340sTF<R> parent;
        public long produced;

        @Override // X.InterfaceC1631510sRu
        public void onComplete() {
            long j = this.produced;
            if (j != 0) {
                this.produced = 0L;
                produced(j);
            }
            this.parent.innerComplete();
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            setSubscription(subscription);
        }

        public ConcatMapInner(InterfaceC1632340sTF<R> interfaceC1632340sTF) {
            super(false);
            this.parent = interfaceC1632340sTF;
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(R r) {
            this.produced++;
            this.parent.innerNext(r);
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            long j = this.produced;
            if (j != 0) {
                this.produced = 0L;
                produced(j);
            }
            this.parent.innerError(th);
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super R> interfaceC1631510sRu) {
        if (C1631880sSV.LIZ(this.b, interfaceC1631510sRu, this.c)) {
            return;
        }
        this.b.subscribe(LJJIZ(interfaceC1631510sRu, this.c, this.d, this.e));
    }

    public FlowableConcatMap(Flowable flowable, Function function, ErrorMode errorMode) {
        super(flowable);
        this.c = function;
        this.d = 2;
        this.e = errorMode;
    }

    public static <T, R> InterfaceC1631510sRu<T> LJJIZ(InterfaceC1631510sRu<? super R> interfaceC1631510sRu, Function<? super T, ? extends Publisher<? extends R>> function, int i, ErrorMode errorMode) {
        int i2 = C1632330sTE.LIZ[errorMode.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                return new ConcatMapImmediate(interfaceC1631510sRu, function, i);
            }
            return new ConcatMapDelayed(interfaceC1631510sRu, function, i, true);
        }
        return new ConcatMapDelayed(interfaceC1631510sRu, function, i, false);
    }
}
