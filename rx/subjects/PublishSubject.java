package rx.subjects;

import X.C1H4E;
import X.C2355771H3k;
import X.InterfaceC2355561H2p;
import X.InterfaceC2355971H4e;
import X.InterfaceC2356081H4p;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.exceptions.MissingBackpressureException;

/* loaded from: classes48.dex */
public final class PublishSubject<T> extends C1H4E<T, T> {
    public final PublishSubjectState<T> a;

    @Override // X.InterfaceC2355561H2p
    public final void onCompleted() {
        this.a.onCompleted();
    }

    public static final class PublishSubjectProducer<T> extends AtomicLong implements InterfaceC2355971H4e, InterfaceC2356081H4p, InterfaceC2355561H2p<T> {
        public static final long serialVersionUID = 6451806817170721536L;
        public final Subscriber<? super T> actual;
        public final PublishSubjectState<T> parent;
        public long produced;

        @Override // X.InterfaceC2356081H4p
        public boolean isUnsubscribed() {
            if (get() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2355561H2p
        public void onCompleted() {
            if (get() != Long.MIN_VALUE) {
                this.actual.onCompleted();
            }
        }

        @Override // X.InterfaceC2356081H4p
        public void unsubscribe() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.remove(this);
            }
        }

        @Override // X.InterfaceC2355561H2p
        public void onError(Throwable th) {
            if (get() != Long.MIN_VALUE) {
                this.actual.onError(th);
            }
        }

        @Override // X.InterfaceC2355971H4e
        public void request(long j) {
            long j2;
            if (C2355771H3k.LJII(j)) {
                do {
                    j2 = get();
                    if (j2 == Long.MIN_VALUE) {
                        return;
                    }
                } while (!compareAndSet(j2, C2355771H3k.LIZ(j2, j)));
            }
        }

        @Override // X.InterfaceC2355561H2p
        public void onNext(T t2) {
            long j = get();
            if (j != Long.MIN_VALUE) {
                long j2 = this.produced;
                if (j != j2) {
                    this.produced = j2 + 1;
                    this.actual.onNext(t2);
                } else {
                    unsubscribe();
                    this.actual.onError(new MissingBackpressureException("PublishSubject: could not emit value due to lack of requests"));
                }
            }
        }

        public PublishSubjectProducer(PublishSubjectState<T> publishSubjectState, Subscriber<? super T> subscriber) {
            this.parent = publishSubjectState;
            this.actual = subscriber;
        }
    }

    public static final class PublishSubjectState<T> extends AtomicReference<PublishSubjectProducer<T>[]> implements Observable.OnSubscribe<T>, InterfaceC2355561H2p<T> {
        public static final PublishSubjectProducer[] EMPTY = new PublishSubjectProducer[0];
        public static final PublishSubjectProducer[] TERMINATED = new PublishSubjectProducer[0];
        public static final long serialVersionUID = -7568940796666027140L;
        public Throwable error;

        public PublishSubjectState() {
            lazySet(EMPTY);
        }

        @Override // X.InterfaceC2355561H2p
        public void onCompleted() {
            for (PublishSubjectProducer<T> publishSubjectProducer : getAndSet(TERMINATED)) {
                publishSubjectProducer.onCompleted();
            }
        }

        public boolean add(PublishSubjectProducer<T> publishSubjectProducer) {
            PublishSubjectProducer<T>[] publishSubjectProducerArr;
            PublishSubjectProducer[] publishSubjectProducerArr2;
            do {
                publishSubjectProducerArr = get();
                if (publishSubjectProducerArr == TERMINATED) {
                    return false;
                }
                int length = publishSubjectProducerArr.length;
                publishSubjectProducerArr2 = new PublishSubjectProducer[length + 1];
                System.arraycopy(publishSubjectProducerArr, 0, publishSubjectProducerArr2, 0, length);
                publishSubjectProducerArr2[length] = publishSubjectProducer;
            } while (!compareAndSet(publishSubjectProducerArr, publishSubjectProducerArr2));
            return true;
        }

        @Override // X.InterfaceC2355561H2p
        public void onNext(T t2) {
            for (PublishSubjectProducer<T> publishSubjectProducer : get()) {
                publishSubjectProducer.onNext(t2);
            }
        }

        @Override // rx.Observable.OnSubscribe, X.C1H4I
        public void call(Subscriber<? super T> subscriber) {
            PublishSubjectProducer<T> publishSubjectProducer = new PublishSubjectProducer<>(this, subscriber);
            subscriber.add(publishSubjectProducer);
            subscriber.setProducer(publishSubjectProducer);
            if (add(publishSubjectProducer)) {
                if (publishSubjectProducer.isUnsubscribed()) {
                    remove(publishSubjectProducer);
                }
            } else {
                Throwable th = this.error;
                if (th != null) {
                    subscriber.onError(th);
                } else {
                    subscriber.onCompleted();
                }
            }
        }

        @Override // X.InterfaceC2355561H2p
        public void onError(Throwable th) throws Throwable {
            this.error = th;
            ArrayList arrayList = null;
            for (PublishSubjectProducer<T> publishSubjectProducer : getAndSet(TERMINATED)) {
                try {
                    publishSubjectProducer.onError(th);
                } catch (Throwable th2) {
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    arrayList.add(th2);
                }
            }
            Exceptions.throwIfAny(arrayList);
        }

        public void remove(PublishSubjectProducer<T> publishSubjectProducer) {
            PublishSubjectProducer<T>[] publishSubjectProducerArr;
            PublishSubjectProducer[] publishSubjectProducerArr2;
            do {
                publishSubjectProducerArr = get();
                if (publishSubjectProducerArr != TERMINATED && publishSubjectProducerArr != EMPTY) {
                    int length = publishSubjectProducerArr.length;
                    for (int i = 0; i < length; i++) {
                        if (publishSubjectProducerArr[i] == publishSubjectProducer) {
                            if (i >= 0) {
                                if (length == 1) {
                                    publishSubjectProducerArr2 = EMPTY;
                                } else {
                                    publishSubjectProducerArr2 = new PublishSubjectProducer[length - 1];
                                    System.arraycopy(publishSubjectProducerArr, 0, publishSubjectProducerArr2, 0, i);
                                    System.arraycopy(publishSubjectProducerArr, i + 1, publishSubjectProducerArr2, i, (length - i) - 1);
                                }
                            } else {
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            } while (!compareAndSet(publishSubjectProducerArr, publishSubjectProducerArr2));
        }
    }

    public static <T> PublishSubject<T> LIZ() {
        return new PublishSubject<>(new PublishSubjectState());
    }

    public PublishSubject(PublishSubjectState<T> publishSubjectState) {
        super(publishSubjectState);
        this.a = publishSubjectState;
    }

    @Override // X.InterfaceC2355561H2p
    public final void onError(Throwable th) throws Throwable {
        this.a.onError(th);
    }

    @Override // X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        this.a.onNext(t2);
    }
}
