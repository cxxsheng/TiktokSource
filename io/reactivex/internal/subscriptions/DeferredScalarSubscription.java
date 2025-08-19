package io.reactivex.internal.subscriptions;

import X.InterfaceC1631510sRu;

/* loaded from: classes27.dex */
public class DeferredScalarSubscription<T> extends BasicIntQueueSubscription<T> {
    public static final long serialVersionUID = -2151279923272604993L;
    public final InterfaceC1631510sRu<? super T> downstream;
    public T value;

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
    public void cancel() {
        set(4);
        this.value = null;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
    public final void clear() {
        lazySet(32);
        this.value = null;
    }

    public final boolean isCancelled() {
        if (get() == 4) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
    public final boolean isEmpty() {
        if (get() != 16) {
            return true;
        }
        return false;
    }

    public final boolean tryCancel() {
        if (getAndSet(4) != 4) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
    public final T poll() {
        if (get() != 16) {
            return null;
        }
        lazySet(32);
        T t2 = this.value;
        this.value = null;
        return t2;
    }

    public DeferredScalarSubscription(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.downstream = interfaceC1631510sRu;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1632100sSr
    public final int requestFusion(int i) {
        if ((i & 2) != 0) {
            lazySet(8);
            return 2;
        }
        return 0;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
    public final void request(long j) {
        T t2;
        if (SubscriptionHelper.validate(j)) {
            do {
                int i = get();
                if ((i & (-2)) != 0) {
                    return;
                }
                if (i == 1) {
                    if (compareAndSet(1, 3) && (t2 = this.value) != null) {
                        this.value = null;
                        InterfaceC1631510sRu<? super T> interfaceC1631510sRu = this.downstream;
                        interfaceC1631510sRu.onNext(t2);
                        if (get() != 4) {
                            interfaceC1631510sRu.onComplete();
                            return;
                        }
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(0, 2));
        }
    }

    public final void complete(T t2) {
        int i = get();
        while (i != 8) {
            if ((i & (-3)) != 0) {
                return;
            }
            if (i == 2) {
                lazySet(3);
                InterfaceC1631510sRu<? super T> interfaceC1631510sRu = this.downstream;
                interfaceC1631510sRu.onNext(t2);
                if (get() != 4) {
                    interfaceC1631510sRu.onComplete();
                    return;
                }
                return;
            }
            this.value = t2;
            if (compareAndSet(0, 1)) {
                return;
            }
            i = get();
            if (i == 4) {
                this.value = null;
                return;
            }
        }
        this.value = t2;
        lazySet(16);
        InterfaceC1631510sRu<? super T> interfaceC1631510sRu2 = this.downstream;
        interfaceC1631510sRu2.onNext(t2);
        if (get() != 4) {
            interfaceC1631510sRu2.onComplete();
        }
    }
}
