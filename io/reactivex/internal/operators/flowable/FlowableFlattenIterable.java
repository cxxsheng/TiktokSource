package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.C1632400sTL;
import X.C19882812k3;
import X.InterfaceC1630070sPa;
import X.InterfaceC1630650sQW;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import X.InterfaceC1632100sSr;
import io.reactivex.Flowable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableFlattenIterable<T, R> extends AbstractC1632210sT2<T, R> {
    public final Function<? super T, ? extends Iterable<? extends R>> c;
    public final int d;

    public static final class FlattenIterableSubscriber<T, R> extends BasicIntQueueSubscription<R> implements InterfaceC1630820sQn<T> {
        public static final long serialVersionUID = -3096000382929934955L;
        public volatile boolean cancelled;
        public int consumed;
        public Iterator<? extends R> current;
        public volatile boolean done;
        public final InterfaceC1631510sRu<? super R> downstream;
        public int fusionMode;
        public final int limit;
        public final Function<? super T, ? extends Iterable<? extends R>> mapper;
        public final int prefetch;
        public InterfaceC1630070sPa<T> queue;
        public Subscription upstream;
        public final AtomicReference<Throwable> error = new AtomicReference<>();
        public final AtomicLong requested = new AtomicLong();

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public void clear() {
            this.current = null;
            this.queue.clear();
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public boolean isEmpty() {
            if (this.current == null && this.queue.isEmpty()) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC1631510sRu
        public void onComplete() throws Throwable {
            if (this.done) {
                return;
            }
            this.done = true;
            drain();
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public R poll() {
            Iterator<? extends R> it = this.current;
            while (true) {
                if (it == null) {
                    T tPoll = this.queue.poll();
                    if (tPoll == null) {
                        return null;
                    }
                    it = this.mapper.apply(tPoll).iterator();
                    if (!it.hasNext()) {
                        it = null;
                    } else {
                        this.current = it;
                        break;
                    }
                } else {
                    break;
                }
            }
            R next = it.next();
            ObjectHelper.requireNonNull(next, "The iterator returned a null value");
            if (!it.hasNext()) {
                this.current = null;
            }
            return next;
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x0082, code lost:
        
            if (r4 != r13) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0084, code lost:
        
            r1 = r15.done;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x008a, code lost:
        
            if (r6.isEmpty() == false) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x008c, code lost:
        
            if (r9 != null) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x008e, code lost:
        
            r0 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0093, code lost:
        
            if (checkTerminated(r1, r0, r2, r6) == false) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0095, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0096, code lost:
        
            r0 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x009a, code lost:
        
            if (r4 == 0) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00a3, code lost:
        
            if (r13 == Long.MAX_VALUE) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00a5, code lost:
        
            r15.requested.addAndGet(-r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00ab, code lost:
        
            if (r9 != null) goto L88;
         */
        /* JADX WARN: Code restructure failed: missing block: B:91:0x0015, code lost:
        
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drain() throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 291
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFlattenIterable.FlattenIterableSubscriber.drain():void");
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
        public void request(long j) throws Throwable {
            if (SubscriptionHelper.validate(j)) {
                C1632400sTL.LIZ(this.requested, j);
                drain();
            }
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1632100sSr
        public int requestFusion(int i) {
            if ((i & 1) != 0 && this.fusionMode == 1) {
                return 1;
            }
            return 0;
        }

        public void consumedOne(boolean z) {
            if (z) {
                int i = this.consumed + 1;
                if (i == this.limit) {
                    this.consumed = 0;
                    this.upstream.request(i);
                } else {
                    this.consumed = i;
                }
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) throws Throwable {
            if (!this.done && ExceptionHelper.LIZ(this.error, th)) {
                this.done = true;
                drain();
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(T t2) throws Throwable {
            if (this.done) {
                return;
            }
            if (this.fusionMode == 0 && !this.queue.offer(t2)) {
                onError(new MissingBackpressureException("Queue is full?!"));
            } else {
                drain();
            }
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                if (subscription instanceof InterfaceC1630650sQW) {
                    InterfaceC1632100sSr interfaceC1632100sSr = (InterfaceC1632100sSr) subscription;
                    int iRequestFusion = interfaceC1632100sSr.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.fusionMode = iRequestFusion;
                        this.queue = interfaceC1632100sSr;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.fusionMode = iRequestFusion;
                        this.queue = interfaceC1632100sSr;
                        this.downstream.onSubscribe(this);
                        subscription.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                this.downstream.onSubscribe(this);
                subscription.request(this.prefetch);
            }
        }

        public FlattenIterableSubscriber(InterfaceC1631510sRu<? super R> interfaceC1631510sRu, Function<? super T, ? extends Iterable<? extends R>> function, int i) {
            this.downstream = interfaceC1631510sRu;
            this.mapper = function;
            this.prefetch = i;
            this.limit = i - (i >> 2);
        }

        public boolean checkTerminated(boolean z, boolean z2, InterfaceC1631510sRu<?> interfaceC1631510sRu, InterfaceC1630070sPa<?> interfaceC1630070sPa) {
            if (this.cancelled) {
                this.current = null;
                interfaceC1630070sPa.clear();
                return true;
            }
            if (z) {
                if (this.error.get() != null) {
                    Throwable thLIZIZ = ExceptionHelper.LIZIZ(this.error);
                    this.current = null;
                    interfaceC1630070sPa.clear();
                    interfaceC1631510sRu.onError(thLIZIZ);
                    return true;
                }
                if (z2) {
                    interfaceC1631510sRu.onComplete();
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super R> interfaceC1631510sRu) throws Throwable {
        Flowable<T> flowable = this.b;
        if (flowable instanceof Callable) {
            try {
                Object objCall = ((Callable) flowable).call();
                if (objCall == null) {
                    EmptySubscription.complete(interfaceC1631510sRu);
                    return;
                }
                try {
                    FlowableFromIterable.LJJIZ(interfaceC1631510sRu, this.c.apply(objCall).iterator());
                    return;
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    EmptySubscription.error(th, interfaceC1631510sRu);
                    return;
                }
            } catch (Throwable th2) {
                C19882812k3.LIZ(th2);
                EmptySubscription.error(th2, interfaceC1631510sRu);
                return;
            }
        }
        flowable.LJJIJIL(new FlattenIterableSubscriber(interfaceC1631510sRu, this.c, this.d));
    }

    public FlowableFlattenIterable(Flowable<T> flowable, Function<? super T, ? extends Iterable<? extends R>> function, int i) {
        super(flowable);
        this.c = function;
        this.d = i;
    }
}
