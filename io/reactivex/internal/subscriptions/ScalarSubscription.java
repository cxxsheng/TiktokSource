package io.reactivex.internal.subscriptions;

import X.InterfaceC1630650sQW;
import X.InterfaceC1631510sRu;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes27.dex */
public final class ScalarSubscription<T> extends AtomicInteger implements InterfaceC1630650sQW<T> {
    public static final long serialVersionUID = -3830916580126663321L;
    public final InterfaceC1631510sRu<? super T> subscriber;
    public final T value;

    @Override // X.InterfaceC1632100sSr
    public int requestFusion(int i) {
        return i & 1;
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        lazySet(2);
    }

    @Override // X.InterfaceC1630070sPa
    public void clear() {
        lazySet(1);
    }

    public boolean isCancelled() {
        if (get() == 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1630070sPa
    public boolean isEmpty() {
        if (get() != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1630070sPa
    public T poll() {
        if (get() == 0) {
            lazySet(1);
            return this.value;
        }
        return null;
    }

    @Override // X.InterfaceC1630070sPa
    public boolean offer(T t2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j) {
        if (SubscriptionHelper.validate(j) && compareAndSet(0, 1)) {
            InterfaceC1631510sRu<? super T> interfaceC1631510sRu = this.subscriber;
            interfaceC1631510sRu.onNext(this.value);
            if (get() != 2) {
                interfaceC1631510sRu.onComplete();
            }
        }
    }

    public ScalarSubscription(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, T t2) {
        this.subscriber = interfaceC1631510sRu;
        this.value = t2;
    }

    public boolean offer(T t2, T t3) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
