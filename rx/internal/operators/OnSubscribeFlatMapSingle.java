package rx.internal.operators;

import X.AbstractC2355961H4d;
import X.C1H50;
import X.C1H9X;
import X.C1HC9;
import X.C1HCE;
import X.C2355771H3k;
import X.C2356011H4i;
import X.C2356031H4k;
import X.C2356161H4x;
import X.C2356191H5a;
import X.C2357711HAw;
import X.InterfaceC2214731BfQ;
import X.InterfaceC2355971H4e;
import X.InterfaceC2356001H4h;
import X.InterfaceC2356081H4p;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.internal.operators.NotificationLite;
import rx.internal.operators.OnSubscribeFlatMapSingle;
import rx.internal.util.ExceptionsUtils;
import rx.internal.util.atomic.LinkedQueueNode;
import rx.plugins.RxJavaHooks$10;

/* loaded from: classes48.dex */
public final class OnSubscribeFlatMapSingle<T, R> implements Observable.OnSubscribe<R> {
    public final Observable<T> a;
    public final InterfaceC2214731BfQ<? super T, ? extends C2356011H4i<? extends R>> b;
    public final boolean c;
    public final int d;

    public static final class FlatMapSingleSubscriber<T, R> extends Subscriber<T> {
        public final Subscriber<? super R> a;
        public final InterfaceC2214731BfQ<? super T, ? extends C2356011H4i<? extends R>> b;
        public final boolean c;
        public final int d;
        public final Queue<Object> i;
        public volatile boolean k;
        public volatile boolean l;
        public final AtomicInteger e = new AtomicInteger();
        public final AtomicReference<Throwable> h = new AtomicReference<>();
        public final FlatMapSingleSubscriber<T, R>.Requested j = new Requested();
        public final C2356191H5a g = new C2356191H5a();
        public final AtomicInteger f = new AtomicInteger();

        public final class Requested extends AtomicLong implements InterfaceC2355971H4e, InterfaceC2356081H4p {
            public static final long serialVersionUID = -887187595446742742L;

            @Override // X.InterfaceC2356081H4p
            public boolean isUnsubscribed() {
                return FlatMapSingleSubscriber.this.l;
            }

            @Override // X.InterfaceC2356081H4p
            public void unsubscribe() {
                FlatMapSingleSubscriber.this.l = true;
                FlatMapSingleSubscriber.this.unsubscribe();
                if (FlatMapSingleSubscriber.this.e.getAndIncrement() == 0) {
                    FlatMapSingleSubscriber.this.i.clear();
                }
            }

            public void produced(long j) {
                C2355771H3k.LJI(this, j);
            }

            public Requested() {
            }

            @Override // X.InterfaceC2355971H4e
            public void request(long j) {
                if (j > 0) {
                    C2355771H3k.LIZIZ(this, j);
                    FlatMapSingleSubscriber.this.LIZ();
                }
            }
        }

        @Override // rx.Subscriber, X.InterfaceC2355561H2p
        public final void onCompleted() {
            this.k = true;
            LIZ();
        }

        /* JADX WARN: Code restructure failed: missing block: B:59:0x00bd, code lost:
        
            if (r2 == 0) goto L65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00bf, code lost:
        
            r15.j.produced(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x00c6, code lost:
        
            if (r15.k != false) goto L65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x00cd, code lost:
        
            if (r15.d == Integer.MAX_VALUE) goto L65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x00cf, code lost:
        
            request(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00d2, code lost:
        
            r8 = r15.e.addAndGet(-r8);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ() {
            /*
                Method dump skipped, instructions count: 241
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: rx.internal.operators.OnSubscribeFlatMapSingle.FlatMapSingleSubscriber.LIZ():void");
        }

        @Override // rx.Subscriber, X.InterfaceC2355561H2p
        public final void onError(Throwable th) throws Throwable {
            if (this.c) {
                ExceptionsUtils.addThrowable(this.h, th);
            } else {
                this.g.unsubscribe();
                AtomicReference<Throwable> atomicReference = this.h;
                while (!atomicReference.compareAndSet(null, th)) {
                    if (atomicReference.get() != null) {
                        C2356161H4x.LIZ(th);
                        return;
                    }
                }
            }
            this.k = true;
            LIZ();
        }

        @Override // rx.Subscriber, X.InterfaceC2355561H2p
        public final void onNext(T t2) throws Throwable {
            Throwable th;
            try {
                C2356011H4i<? extends R> c2356011H4iCall = this.b.call(t2);
                if (c2356011H4iCall != null) {
                    AbstractC2355961H4d<R> abstractC2355961H4d = new AbstractC2355961H4d<R>() { // from class: X.1H5Z
                        @Override // X.AbstractC2355961H4d
                        public final void LIZIZ(R r) {
                            OnSubscribeFlatMapSingle.FlatMapSingleSubscriber flatMapSingleSubscriber = this.b;
                            Queue<Object> queue = flatMapSingleSubscriber.i;
                            if (r == null) {
                                r = (R) NotificationLite.LIZIZ;
                            }
                            queue.offer(r);
                            flatMapSingleSubscriber.g.LIZIZ(this);
                            flatMapSingleSubscriber.f.decrementAndGet();
                            flatMapSingleSubscriber.LIZ();
                        }

                        @Override // X.AbstractC2355961H4d
                        public final void LIZ(Throwable th2) throws Throwable {
                            OnSubscribeFlatMapSingle.FlatMapSingleSubscriber flatMapSingleSubscriber = this.b;
                            if (flatMapSingleSubscriber.c) {
                                ExceptionsUtils.addThrowable(flatMapSingleSubscriber.h, th2);
                                flatMapSingleSubscriber.g.LIZIZ(this);
                                if (!flatMapSingleSubscriber.k && flatMapSingleSubscriber.d != Integer.MAX_VALUE) {
                                    flatMapSingleSubscriber.request(1L);
                                }
                            } else {
                                flatMapSingleSubscriber.g.unsubscribe();
                                flatMapSingleSubscriber.unsubscribe();
                                AtomicReference<Throwable> atomicReference = flatMapSingleSubscriber.h;
                                while (!atomicReference.compareAndSet(null, th2)) {
                                    if (atomicReference.get() != null) {
                                        C2356161H4x.LIZ(th2);
                                        return;
                                    }
                                }
                                flatMapSingleSubscriber.k = true;
                            }
                            flatMapSingleSubscriber.f.decrementAndGet();
                            flatMapSingleSubscriber.LIZ();
                        }
                    };
                    this.g.LIZ(abstractC2355961H4d);
                    this.f.incrementAndGet();
                    try {
                        InterfaceC2356001H4h<? extends R> interfaceC2356001H4h = c2356011H4iCall.LIZ;
                        C2356031H4k c2356031H4k = C2356161H4x.LJFF;
                        if (c2356031H4k != null) {
                            interfaceC2356001H4h = (InterfaceC2356001H4h) c2356031H4k.call(c2356011H4iCall, interfaceC2356001H4h);
                        }
                        interfaceC2356001H4h.call(abstractC2355961H4d);
                        C1H50 c1h50 = C2356161H4x.LJIIIZ;
                        if (c1h50 != null) {
                            c1h50.call(abstractC2355961H4d);
                        }
                    } catch (Throwable th2) {
                        Exceptions.throwIfFatal(th2);
                        try {
                            RxJavaHooks$10 rxJavaHooks$10 = C2356161H4x.LJIIJJI;
                            if (rxJavaHooks$10 != null) {
                                rxJavaHooks$10.call(th2);
                                th = th2;
                            } else {
                                th = th2;
                            }
                            abstractC2355961H4d.LIZ(th);
                            new C1H9X();
                        } finally {
                        }
                    }
                } else {
                    throw new NullPointerException("The mapper returned a null Single");
                }
            } catch (Throwable th3) {
                Exceptions.throwIfFatal(th3);
                unsubscribe();
                onError(th3);
            }
        }

        public FlatMapSingleSubscriber(Subscriber<? super R> subscriber, InterfaceC2214731BfQ<? super T, ? extends C2356011H4i<? extends R>> interfaceC2214731BfQ, boolean z, int i) {
            long j;
            this.a = subscriber;
            this.b = interfaceC2214731BfQ;
            this.c = z;
            this.d = i;
            if (C2357711HAw.LIZIZ()) {
                this.i = new C1HCE<E>() { // from class: X.1HCC
                    {
                        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>();
                        this.c = linkedQueueNode;
                        do {
                        } while (!C2177531A3w.LIZ(C2357711HAw.LIZ, this, C1HCG.b, this.a, linkedQueueNode));
                    }

                    @Override // java.util.Queue
                    public final E peek() {
                        LinkedQueueNode<E> linkedQueueNodeLvNext;
                        LinkedQueueNode<E> linkedQueueNode = this.c;
                        LinkedQueueNode<E> linkedQueueNodeLvNext2 = linkedQueueNode.lvNext();
                        if (linkedQueueNodeLvNext2 != null) {
                            return linkedQueueNodeLvNext2.lpValue();
                        }
                        if (linkedQueueNode == LIZ()) {
                            return null;
                        }
                        do {
                            linkedQueueNodeLvNext = linkedQueueNode.lvNext();
                        } while (linkedQueueNodeLvNext == null);
                        return linkedQueueNodeLvNext.lpValue();
                    }

                    @Override // java.util.Queue
                    public final E poll() {
                        LinkedQueueNode<E> linkedQueueNodeLvNext;
                        LinkedQueueNode<E> linkedQueueNode = this.c;
                        LinkedQueueNode<E> linkedQueueNodeLvNext2 = linkedQueueNode.lvNext();
                        if (linkedQueueNodeLvNext2 != null) {
                            E andNullValue = linkedQueueNodeLvNext2.getAndNullValue();
                            this.c = linkedQueueNodeLvNext2;
                            return andNullValue;
                        }
                        if (linkedQueueNode == LIZ()) {
                            return null;
                        }
                        do {
                            linkedQueueNodeLvNext = linkedQueueNode.lvNext();
                        } while (linkedQueueNodeLvNext == null);
                        E andNullValue2 = linkedQueueNodeLvNext.getAndNullValue();
                        this.c = linkedQueueNodeLvNext;
                        return andNullValue2;
                    }

                    @Override // java.util.Queue
                    public final boolean offer(E e) {
                        LinkedQueueNode<E> linkedQueueNode;
                        if (e != null) {
                            LinkedQueueNode<E> linkedQueueNode2 = new LinkedQueueNode<>(e);
                            do {
                                linkedQueueNode = this.a;
                            } while (!C2177531A3w.LIZ(C2357711HAw.LIZ, this, C1HCG.b, linkedQueueNode, linkedQueueNode2));
                            linkedQueueNode.soNext(linkedQueueNode2);
                            return true;
                        }
                        throw new NullPointerException("null elements not allowed");
                    }
                };
            } else {
                this.i = new C1HC9<E>() { // from class: X.1HCA
                    {
                        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>();
                        this.b.lazySet(linkedQueueNode);
                        this.a.getAndSet(linkedQueueNode);
                    }

                    @Override // java.util.Queue
                    public final E peek() {
                        LinkedQueueNode<E> linkedQueueNodeLvNext;
                        LinkedQueueNode<E> linkedQueueNode = this.b.get();
                        LinkedQueueNode<E> linkedQueueNodeLvNext2 = linkedQueueNode.lvNext();
                        if (linkedQueueNodeLvNext2 != null) {
                            return linkedQueueNodeLvNext2.lpValue();
                        }
                        if (linkedQueueNode == this.a.get()) {
                            return null;
                        }
                        do {
                            linkedQueueNodeLvNext = linkedQueueNode.lvNext();
                        } while (linkedQueueNodeLvNext == null);
                        return linkedQueueNodeLvNext.lpValue();
                    }

                    @Override // java.util.Queue
                    public final E poll() {
                        LinkedQueueNode<E> linkedQueueNodeLvNext;
                        LinkedQueueNode<E> linkedQueueNode = this.b.get();
                        LinkedQueueNode<E> linkedQueueNodeLvNext2 = linkedQueueNode.lvNext();
                        if (linkedQueueNodeLvNext2 != null) {
                            E andNullValue = linkedQueueNodeLvNext2.getAndNullValue();
                            this.b.lazySet(linkedQueueNodeLvNext2);
                            return andNullValue;
                        }
                        if (linkedQueueNode == this.a.get()) {
                            return null;
                        }
                        do {
                            linkedQueueNodeLvNext = linkedQueueNode.lvNext();
                        } while (linkedQueueNodeLvNext == null);
                        E andNullValue2 = linkedQueueNodeLvNext.getAndNullValue();
                        this.b.lazySet(linkedQueueNodeLvNext);
                        return andNullValue2;
                    }

                    @Override // java.util.Queue
                    public final boolean offer(E e) {
                        if (e != null) {
                            LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>(e);
                            this.a.getAndSet(linkedQueueNode).soNext(linkedQueueNode);
                            return true;
                        }
                        throw new NullPointerException("null elements not allowed");
                    }
                };
            }
            if (i != Integer.MAX_VALUE) {
                j = i;
            } else {
                j = Long.MAX_VALUE;
            }
            request(j);
        }
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        FlatMapSingleSubscriber flatMapSingleSubscriber = new FlatMapSingleSubscriber(subscriber, this.b, this.c, this.d);
        subscriber.add(flatMapSingleSubscriber.g);
        subscriber.add(flatMapSingleSubscriber.j);
        subscriber.setProducer(flatMapSingleSubscriber.j);
        this.a.unsafeSubscribe(flatMapSingleSubscriber);
    }

    public OnSubscribeFlatMapSingle(Observable<T> observable, InterfaceC2214731BfQ<? super T, ? extends C2356011H4i<? extends R>> interfaceC2214731BfQ, boolean z, int i) {
        if (interfaceC2214731BfQ != null) {
            if (i > 0) {
                this.a = observable;
                this.b = interfaceC2214731BfQ;
                this.c = z;
                this.d = i;
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("maxConcurrency > 0 required but it was ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        throw new NullPointerException("mapper is null");
    }
}
