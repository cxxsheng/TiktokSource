package rx.internal.operators;

import X.C1634270sWM;
import X.C1H4I;
import X.C1H6A;
import X.C1H8A;
import X.C2179221AAj;
import X.C2355771H3k;
import X.C2356161H4x;
import X.C2357211H8y;
import X.C2357711HAw;
import X.C2357721HAx;
import X.InterfaceC2355561H2p;
import X.InterfaceC2355971H4e;
import X.InterfaceC2356081H4p;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rx.Emitter$BackpressureMode;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.MissingBackpressureException;
import rx.internal.subscriptions.CancellableSubscription;

/* loaded from: classes48.dex */
public final class OnSubscribeCreate<T> implements Observable.OnSubscribe<T> {
    public final C1H4I<Object> a;
    public final Emitter$BackpressureMode b;

    public static final class BufferEmitter<T> extends BaseEmitter<T> {
        public static final long serialVersionUID = 2427151001689639875L;
        public volatile boolean done;
        public Throwable error;
        public final Queue<Object> queue;
        public final AtomicInteger wip;

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter
        public void onRequested() {
            drain();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, X.InterfaceC2355561H2p
        public void onCompleted() {
            this.done = true;
            drain();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter
        public void onUnsubscribed() {
            if (this.wip.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x005b, code lost:
        
            if (r2 == 0) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x005d, code lost:
        
            X.C2355771H3k.LJI(r12, r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0060, code lost:
        
            r6 = r12.wip.addAndGet(-r6);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drain() {
            /*
                r12 = this;
                java.util.concurrent.atomic.AtomicInteger r0 = r12.wip
                int r0 = r0.getAndIncrement()
                if (r0 == 0) goto L9
                return
            L9:
                rx.Subscriber<? super T> r5 = r12.actual
                java.util.Queue<java.lang.Object> r4 = r12.queue
                r6 = 1
            Le:
                long r10 = r12.get()
                r8 = 0
                r2 = 0
            L16:
                int r0 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
                if (r0 == 0) goto L3b
                boolean r0 = r5.isUnsubscribed()
                if (r0 == 0) goto L24
                r4.clear()
                return
            L24:
                boolean r7 = r12.done
                java.lang.Object r1 = r4.poll()
                if (r1 != 0) goto L39
                r0 = 1
            L2d:
                if (r7 == 0) goto L57
                if (r0 == 0) goto L6a
                java.lang.Throwable r0 = r12.error
                if (r0 == 0) goto L76
                super.onError(r0)
                return
            L39:
                r0 = 0
                goto L2d
            L3b:
                boolean r0 = r5.isUnsubscribed()
                if (r0 == 0) goto L45
                r4.clear()
                return
            L45:
                boolean r1 = r12.done
                boolean r0 = r4.isEmpty()
                if (r1 == 0) goto L59
                if (r0 == 0) goto L59
                java.lang.Throwable r0 = r12.error
                if (r0 == 0) goto L7a
                super.onError(r0)
                return
            L57:
                if (r0 == 0) goto L6a
            L59:
                int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r0 == 0) goto L60
                X.C2355771H3k.LJI(r12, r2)
            L60:
                java.util.concurrent.atomic.AtomicInteger r1 = r12.wip
                int r0 = -r6
                int r6 = r1.addAndGet(r0)
                if (r6 != 0) goto Le
                return
            L6a:
                java.lang.Object r0 = rx.internal.operators.NotificationLite.LIZIZ
                if (r1 != r0) goto L6f
                r1 = 0
            L6f:
                r5.onNext(r1)
                r0 = 1
                long r2 = r2 + r0
                goto L16
            L76:
                super.onCompleted()
                return
            L7a:
                super.onCompleted()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: rx.internal.operators.OnSubscribeCreate.BufferEmitter.drain():void");
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, X.InterfaceC2355561H2p
        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            drain();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, X.InterfaceC2355561H2p
        public void onNext(T t2) {
            Queue<Object> queue = this.queue;
            if (t2 == null) {
                t2 = (T) NotificationLite.LIZIZ;
            }
            queue.offer(t2);
            drain();
        }

        public BufferEmitter(Subscriber<? super T> subscriber, int i) {
            Queue<Object> c1634270sWM;
            super(subscriber);
            if (C2357711HAw.LIZIZ()) {
                c1634270sWM = new C2357721HAx<>(i);
            } else {
                c1634270sWM = new C1634270sWM<>(i);
            }
            this.queue = c1634270sWM;
            this.wip = new AtomicInteger();
        }
    }

    public static final class LatestEmitter<T> extends BaseEmitter<T> {
        public static final long serialVersionUID = 4023437720691792495L;
        public volatile boolean done;
        public Throwable error;
        public final AtomicReference<Object> queue;
        public final AtomicInteger wip;

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter
        public void onRequested() {
            drain();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, X.InterfaceC2355561H2p
        public void onCompleted() {
            this.done = true;
            drain();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter
        public void onUnsubscribed() {
            if (this.wip.getAndIncrement() == 0) {
                this.queue.lazySet(null);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:38:0x0060, code lost:
        
            if (r2 == 0) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0062, code lost:
        
            X.C2355771H3k.LJI(r13, r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0065, code lost:
        
            r6 = r13.wip.addAndGet(-r6);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drain() {
            /*
                r13 = this;
                java.util.concurrent.atomic.AtomicInteger r0 = r13.wip
                int r0 = r0.getAndIncrement()
                if (r0 == 0) goto L9
                return
            L9:
                rx.Subscriber<? super T> r5 = r13.actual
                java.util.concurrent.atomic.AtomicReference<java.lang.Object> r4 = r13.queue
                r6 = 1
            Le:
                long r11 = r13.get()
                r9 = 0
                r2 = 0
            L16:
                int r0 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
                r7 = 0
                r8 = 0
                if (r0 == 0) goto L3d
                boolean r0 = r5.isUnsubscribed()
                if (r0 == 0) goto L26
                r4.lazySet(r8)
                return
            L26:
                boolean r7 = r13.done
                java.lang.Object r1 = r4.getAndSet(r8)
                if (r1 != 0) goto L3b
                r0 = 1
            L2f:
                if (r7 == 0) goto L5c
                if (r0 == 0) goto L6f
                java.lang.Throwable r0 = r13.error
                if (r0 == 0) goto L7b
                super.onError(r0)
                return
            L3b:
                r0 = 0
                goto L2f
            L3d:
                boolean r0 = r5.isUnsubscribed()
                if (r0 == 0) goto L47
                r4.lazySet(r8)
                return
            L47:
                boolean r1 = r13.done
                java.lang.Object r0 = r4.get()
                if (r0 != 0) goto L50
                r7 = 1
            L50:
                if (r1 == 0) goto L5e
                if (r7 == 0) goto L5e
                java.lang.Throwable r0 = r13.error
                if (r0 == 0) goto L7f
                super.onError(r0)
                return
            L5c:
                if (r0 == 0) goto L6f
            L5e:
                int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
                if (r0 == 0) goto L65
                X.C2355771H3k.LJI(r13, r2)
            L65:
                java.util.concurrent.atomic.AtomicInteger r1 = r13.wip
                int r0 = -r6
                int r6 = r1.addAndGet(r0)
                if (r6 != 0) goto Le
                return
            L6f:
                java.lang.Object r0 = rx.internal.operators.NotificationLite.LIZIZ
                if (r1 == r0) goto L74
                r8 = r1
            L74:
                r5.onNext(r8)
                r0 = 1
                long r2 = r2 + r0
                goto L16
            L7b:
                super.onCompleted()
                return
            L7f:
                super.onCompleted()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: rx.internal.operators.OnSubscribeCreate.LatestEmitter.drain():void");
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, X.InterfaceC2355561H2p
        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            drain();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, X.InterfaceC2355561H2p
        public void onNext(T t2) {
            AtomicReference<Object> atomicReference = this.queue;
            if (t2 == null) {
                t2 = (T) NotificationLite.LIZIZ;
            }
            atomicReference.set(t2);
            drain();
        }

        public LatestEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
            this.queue = new AtomicReference<>();
            this.wip = new AtomicInteger();
        }
    }

    public static abstract class BaseEmitter<T> extends AtomicLong implements InterfaceC2355561H2p, InterfaceC2355971H4e, InterfaceC2356081H4p {
        public static final long serialVersionUID = 7326289992464377023L;
        public final Subscriber<? super T> actual;
        public final C2357211H8y serial = new C2357211H8y();

        @Override // X.InterfaceC2355561H2p
        public abstract /* synthetic */ void onNext(T t2);

        public void onRequested() {
        }

        public void onUnsubscribed() {
        }

        @Override // X.InterfaceC2356081H4p
        public final boolean isUnsubscribed() {
            return this.serial.isUnsubscribed();
        }

        public final long requested() {
            return get();
        }

        @Override // X.InterfaceC2356081H4p
        public final void unsubscribe() {
            this.serial.unsubscribe();
            onUnsubscribed();
        }

        @Override // X.InterfaceC2355561H2p
        public void onCompleted() {
            if (this.actual.isUnsubscribed()) {
                return;
            }
            try {
                this.actual.onCompleted();
            } finally {
                this.serial.unsubscribe();
            }
        }

        public final void setSubscription(InterfaceC2356081H4p interfaceC2356081H4p) {
            this.serial.LIZ(interfaceC2356081H4p);
        }

        public BaseEmitter(Subscriber<? super T> subscriber) {
            this.actual = subscriber;
        }

        @Override // X.InterfaceC2355971H4e
        public final void request(long j) {
            if (C2355771H3k.LJII(j)) {
                C2355771H3k.LIZIZ(this, j);
                onRequested();
            }
        }

        public final void setCancellation(C1H8A c1h8a) {
            setSubscription(new CancellableSubscription(c1h8a));
        }

        @Override // X.InterfaceC2355561H2p
        public void onError(Throwable th) {
            if (this.actual.isUnsubscribed()) {
                return;
            }
            try {
                this.actual.onError(th);
            } finally {
                this.serial.unsubscribe();
            }
        }
    }

    public static final class ErrorEmitter<T> extends NoOverflowBaseEmitter<T> {
        public static final long serialVersionUID = 338953216916120960L;
        public boolean done;

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, X.InterfaceC2355561H2p
        public void onCompleted() {
            if (this.done) {
                return;
            }
            this.done = true;
            super.onCompleted();
        }

        @Override // rx.internal.operators.OnSubscribeCreate.NoOverflowBaseEmitter
        public void onOverflow() {
            onError(new MissingBackpressureException("create: could not emit value due to lack of requests"));
        }

        public ErrorEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, X.InterfaceC2355561H2p
        public void onError(Throwable th) {
            if (this.done) {
                C2356161H4x.LIZ(th);
            } else {
                this.done = true;
                super.onError(th);
            }
        }

        @Override // rx.internal.operators.OnSubscribeCreate.NoOverflowBaseEmitter, rx.internal.operators.OnSubscribeCreate.BaseEmitter, X.InterfaceC2355561H2p
        public void onNext(T t2) {
            if (this.done) {
                return;
            }
            super.onNext(t2);
        }
    }

    public static final class DropEmitter<T> extends NoOverflowBaseEmitter<T> {
        public static final long serialVersionUID = 8360058422307496563L;

        @Override // rx.internal.operators.OnSubscribeCreate.NoOverflowBaseEmitter
        public void onOverflow() {
        }

        public DropEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
        }
    }

    public static abstract class NoOverflowBaseEmitter<T> extends BaseEmitter<T> {
        public static final long serialVersionUID = 4127754106204442833L;

        public abstract void onOverflow();

        public NoOverflowBaseEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, X.InterfaceC2355561H2p
        public void onNext(T t2) {
            if (this.actual.isUnsubscribed()) {
                return;
            }
            if (get() != 0) {
                this.actual.onNext(t2);
                C2355771H3k.LJI(this, 1L);
            } else {
                onOverflow();
            }
        }
    }

    public static final class NoneEmitter<T> extends BaseEmitter<T> {
        public static final long serialVersionUID = 3776720187248809713L;

        public NoneEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override // rx.internal.operators.OnSubscribeCreate.BaseEmitter, X.InterfaceC2355561H2p
        public void onNext(T t2) {
            long j;
            if (this.actual.isUnsubscribed()) {
                return;
            }
            this.actual.onNext(t2);
            do {
                j = get();
                if (j == 0) {
                    return;
                }
            } while (!compareAndSet(j, j - 1));
        }
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        BaseEmitter noneEmitter;
        Subscriber subscriber = (Subscriber) obj;
        int i = C2179221AAj.LIZ[this.b.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        noneEmitter = new BufferEmitter(subscriber, C1H6A.c);
                    } else {
                        noneEmitter = new LatestEmitter(subscriber);
                    }
                } else {
                    noneEmitter = new DropEmitter(subscriber);
                }
            } else {
                noneEmitter = new ErrorEmitter(subscriber);
            }
        } else {
            noneEmitter = new NoneEmitter(subscriber);
        }
        subscriber.add(noneEmitter);
        subscriber.setProducer(noneEmitter);
        this.a.call(noneEmitter);
    }

    public OnSubscribeCreate(C1H4I<Object> c1h4i, Emitter$BackpressureMode emitter$BackpressureMode) {
        this.a = c1h4i;
        this.b = emitter$BackpressureMode;
    }
}
