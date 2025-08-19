package rx.internal.operators;

import X.C1H4I;
import X.C1H7D;
import X.C1H8G;
import X.C1H8I;
import X.C1H8L;
import X.C1H9X;
import X.C20344014cF;
import X.C2357101H8n;
import X.C2357201H8x;
import X.InterfaceC2214731BfQ;
import X.InterfaceC2355971H4e;
import X.InterfaceC2356081H4p;
import X.InterfaceC2357091H8m;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rx.Observable;
import rx.Scheduler;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.exceptions.OnErrorThrowable;
import rx.functions.Func0;
import rx.internal.operators.NotificationLite;
import rx.internal.operators.OperatorReplay;

/* loaded from: classes48.dex */
public final class OperatorReplay<T> extends C1H7D<T> implements InterfaceC2356081H4p {
    public static final C1H8G d = new Func0() { // from class: X.1H8G
        @Override // rx.functions.Func0, java.util.concurrent.Callable
        public final Object call() {
            return new OperatorReplay.UnboundedReplayBuffer(16);
        }
    };
    public final Observable<? extends T> a;
    public final AtomicReference<C1H8I<T>> b;
    public final Func0<? extends InterfaceC2357091H8m<T>> c;

    public static final class InnerProducer<T> extends AtomicLong implements InterfaceC2355971H4e, InterfaceC2356081H4p {
        public static final long serialVersionUID = -4453897557930727610L;
        public Subscriber<? super T> child;
        public boolean emitting;
        public Object index;
        public boolean missed;
        public final C1H8I<T> parent;
        public final AtomicLong totalRequested = new AtomicLong();

        public <U> U index() {
            return (U) this.index;
        }

        @Override // X.InterfaceC2356081H4p
        public boolean isUnsubscribed() {
            if (get() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2356081H4p
        public void unsubscribe() {
            if (get() != Long.MIN_VALUE && getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                C1H8I<T> c1h8i = this.parent;
                if (!c1h8i.c) {
                    synchronized (c1h8i.d) {
                        if (!c1h8i.c) {
                            C2357101H8n<InnerProducer<T>> c2357101H8n = c1h8i.d;
                            InnerProducer<T>[] innerProducerArr = c2357101H8n.LIZLLL;
                            int i = c2357101H8n.LIZ;
                            int iHashCode = hashCode() * (-1640531527);
                            int i2 = (iHashCode ^ (iHashCode >>> 16)) & i;
                            InnerProducer<T> innerProducer = innerProducerArr[i2];
                            if (innerProducer != null) {
                                if (innerProducer.equals(this)) {
                                    c2357101H8n.LIZIZ(i2, i, innerProducerArr);
                                } else {
                                    while (true) {
                                        i2 = (i2 + 1) & i;
                                        InnerProducer<T> innerProducer2 = innerProducerArr[i2];
                                        if (innerProducer2 == null) {
                                            break;
                                        } else if (innerProducer2.equals(this)) {
                                            c2357101H8n.LIZIZ(i2, i, innerProducerArr);
                                            break;
                                        }
                                    }
                                }
                            }
                            if (c1h8i.d.LIZIZ == 0) {
                                c1h8i.e = C1H8I.p;
                            }
                            c1h8i.f++;
                        }
                    }
                }
                this.parent.LIZJ(this);
                this.child = null;
            }
        }

        public void addTotalRequested(long j) {
            long j2;
            long j3;
            do {
                j2 = this.totalRequested.get();
                j3 = j2 + j;
                if (j3 < 0) {
                    j3 = Long.MAX_VALUE;
                }
            } while (!this.totalRequested.compareAndSet(j2, j3));
        }

        @Override // X.InterfaceC2355971H4e
        public void request(long j) {
            long j2;
            long j3;
            if (j < 0) {
                return;
            }
            do {
                j2 = get();
                if (j2 == Long.MIN_VALUE) {
                    return;
                }
                if (j2 >= 0 && j == 0) {
                    return;
                }
                j3 = j2 + j;
                if (j3 < 0) {
                    j3 = Long.MAX_VALUE;
                }
            } while (!compareAndSet(j2, j3));
            addTotalRequested(j);
            this.parent.LIZJ(this);
            this.parent.a.replay(this);
        }

        public long produced(long j) {
            long j2;
            long j3;
            if (j <= 0) {
                throw new IllegalArgumentException("Cant produce zero or less");
            }
            do {
                j2 = get();
                if (j2 == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                j3 = j2 - j;
                if (j3 < 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("More produced (");
                    sb.append(j);
                    sb.append(") than requested (");
                    sb.append(j2);
                    sb.append(")");
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
            } while (!compareAndSet(j2, j3));
            return j3;
        }

        public InnerProducer(C1H8I<T> c1h8i, Subscriber<? super T> subscriber) {
            this.parent = c1h8i;
            this.child = subscriber;
        }
    }

    public static class BoundedReplayBuffer<T> extends AtomicReference<Node> implements InterfaceC2357091H8m<T> {
        public static final long serialVersionUID = 2346567790059478686L;
        public long index;
        public int size;
        public Node tail;

        public Object enterTransform(Object obj) {
            return obj;
        }

        public Object leaveTransform(Object obj) {
            return obj;
        }

        public void truncate() {
        }

        public void truncateFinal() {
        }

        public Node getInitialHead() {
            return get();
        }

        public BoundedReplayBuffer() {
            Node node = new Node(null, 0L);
            this.tail = node;
            set(node);
        }

        @Override // X.InterfaceC2357091H8m
        public final void complete() {
            Object objEnterTransform = enterTransform(NotificationLite.LIZ);
            long j = this.index + 1;
            this.index = j;
            addLast(new Node(objEnterTransform, j));
            truncateFinal();
        }

        public boolean hasCompleted() {
            Object obj = this.tail.value;
            if (obj != null && NotificationLite.LIZJ(leaveTransform(obj))) {
                return true;
            }
            return false;
        }

        public boolean hasError() {
            Object obj = this.tail.value;
            if (obj != null && (leaveTransform(obj) instanceof NotificationLite.OnErrorSentinel)) {
                return true;
            }
            return false;
        }

        public final void removeFirst() {
            Node node = get().get();
            if (node != null) {
                this.size--;
                setFirst(node);
                return;
            }
            throw new IllegalStateException("Empty list!");
        }

        public final void setFirst(Node node) {
            set(node);
        }

        public final void addLast(Node node) {
            this.tail.set(node);
            this.tail = node;
            this.size++;
        }

        @Override // X.InterfaceC2357091H8m
        public final void error(Throwable th) {
            Object objEnterTransform = enterTransform(new NotificationLite.OnErrorSentinel(th));
            long j = this.index + 1;
            this.index = j;
            addLast(new Node(objEnterTransform, j));
            truncateFinal();
        }

        @Override // X.InterfaceC2357091H8m
        public final void next(T t2) {
            if (t2 == null) {
                t2 = (T) NotificationLite.LIZIZ;
            }
            Object objEnterTransform = enterTransform(t2);
            long j = this.index + 1;
            this.index = j;
            addLast(new Node(objEnterTransform, j));
            truncate();
        }

        public final void removeSome(int i) {
            Node node = get();
            while (i > 0) {
                node = node.get();
                i--;
                this.size--;
            }
            setFirst(node);
        }

        public final void collect(Collection<? super T> collection) {
            Node initialHead = getInitialHead();
            while (true) {
                initialHead = initialHead.get();
                if (initialHead != null) {
                    Object objLeaveTransform = leaveTransform(initialHead.value);
                    if (!NotificationLite.LIZJ(objLeaveTransform) && !(objLeaveTransform instanceof NotificationLite.OnErrorSentinel)) {
                        if (objLeaveTransform == NotificationLite.LIZIZ) {
                            objLeaveTransform = null;
                        }
                        collection.add(objLeaveTransform);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }

        @Override // X.InterfaceC2357091H8m
        public final void replay(InnerProducer<T> innerProducer) throws Throwable {
            Subscriber<? super T> subscriber;
            Node node;
            synchronized (innerProducer) {
                if (innerProducer.emitting) {
                    innerProducer.missed = true;
                    return;
                }
                innerProducer.emitting = true;
                while (!innerProducer.isUnsubscribed()) {
                    AtomicReference atomicReference = (AtomicReference) innerProducer.index();
                    AtomicReference atomicReference2 = atomicReference;
                    if (atomicReference == null) {
                        Node initialHead = getInitialHead();
                        innerProducer.index = initialHead;
                        innerProducer.addTotalRequested(initialHead.index);
                        atomicReference2 = initialHead;
                    }
                    if (innerProducer.isUnsubscribed() || (subscriber = innerProducer.child) == null) {
                        return;
                    }
                    long j = innerProducer.get();
                    long j2 = 0;
                    AtomicReference atomicReference3 = atomicReference2;
                    while (j2 != j && (node = (Node) atomicReference3.get()) != null) {
                        Object objLeaveTransform = leaveTransform(node.value);
                        try {
                            if (NotificationLite.LIZ(subscriber, objLeaveTransform)) {
                                innerProducer.index = null;
                                return;
                            }
                            j2++;
                            if (innerProducer.isUnsubscribed()) {
                                return;
                            } else {
                                atomicReference3 = node;
                            }
                        } catch (Throwable th) {
                            innerProducer.index = null;
                            Exceptions.throwIfFatal(th);
                            innerProducer.unsubscribe();
                            if (!(objLeaveTransform instanceof NotificationLite.OnErrorSentinel) && !NotificationLite.LIZJ(objLeaveTransform)) {
                                if (objLeaveTransform == NotificationLite.LIZIZ) {
                                    objLeaveTransform = null;
                                }
                                subscriber.onError(OnErrorThrowable.addValueAsLastCause(th, objLeaveTransform));
                                return;
                            }
                            return;
                        }
                    }
                    if (j2 != 0) {
                        innerProducer.index = atomicReference3;
                        if (j != Long.MAX_VALUE) {
                            innerProducer.produced(j2);
                        }
                    }
                    synchronized (innerProducer) {
                        if (!innerProducer.missed) {
                            innerProducer.emitting = false;
                            return;
                        }
                        innerProducer.missed = false;
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC2356081H4p
    public final void unsubscribe() {
        this.b.lazySet(null);
    }

    public static final class SizeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        public static final long serialVersionUID = -5898283885385201806L;
        public final int limit;

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public void truncate() {
            if (this.size > this.limit) {
                removeFirst();
            }
        }

        public SizeBoundReplayBuffer(int i) {
            this.limit = i;
        }
    }

    public static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements InterfaceC2357091H8m<T> {
        public static final long serialVersionUID = 7063189396499112664L;
        public volatile int size;

        @Override // X.InterfaceC2357091H8m
        public void complete() {
            add(NotificationLite.LIZ);
            this.size++;
        }

        public UnboundedReplayBuffer(int i) {
            super(i);
        }

        @Override // X.InterfaceC2357091H8m
        public void error(Throwable th) {
            add(new NotificationLite.OnErrorSentinel(th));
            this.size++;
        }

        @Override // X.InterfaceC2357091H8m
        public void next(T t2) {
            if (t2 == null) {
                t2 = (T) NotificationLite.LIZIZ;
            }
            add(t2);
            this.size++;
        }

        @Override // X.InterfaceC2357091H8m
        public void replay(InnerProducer<T> innerProducer) throws Throwable {
            int iIntValue;
            synchronized (innerProducer) {
                if (innerProducer.emitting) {
                    innerProducer.missed = true;
                    return;
                }
                innerProducer.emitting = true;
                while (!innerProducer.isUnsubscribed()) {
                    int i = this.size;
                    Integer num = (Integer) innerProducer.index();
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Subscriber<? super T> subscriber = innerProducer.child;
                    if (subscriber == null) {
                        return;
                    }
                    long j = innerProducer.get();
                    long j2 = 0;
                    while (j2 != j && iIntValue < i) {
                        Object obj = get(iIntValue);
                        try {
                            if (NotificationLite.LIZ(subscriber, obj) || innerProducer.isUnsubscribed()) {
                                return;
                            }
                            iIntValue++;
                            j2++;
                        } catch (Throwable th) {
                            Exceptions.throwIfFatal(th);
                            innerProducer.unsubscribe();
                            if (!(obj instanceof NotificationLite.OnErrorSentinel) && !NotificationLite.LIZJ(obj)) {
                                if (obj == NotificationLite.LIZIZ) {
                                    obj = null;
                                }
                                subscriber.onError(OnErrorThrowable.addValueAsLastCause(th, obj));
                                return;
                            }
                            return;
                        }
                    }
                    if (j2 != 0) {
                        innerProducer.index = Integer.valueOf(iIntValue);
                        if (j != Long.MAX_VALUE) {
                            innerProducer.produced(j2);
                        }
                    }
                    synchronized (innerProducer) {
                        if (!innerProducer.missed) {
                            innerProducer.emitting = false;
                            return;
                        }
                        innerProducer.missed = false;
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC2356081H4p
    public final boolean isUnsubscribed() {
        C1H8I<T> c1h8i = this.b.get();
        if (c1h8i != null && !c1h8i.isUnsubscribed()) {
            return false;
        }
        return true;
    }

    public static final class SizeAndTimeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        public static final long serialVersionUID = 3457957419649567404L;
        public final int limit;
        public final long maxAgeInMillis;
        public final Scheduler scheduler;

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public Node getInitialHead() {
            Node node;
            long jNow = this.scheduler.now() - this.maxAgeInMillis;
            Node node2 = get();
            Node node3 = node2.get();
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node4 == null) {
                    break;
                }
                Object obj = node4.value;
                Object objLeaveTransform = leaveTransform(obj);
                if (NotificationLite.LIZJ(objLeaveTransform) || (objLeaveTransform instanceof NotificationLite.OnErrorSentinel) || ((C20344014cF) obj).LIZ > jNow) {
                    break;
                }
                node3 = node4.get();
            }
            return node;
        }

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public void truncateFinal() {
            Node node;
            int i;
            long jNow = this.scheduler.now() - this.maxAgeInMillis;
            Node node2 = get();
            Node node3 = node2.get();
            int i2 = 0;
            while (true) {
                node = node2;
                node2 = node3;
                if (node3 == null || (i = this.size) <= 1 || ((C20344014cF) node3.value).LIZ > jNow) {
                    break;
                }
                i2++;
                this.size = i - 1;
                node3 = node3.get();
            }
            if (i2 != 0) {
                setFirst(node);
            }
        }

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public void truncate() {
            Node node;
            long jNow = this.scheduler.now() - this.maxAgeInMillis;
            Node node2 = get();
            Node node3 = node2.get();
            int i = 0;
            while (true) {
                node = node2;
                node2 = node3;
                if (node3 != null) {
                    int i2 = this.size;
                    if (i2 > this.limit) {
                        i++;
                        this.size = i2 - 1;
                        node3 = node3.get();
                    } else {
                        if (((C20344014cF) node3.value).LIZ > jNow) {
                            break;
                        }
                        i++;
                        this.size = i2 - 1;
                        node3 = node3.get();
                    }
                } else {
                    break;
                }
            }
            if (i != 0) {
                setFirst(node);
            }
        }

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public Object leaveTransform(Object obj) {
            return ((C20344014cF) obj).LIZIZ;
        }

        @Override // rx.internal.operators.OperatorReplay.BoundedReplayBuffer
        public Object enterTransform(Object obj) {
            return new C20344014cF(this.scheduler.now(), obj);
        }

        public SizeAndTimeBoundReplayBuffer(int i, long j, Scheduler scheduler) {
            this.scheduler = scheduler;
            this.limit = i;
            this.maxAgeInMillis = j;
        }
    }

    @Override // X.C1H7D
    public final void LIZ(C1H4I<? super InterfaceC2356081H4p> c1h4i) {
        C1H8I<T> c1h8i;
        boolean z;
        loop0: while (true) {
            c1h8i = this.b.get();
            z = false;
            if (c1h8i != null && !c1h8i.isUnsubscribed()) {
                break;
            }
            C1H8I<T> c1h8i2 = new C1H8I<>(this.c.call());
            c1h8i2.add(new C1H9X(new C2357201H8x(c1h8i2)));
            AtomicReference<C1H8I<T>> atomicReference = this.b;
            while (!atomicReference.compareAndSet(c1h8i, c1h8i2)) {
                if (atomicReference.get() != c1h8i) {
                    break;
                }
            }
            c1h8i = c1h8i2;
            break loop0;
        }
        if (!c1h8i.h.get() && c1h8i.h.compareAndSet(false, true)) {
            z = true;
        }
        c1h4i.call(c1h8i);
        if (z) {
            this.a.unsafeSubscribe(c1h8i);
        }
    }

    public static final class Node extends AtomicReference<Node> {
        public static final long serialVersionUID = 245354315435971818L;
        public final long index;
        public final Object value;

        public Node(Object obj, long j) {
            this.value = obj;
            this.index = j;
        }
    }

    public static <T, U, R> Observable<R> LIZIZ(final Func0<? extends C1H7D<U>> func0, final InterfaceC2214731BfQ<? super Observable<U>, ? extends Observable<R>> interfaceC2214731BfQ) {
        return Observable.unsafeCreate(new Observable.OnSubscribe<R>() { // from class: X.1H8E
            @Override // rx.Observable.OnSubscribe, X.C1H4I
            public final void call(Object obj) {
                final Subscriber subscriber = (Subscriber) obj;
                try {
                    C1H7D c1h7d = (C1H7D) func0.call();
                    ((Observable) interfaceC2214731BfQ.call(c1h7d)).subscribe(subscriber);
                    c1h7d.LIZ(new C1H4I<InterfaceC2356081H4p>() { // from class: X.1H8F
                        @Override // X.C1H4I
                        public final void call(InterfaceC2356081H4p interfaceC2356081H4p) {
                            subscriber.add(interfaceC2356081H4p);
                        }
                    });
                } catch (Throwable th) {
                    Exceptions.throwOrReport(th, subscriber);
                }
            }
        });
    }

    public OperatorReplay(C1H8L c1h8l, Observable observable, AtomicReference atomicReference, Func0 func0) {
        super(c1h8l);
        this.a = observable;
        this.b = atomicReference;
        this.c = func0;
    }
}
