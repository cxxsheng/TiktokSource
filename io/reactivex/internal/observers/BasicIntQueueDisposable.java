package io.reactivex.internal.observers;

import X.InterfaceC1630060sPZ;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes27.dex */
public abstract class BasicIntQueueDisposable<T> extends AtomicInteger implements InterfaceC1630060sPZ<T> {
    public static final long serialVersionUID = -1001730202384742097L;

    @Override // X.InterfaceC1630070sPa
    public abstract /* synthetic */ void clear();

    @Override // X.InterfaceC1630070sPa
    public abstract /* synthetic */ boolean isEmpty();

    @Override // X.InterfaceC1630070sPa
    public abstract /* synthetic */ T poll();

    @Override // X.InterfaceC1632100sSr
    public abstract /* synthetic */ int requestFusion(int i);

    @Override // X.InterfaceC1630070sPa
    public final boolean offer(T t2) {
        throw new UnsupportedOperationException("Should not be called");
    }

    public final boolean offer(T t2, T t3) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
