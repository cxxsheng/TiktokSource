package rx.internal.producers;

import X.InterfaceC2355971H4e;
import java.util.concurrent.atomic.AtomicBoolean;
import rx.Subscriber;
import rx.exceptions.Exceptions;

/* loaded from: classes48.dex */
public final class SingleProducer<T> extends AtomicBoolean implements InterfaceC2355971H4e {
    public static final long serialVersionUID = -3353584923995471404L;
    public final Subscriber<? super T> child;
    public final T value;

    @Override // X.InterfaceC2355971H4e
    public void request(long j) throws Throwable {
        if (j >= 0) {
            if (j != 0 && compareAndSet(false, true)) {
                Subscriber<? super T> subscriber = this.child;
                if (subscriber.isUnsubscribed()) {
                    return;
                }
                T t2 = this.value;
                try {
                    subscriber.onNext(t2);
                    if (subscriber.isUnsubscribed()) {
                        return;
                    }
                    subscriber.onCompleted();
                    return;
                } catch (Throwable th) {
                    Exceptions.throwOrReport(th, subscriber, t2);
                    return;
                }
            }
            return;
        }
        throw new IllegalArgumentException("n >= 0 required");
    }

    public SingleProducer(Subscriber<? super T> subscriber, T t2) {
        this.child = subscriber;
        this.value = t2;
    }
}
