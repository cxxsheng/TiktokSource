package rx.internal.producers;

import X.InterfaceC2355971H4e;
import java.util.concurrent.atomic.AtomicInteger;
import rx.Subscriber;
import rx.exceptions.Exceptions;

/* loaded from: classes48.dex */
public final class SingleDelayedProducer<T> extends AtomicInteger implements InterfaceC2355971H4e {
    public static final long serialVersionUID = -2873467947112093874L;
    public final Subscriber<? super T> child;
    public T value;

    public SingleDelayedProducer(Subscriber<? super T> subscriber) {
        this.child = subscriber;
    }

    public void setValue(T t2) {
        do {
            int i = get();
            if (i == 0) {
                this.value = t2;
            } else {
                if (i == 2 && compareAndSet(2, 3)) {
                    Subscriber<? super T> subscriber = this.child;
                    if (!subscriber.isUnsubscribed()) {
                        try {
                            subscriber.onNext(t2);
                            if (!subscriber.isUnsubscribed()) {
                                subscriber.onCompleted();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            Exceptions.throwOrReport(th, subscriber, t2);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
        } while (!compareAndSet(0, 1));
    }

    @Override // X.InterfaceC2355971H4e
    public void request(long j) throws Throwable {
        if (j >= 0) {
            if (j == 0) {
                return;
            }
            do {
                int i = get();
                if (i != 0) {
                    if (i == 1 && compareAndSet(1, 3)) {
                        Subscriber<? super T> subscriber = this.child;
                        T t2 = this.value;
                        if (!subscriber.isUnsubscribed()) {
                            try {
                                subscriber.onNext(t2);
                                if (!subscriber.isUnsubscribed()) {
                                    subscriber.onCompleted();
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                Exceptions.throwOrReport(th, subscriber, t2);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(0, 2));
            return;
        }
        throw new IllegalArgumentException("n >= 0 required");
    }
}
