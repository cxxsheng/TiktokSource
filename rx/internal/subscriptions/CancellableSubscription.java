package rx.internal.subscriptions;

import X.C1H8A;
import X.C2356161H4x;
import X.InterfaceC2356081H4p;
import java.util.concurrent.atomic.AtomicReference;
import rx.exceptions.Exceptions;

/* loaded from: classes48.dex */
public final class CancellableSubscription extends AtomicReference<C1H8A> implements InterfaceC2356081H4p {
    public static final long serialVersionUID = 5718521705281392066L;

    @Override // X.InterfaceC2356081H4p
    public boolean isUnsubscribed() {
        if (get() == null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2356081H4p
    public void unsubscribe() throws Throwable {
        C1H8A andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            try {
                andSet.cancel();
            } catch (Exception e) {
                Exceptions.throwIfFatal(e);
                C2356161H4x.LIZ(e);
            }
        }
    }

    public CancellableSubscription(C1H8A c1h8a) {
        super(c1h8a);
    }
}
