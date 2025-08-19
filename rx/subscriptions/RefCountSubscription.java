package rx.subscriptions;

import X.C2356191H5a;
import X.C2357401H9r;
import X.C2357671HAs;
import X.InterfaceC2356081H4p;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes48.dex */
public final class RefCountSubscription implements InterfaceC2356081H4p {
    public static final C2357401H9r c = new C2357401H9r(false, 0);
    public final InterfaceC2356081H4p a;
    public final AtomicReference<C2357401H9r> b = new AtomicReference<>(c);

    public static final class InnerSubscription extends AtomicInteger implements InterfaceC2356081H4p {
        public static final long serialVersionUID = 7005765588239987643L;
        public final RefCountSubscription parent;

        @Override // X.InterfaceC2356081H4p
        public boolean isUnsubscribed() {
            if (get() != 0) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2356081H4p
        public void unsubscribe() {
            C2357401H9r c2357401H9r;
            if (compareAndSet(0, 1)) {
                RefCountSubscription refCountSubscription = this.parent;
                AtomicReference<C2357401H9r> atomicReference = refCountSubscription.b;
                loop0: while (true) {
                    C2357401H9r c2357401H9r2 = atomicReference.get();
                    c2357401H9r2.getClass();
                    c2357401H9r = new C2357401H9r(c2357401H9r2.LIZ, c2357401H9r2.LIZIZ - 1);
                    while (!atomicReference.compareAndSet(c2357401H9r2, c2357401H9r)) {
                        if (atomicReference.get() != c2357401H9r2) {
                            break;
                        }
                    }
                }
                if (c2357401H9r.LIZ && c2357401H9r.LIZIZ == 0) {
                    refCountSubscription.a.unsubscribe();
                }
            }
        }

        public InnerSubscription(RefCountSubscription refCountSubscription) {
            this.parent = refCountSubscription;
        }
    }

    @Override // X.InterfaceC2356081H4p
    public final boolean isUnsubscribed() {
        return this.b.get().LIZ;
    }

    public final InterfaceC2356081H4p LIZ() {
        AtomicReference<C2357401H9r> atomicReference = this.b;
        while (true) {
            C2357401H9r c2357401H9r = atomicReference.get();
            boolean z = c2357401H9r.LIZ;
            if (z) {
                return C2357671HAs.LIZ;
            }
            C2357401H9r c2357401H9r2 = new C2357401H9r(z, c2357401H9r.LIZIZ + 1);
            while (!atomicReference.compareAndSet(c2357401H9r, c2357401H9r2)) {
                if (atomicReference.get() != c2357401H9r) {
                    break;
                }
            }
            return new InnerSubscription(this);
        }
    }

    @Override // X.InterfaceC2356081H4p
    public final void unsubscribe() {
        AtomicReference<C2357401H9r> atomicReference = this.b;
        while (true) {
            C2357401H9r c2357401H9r = atomicReference.get();
            if (c2357401H9r.LIZ) {
                return;
            }
            C2357401H9r c2357401H9r2 = new C2357401H9r(true, c2357401H9r.LIZIZ);
            while (!atomicReference.compareAndSet(c2357401H9r, c2357401H9r2)) {
                if (atomicReference.get() != c2357401H9r) {
                    break;
                }
            }
            if (c2357401H9r2.LIZ && c2357401H9r2.LIZIZ == 0) {
                this.a.unsubscribe();
                return;
            }
            return;
        }
    }

    public RefCountSubscription(C2356191H5a c2356191H5a) {
        this.a = c2356191H5a;
    }
}
