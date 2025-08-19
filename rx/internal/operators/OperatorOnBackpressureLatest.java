package rx.internal.operators;

import X.C2357031H8g;
import X.InterfaceC2355561H2p;
import X.InterfaceC2355971H4e;
import X.InterfaceC2356021H4j;
import X.InterfaceC2356081H4p;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rx.Subscriber;
import rx.internal.operators.OperatorOnBackpressureLatest;

/* loaded from: classes48.dex */
public final class OperatorOnBackpressureLatest<T> implements InterfaceC2356021H4j<T, T> {

    public static final class LatestEmitter<T> extends AtomicLong implements InterfaceC2355971H4e, InterfaceC2356081H4p, InterfaceC2355561H2p<T> {
        public static final Object EMPTY = new Object();
        public static final long serialVersionUID = -1364393685005146274L;
        public final Subscriber<? super T> child;
        public volatile boolean done;
        public boolean emitting;
        public boolean missed;
        public C2357031H8g<? super T> parent;
        public Throwable terminal;
        public final AtomicReference<Object> value = new AtomicReference<>(EMPTY);

        @Override // X.InterfaceC2355561H2p
        public void onCompleted() throws Throwable {
            this.done = true;
            emit();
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
            if (get() >= 0) {
                getAndSet(Long.MIN_VALUE);
            }
        }

        public void emit() throws Throwable {
            Object obj;
            synchronized (this) {
                boolean z = true;
                if (this.emitting) {
                    this.missed = true;
                    return;
                }
                this.emitting = true;
                this.missed = false;
                while (true) {
                    long j = get();
                    if (j != Long.MIN_VALUE) {
                        Object obj2 = this.value.get();
                        if (j > 0 && obj2 != (obj = EMPTY)) {
                            this.child.onNext(obj2);
                            AtomicReference<Object> atomicReference = this.value;
                            while (!atomicReference.compareAndSet(obj2, obj) && atomicReference.get() == obj2) {
                            }
                            produced(1L);
                            obj2 = EMPTY;
                        }
                        if (obj2 == EMPTY && this.done) {
                            Throwable th = this.terminal;
                            if (th != null) {
                                this.child.onError(th);
                            } else {
                                this.child.onCompleted();
                            }
                        }
                        try {
                            synchronized (this) {
                                try {
                                    if (!this.missed) {
                                        this.emitting = false;
                                        return;
                                    }
                                    this.missed = false;
                                } catch (Throwable th2) {
                                    th = th2;
                                    z = false;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            th = th4;
                            if (z) {
                                throw th;
                            }
                            synchronized (this) {
                                this.emitting = false;
                            }
                        }
                    }
                    return;
                }
            }
        }

        @Override // X.InterfaceC2355561H2p
        public void onError(Throwable th) throws Throwable {
            this.terminal = th;
            this.done = true;
            emit();
        }

        @Override // X.InterfaceC2355561H2p
        public void onNext(T t2) throws Throwable {
            this.value.lazySet(t2);
            emit();
        }

        public LatestEmitter(Subscriber<? super T> subscriber) {
            this.child = subscriber;
            lazySet(-4611686018427387904L);
        }

        public long produced(long j) {
            long j2;
            long j3;
            do {
                j2 = get();
                if (j2 < 0) {
                    return j2;
                }
                j3 = j2 - j;
            } while (!compareAndSet(j2, j3));
            return j3;
        }

        @Override // X.InterfaceC2355971H4e
        public void request(long j) throws Throwable {
            long j2;
            long j3;
            if (j >= 0) {
                do {
                    j2 = get();
                    if (j2 == Long.MIN_VALUE) {
                        return;
                    }
                    if (j2 == -4611686018427387904L) {
                        j3 = j;
                    } else {
                        j3 = j2 + j;
                        if (j3 < 0) {
                            j3 = Long.MAX_VALUE;
                        }
                    }
                } while (!compareAndSet(j2, j3));
                if (j2 == -4611686018427387904L) {
                    request(Long.MAX_VALUE);
                }
                emit();
            }
        }
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        final LatestEmitter latestEmitter = new LatestEmitter(subscriber);
        Subscriber<T> subscriber2 = new Subscriber<T>(latestEmitter) { // from class: X.1H8g
            public final OperatorOnBackpressureLatest.LatestEmitter<T> a;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() throws Throwable {
                this.a.onCompleted();
            }

            @Override // rx.Subscriber
            public final void onStart() {
                request(0L);
            }

            {
                this.a = latestEmitter;
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) throws Throwable {
                this.a.onError(th);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(T t2) throws Throwable {
                this.a.onNext(t2);
            }
        };
        latestEmitter.parent = subscriber2;
        subscriber.add(subscriber2);
        subscriber.add(latestEmitter);
        subscriber.setProducer(latestEmitter);
        return subscriber2;
    }
}
