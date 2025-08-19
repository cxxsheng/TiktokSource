package io.reactivex.internal.disposables;

import X.C19882812k3;
import X.InterfaceC1630620sQT;
import io.reactivex.disposables.Disposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class CancellableDisposable extends AtomicReference<InterfaceC1630620sQT> implements Disposable {
    public static final long serialVersionUID = 5718521705281392066L;

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        if (get() == null) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() throws Throwable {
        InterfaceC1630620sQT andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            try {
                andSet.cancel();
            } catch (Exception e) {
                C19882812k3.LIZ(e);
                RxJavaPlugins.LIZJ(e);
            }
        }
    }

    public CancellableDisposable(InterfaceC1630620sQT interfaceC1630620sQT) {
        super(interfaceC1630620sQT);
    }
}
