package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.C1632400sTL;
import X.C1633100sUT;
import X.C1633510sV8;
import X.C19882812k3;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import X.InterfaceC1632220sT3;
import io.reactivex.Flowable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableBuffer<T, C extends Collection<? super T>> extends AbstractC1632210sT2<T, C> {
    public final int c;
    public final int d;
    public final Callable<C> e;

    public static final class PublisherBufferOverlappingSubscriber<T, C extends Collection<? super T>> extends AtomicLong implements InterfaceC1630820sQn<T>, Subscription, InterfaceC1632220sT3 {
        public static final long serialVersionUID = -7370244972039324525L;
        public final Callable<C> bufferSupplier;
        public volatile boolean cancelled;
        public boolean done;
        public final InterfaceC1631510sRu<? super C> downstream;
        public int index;
        public long produced;
        public final int size;
        public final int skip;
        public Subscription upstream;
        public final AtomicBoolean once = new AtomicBoolean();
        public final ArrayDeque<C> buffers = new ArrayDeque<>();

        @Override // X.InterfaceC1632220sT3
        public boolean getAsBoolean() {
            return this.cancelled;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
        }

        @Override // X.InterfaceC1631510sRu
        public void onComplete() throws Throwable {
            long j;
            long j2;
            if (this.done) {
                return;
            }
            this.done = true;
            long j3 = this.produced;
            if (j3 != 0) {
                C1632400sTL.LIZLLL(this, j3);
            }
            InterfaceC1631510sRu<? super C> interfaceC1631510sRu = this.downstream;
            ArrayDeque<C> arrayDeque = this.buffers;
            if (arrayDeque.isEmpty()) {
                interfaceC1631510sRu.onComplete();
                return;
            }
            if (C1633510sV8.LIZJ(get(), interfaceC1631510sRu, arrayDeque, this, this)) {
                return;
            }
            do {
                j = get();
                if ((j & Long.MIN_VALUE) != 0) {
                    return;
                } else {
                    j2 = Long.MIN_VALUE | j;
                }
            } while (!compareAndSet(j, j2));
            if (j == 0) {
                return;
            }
            C1633510sV8.LIZJ(j2, interfaceC1631510sRu, arrayDeque, this, this);
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            if (this.done) {
                RxJavaPlugins.LIZJ(th);
                return;
            }
            this.done = true;
            this.buffers.clear();
            this.downstream.onError(th);
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(T t2) throws Throwable {
            if (this.done) {
                return;
            }
            ArrayDeque<C> arrayDeque = this.buffers;
            int i = this.index;
            int i2 = i + 1;
            if (i == 0) {
                try {
                    C cCall = this.bufferSupplier.call();
                    ObjectHelper.requireNonNull(cCall, "The bufferSupplier returned a null buffer");
                    arrayDeque.offer(cCall);
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    cancel();
                    onError(th);
                    return;
                }
            }
            Collection collection = (Collection) arrayDeque.peek();
            if (collection != null && collection.size() + 1 == this.size) {
                arrayDeque.poll();
                collection.add(t2);
                this.produced++;
                this.downstream.onNext(collection);
            }
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                ((Collection) it.next()).add(t2);
            }
            if (i2 == this.skip) {
                i2 = 0;
            }
            this.index = i2;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) throws Throwable {
            long j2;
            if (SubscriptionHelper.validate(j)) {
                InterfaceC1631510sRu<? super C> interfaceC1631510sRu = this.downstream;
                ArrayDeque<C> arrayDeque = this.buffers;
                do {
                    j2 = get();
                } while (!compareAndSet(j2, C1632400sTL.LIZIZ(Long.MAX_VALUE & j2, j) | (j2 & Long.MIN_VALUE)));
                if (j2 == Long.MIN_VALUE) {
                    C1633510sV8.LIZJ(j | Long.MIN_VALUE, interfaceC1631510sRu, arrayDeque, this, this);
                    return;
                }
                if (!this.once.get() && this.once.compareAndSet(false, true)) {
                    this.upstream.request(C1632400sTL.LIZIZ(this.size, C1632400sTL.LIZJ(this.skip, j - 1)));
                } else {
                    this.upstream.request(C1632400sTL.LIZJ(this.skip, j));
                }
            }
        }

        public PublisherBufferOverlappingSubscriber(InterfaceC1631510sRu<? super C> interfaceC1631510sRu, int i, int i2, Callable<C> callable) {
            this.downstream = interfaceC1631510sRu;
            this.size = i;
            this.skip = i2;
            this.bufferSupplier = callable;
        }
    }

    public static final class PublisherBufferSkipSubscriber<T, C extends Collection<? super T>> extends AtomicInteger implements InterfaceC1630820sQn<T>, Subscription {
        public static final long serialVersionUID = -5616169793639412593L;
        public C buffer;
        public final Callable<C> bufferSupplier;
        public boolean done;
        public final InterfaceC1631510sRu<? super C> downstream;
        public int index;
        public final int size;
        public final int skip;
        public Subscription upstream;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.upstream.cancel();
        }

        @Override // X.InterfaceC1631510sRu
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            C c = this.buffer;
            this.buffer = null;
            if (c != null) {
                this.downstream.onNext(c);
            }
            this.downstream.onComplete();
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            if (this.done) {
                RxJavaPlugins.LIZJ(th);
                return;
            }
            this.done = true;
            this.buffer = null;
            this.downstream.onError(th);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.upstream.request(C1632400sTL.LIZIZ(C1632400sTL.LIZJ(j, this.size), C1632400sTL.LIZJ(this.skip - this.size, j - 1)));
                    return;
                }
                this.upstream.request(C1632400sTL.LIZJ(this.skip, j));
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(T t2) throws Throwable {
            if (this.done) {
                return;
            }
            C c = this.buffer;
            int i = this.index;
            int i2 = i + 1;
            if (i == 0) {
                try {
                    C cCall = this.bufferSupplier.call();
                    ObjectHelper.requireNonNull(cCall, "The bufferSupplier returned a null buffer");
                    c = cCall;
                    this.buffer = c;
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    cancel();
                    onError(th);
                    return;
                }
            }
            if (c != null) {
                c.add(t2);
                if (c.size() == this.size) {
                    this.buffer = null;
                    this.downstream.onNext(c);
                }
            }
            if (i2 == this.skip) {
                i2 = 0;
            }
            this.index = i2;
        }

        public PublisherBufferSkipSubscriber(InterfaceC1631510sRu<? super C> interfaceC1631510sRu, int i, int i2, Callable<C> callable) {
            this.downstream = interfaceC1631510sRu;
            this.size = i;
            this.skip = i2;
            this.bufferSupplier = callable;
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super C> interfaceC1631510sRu) {
        int i = this.c;
        int i2 = this.d;
        if (i == i2) {
            this.b.LJJIJIL(new C1633100sUT(interfaceC1631510sRu, i, this.e));
        } else if (i2 > i) {
            this.b.LJJIJIL(new PublisherBufferSkipSubscriber(interfaceC1631510sRu, this.c, this.d, this.e));
        } else {
            this.b.LJJIJIL(new PublisherBufferOverlappingSubscriber(interfaceC1631510sRu, this.c, this.d, this.e));
        }
    }

    public FlowableBuffer(Flowable flowable, Callable callable) {
        super(flowable);
        this.c = 4;
        this.d = 4;
        this.e = callable;
    }
}
