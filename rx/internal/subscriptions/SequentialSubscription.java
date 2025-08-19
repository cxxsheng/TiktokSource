package rx.internal.subscriptions;

import X.C2357671HAs;
import X.InterfaceC2356081H4p;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes48.dex */
public final class SequentialSubscription extends AtomicReference<InterfaceC2356081H4p> implements InterfaceC2356081H4p {
    public static final long serialVersionUID = 995205034283130269L;

    public SequentialSubscription() {
    }

    public InterfaceC2356081H4p current() {
        InterfaceC2356081H4p interfaceC2356081H4p = get();
        if (interfaceC2356081H4p == Unsubscribed.INSTANCE) {
            return C2357671HAs.LIZ;
        }
        return interfaceC2356081H4p;
    }

    @Override // X.InterfaceC2356081H4p
    public boolean isUnsubscribed() {
        if (get() == Unsubscribed.INSTANCE) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2356081H4p
    public void unsubscribe() {
        InterfaceC2356081H4p andSet;
        InterfaceC2356081H4p interfaceC2356081H4p = get();
        Unsubscribed unsubscribed = Unsubscribed.INSTANCE;
        if (interfaceC2356081H4p != unsubscribed && (andSet = getAndSet(unsubscribed)) != null && andSet != unsubscribed) {
            andSet.unsubscribe();
        }
    }

    public SequentialSubscription(InterfaceC2356081H4p interfaceC2356081H4p) {
        lazySet(interfaceC2356081H4p);
    }

    public boolean replace(InterfaceC2356081H4p interfaceC2356081H4p) {
        InterfaceC2356081H4p interfaceC2356081H4p2;
        do {
            interfaceC2356081H4p2 = get();
            if (interfaceC2356081H4p2 == Unsubscribed.INSTANCE) {
                if (interfaceC2356081H4p != null) {
                    interfaceC2356081H4p.unsubscribe();
                    return false;
                }
                return false;
            }
        } while (!compareAndSet(interfaceC2356081H4p2, interfaceC2356081H4p));
        return true;
    }

    public boolean update(InterfaceC2356081H4p interfaceC2356081H4p) {
        InterfaceC2356081H4p interfaceC2356081H4p2;
        do {
            interfaceC2356081H4p2 = get();
            if (interfaceC2356081H4p2 == Unsubscribed.INSTANCE) {
                if (interfaceC2356081H4p != null) {
                    interfaceC2356081H4p.unsubscribe();
                    return false;
                }
                return false;
            }
        } while (!compareAndSet(interfaceC2356081H4p2, interfaceC2356081H4p));
        if (interfaceC2356081H4p2 != null) {
            interfaceC2356081H4p2.unsubscribe();
            return true;
        }
        return true;
    }

    public boolean replaceWeak(InterfaceC2356081H4p interfaceC2356081H4p) {
        InterfaceC2356081H4p interfaceC2356081H4p2 = get();
        Unsubscribed unsubscribed = Unsubscribed.INSTANCE;
        if (interfaceC2356081H4p2 == unsubscribed) {
            if (interfaceC2356081H4p != null) {
                interfaceC2356081H4p.unsubscribe();
            }
            return false;
        }
        if (compareAndSet(interfaceC2356081H4p2, interfaceC2356081H4p) || get() != unsubscribed) {
            return true;
        }
        if (interfaceC2356081H4p != null) {
            interfaceC2356081H4p.unsubscribe();
        }
        return false;
    }

    public boolean updateWeak(InterfaceC2356081H4p interfaceC2356081H4p) {
        InterfaceC2356081H4p interfaceC2356081H4p2 = get();
        Unsubscribed unsubscribed = Unsubscribed.INSTANCE;
        if (interfaceC2356081H4p2 == unsubscribed) {
            if (interfaceC2356081H4p != null) {
                interfaceC2356081H4p.unsubscribe();
            }
            return false;
        }
        if (compareAndSet(interfaceC2356081H4p2, interfaceC2356081H4p)) {
            return true;
        }
        InterfaceC2356081H4p interfaceC2356081H4p3 = get();
        if (interfaceC2356081H4p != null) {
            interfaceC2356081H4p.unsubscribe();
        }
        if (interfaceC2356081H4p3 != unsubscribed) {
            return false;
        }
        return true;
    }
}
