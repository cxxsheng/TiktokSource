package io.reactivex.internal.subscriptions;

import X.InterfaceC1630650sQW;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes27.dex */
public abstract class BasicIntQueueSubscription<T> extends AtomicInteger implements InterfaceC1630650sQW<T> {
    public static final long serialVersionUID = -6671519529404341862L;

    public abstract /* synthetic */ void cancel();

    public abstract /* synthetic */ void clear();

    public abstract /* synthetic */ boolean isEmpty();

    public abstract /* synthetic */ T poll();

    public abstract /* synthetic */ void request(long j);

    public abstract /* synthetic */ int requestFusion(int i);

    @Override // X.InterfaceC1630070sPa
    public final boolean offer(T t2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public final boolean offer(T t2, T t3) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
