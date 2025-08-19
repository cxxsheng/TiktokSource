package rx.internal.operators;

import X.C1H8Q;
import X.InterfaceC2355971H4e;
import X.InterfaceC2356081H4p;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.exceptions.OnErrorThrowable;
import rx.internal.operators.NotificationLite;

/* loaded from: classes48.dex */
public final class CachedObservable<T> extends Observable<T> {

    public static final class ReplayProducer<T> extends AtomicLong implements InterfaceC2355971H4e, InterfaceC2356081H4p {
        public static final long serialVersionUID = -2557562030197141021L;
        public final Subscriber<? super T> child;
        public Object[] currentBuffer;
        public int currentIndexInBuffer;
        public boolean emitting;
        public int index;
        public boolean missed;
        public final C1H8Q<T> state;

        @Override // X.InterfaceC2356081H4p
        public boolean isUnsubscribed() {
            if (get() < 0) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2356081H4p
        public void unsubscribe() {
            if (get() >= 0 && getAndSet(-1L) >= 0) {
                C1H8Q<T> c1h8q = this.state;
                synchronized (c1h8q.g) {
                    ReplayProducer<?>[] replayProducerArr = c1h8q.h;
                    int length = replayProducerArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        if (!replayProducerArr[i].equals(this)) {
                            i++;
                        } else if (i >= 0) {
                            if (length == 1) {
                                c1h8q.h = C1H8Q.j;
                                return;
                            }
                            ReplayProducer<?>[] replayProducerArr2 = new ReplayProducer[length - 1];
                            System.arraycopy(replayProducerArr, 0, replayProducerArr2, 0, i);
                            System.arraycopy(replayProducerArr, i + 1, replayProducerArr2, i, (length - i) - 1);
                            c1h8q.h = replayProducerArr2;
                            return;
                        }
                    }
                }
            }
        }

        public void replay() throws Throwable {
            boolean z;
            synchronized (this) {
                if (this.emitting) {
                    this.missed = true;
                    return;
                }
                this.emitting = true;
                try {
                    Subscriber<? super T> subscriber = this.child;
                    while (true) {
                        long j = get();
                        if (j >= 0) {
                            int i = this.state.d;
                            try {
                                if (i != 0) {
                                    Object[] objArr = this.currentBuffer;
                                    if (objArr == null) {
                                        objArr = this.state.b;
                                        this.currentBuffer = objArr;
                                    }
                                    int length = objArr.length - 1;
                                    int i2 = this.index;
                                    int i3 = this.currentIndexInBuffer;
                                    if (j == 0) {
                                        Object obj = objArr[i3];
                                        if (NotificationLite.LIZJ(obj)) {
                                            subscriber.onCompleted();
                                            unsubscribe();
                                            return;
                                        } else if (obj instanceof NotificationLite.OnErrorSentinel) {
                                            subscriber.onError(((NotificationLite.OnErrorSentinel) obj).e);
                                            unsubscribe();
                                            return;
                                        }
                                    } else {
                                        int i4 = 0;
                                        while (i2 < i && j > 0) {
                                            if (!subscriber.isUnsubscribed()) {
                                                if (i3 == length) {
                                                    objArr = (Object[]) objArr[length];
                                                    i3 = 0;
                                                }
                                                Object obj2 = objArr[i3];
                                                try {
                                                    if (!NotificationLite.LIZ(subscriber, obj2)) {
                                                        i3++;
                                                        i2++;
                                                        j--;
                                                        i4++;
                                                    } else {
                                                        try {
                                                            unsubscribe();
                                                            return;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            z = true;
                                                            try {
                                                                Exceptions.throwIfFatal(th);
                                                                unsubscribe();
                                                                if (!(obj2 instanceof NotificationLite.OnErrorSentinel) && !NotificationLite.LIZJ(obj2)) {
                                                                    if (obj2 == NotificationLite.LIZIZ) {
                                                                        obj2 = null;
                                                                    }
                                                                    subscriber.onError(OnErrorThrowable.addValueAsLastCause(th, obj2));
                                                                    return;
                                                                }
                                                                return;
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                if (z) {
                                                                    throw th;
                                                                }
                                                                synchronized (this) {
                                                                    this.emitting = false;
                                                                }
                                                                throw th;
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    z = false;
                                                }
                                            } else {
                                                return;
                                            }
                                        }
                                        if (!subscriber.isUnsubscribed()) {
                                            this.index = i2;
                                            this.currentIndexInBuffer = i3;
                                            this.currentBuffer = objArr;
                                            produced(i4);
                                        } else {
                                            return;
                                        }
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
                                        } catch (Throwable th4) {
                                            th = th4;
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                z = true;
                            }
                        } else {
                            return;
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            }
        }

        public long produced(long j) {
            return addAndGet(-j);
        }

        @Override // X.InterfaceC2355971H4e
        public void request(long j) throws Throwable {
            long j2;
            long j3;
            do {
                j2 = get();
                if (j2 < 0) {
                    return;
                }
                j3 = j2 + j;
                if (j3 < 0) {
                    j3 = Long.MAX_VALUE;
                }
            } while (!compareAndSet(j2, j3));
            replay();
        }

        public ReplayProducer(Subscriber<? super T> subscriber, C1H8Q<T> c1h8q) {
            this.child = subscriber;
            this.state = c1h8q;
        }
    }

    public CachedObservable(Observable.OnSubscribe onSubscribe) {
        super(onSubscribe);
    }

    public static final class CachedSubscribe<T> extends AtomicBoolean implements Observable.OnSubscribe<T> {
        public static final long serialVersionUID = -2817751667698696782L;
        public final C1H8Q<T> state;

        public CachedSubscribe(C1H8Q<T> c1h8q) {
            this.state = c1h8q;
        }

        @Override // rx.Observable.OnSubscribe, X.C1H4I
        public void call(Subscriber<? super T> subscriber) {
            ReplayProducer<?> replayProducer = new ReplayProducer<>(subscriber, this.state);
            C1H8Q<T> c1h8q = this.state;
            synchronized (c1h8q.g) {
                ReplayProducer<?>[] replayProducerArr = c1h8q.h;
                int length = replayProducerArr.length;
                ReplayProducer<?>[] replayProducerArr2 = new ReplayProducer[length + 1];
                System.arraycopy(replayProducerArr, 0, replayProducerArr2, 0, length);
                replayProducerArr2[length] = replayProducer;
                c1h8q.h = replayProducerArr2;
            }
            subscriber.add(replayProducer);
            subscriber.setProducer(replayProducer);
            if (!get() && compareAndSet(false, true)) {
                final C1H8Q<T> c1h8q2 = this.state;
                c1h8q2.getClass();
                Subscriber<? super Object> subscriber2 = new Subscriber<Object>() { // from class: X.1H8v
                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onCompleted() throws Throwable {
                        c1h8q2.onCompleted();
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onError(Throwable th) throws Throwable {
                        c1h8q2.onError(th);
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onNext(Object obj) throws Throwable {
                        c1h8q2.onNext(obj);
                    }
                };
                c1h8q2.g.LIZ(subscriber2);
                c1h8q2.f.unsafeSubscribe(subscriber2);
            }
        }
    }

    public static <T> CachedObservable<T> LIZ(Observable<? extends T> observable, int i) {
        if (i >= 1) {
            return new CachedObservable<>(new CachedSubscribe(new C1H8Q(observable, i)));
        }
        throw new IllegalArgumentException("capacityHint > 0 required");
    }
}
