package rx.exceptions;

import X.AbstractC2355961H4d;
import X.InterfaceC2355561H2p;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes48.dex */
public final class Exceptions {
    public Exceptions() {
        throw new IllegalStateException("No instances!");
    }

    public static RuntimeException propagate(Throwable th) throws Throwable {
        if ((th instanceof RuntimeException) || (th instanceof Error)) {
            throw th;
        }
        throw new RuntimeException(th);
    }

    public static Throwable getFinalCause(Throwable th) {
        int i = 0;
        while (th.getCause() != null) {
            int i2 = i + 1;
            if (i >= 25) {
                return new RuntimeException("Stack too deep to get final cause");
            }
            th = th.getCause();
            i = i2;
        }
        return th;
    }

    public static void throwIfFatal(Throwable th) throws Throwable {
        if (!(th instanceof OnErrorNotImplementedException) && !(th instanceof OnErrorFailedException) && !(th instanceof OnCompletedFailedException) && !(th instanceof VirtualMachineError) && !(th instanceof ThreadDeath) && !(th instanceof LinkageError)) {
        } else {
            throw th;
        }
    }

    public static void throwIfAny(List<? extends Throwable> list) throws Throwable {
        if (list != null && !list.isEmpty()) {
            if (list.size() == 1) {
                Throwable th = list.get(0);
                if ((th instanceof RuntimeException) || (th instanceof Error)) {
                    throw th;
                }
                throw new RuntimeException(th);
            }
            throw new CompositeException(list);
        }
    }

    public static void throwOrReport(Throwable th, AbstractC2355961H4d<?> abstractC2355961H4d) throws Throwable {
        throwIfFatal(th);
        abstractC2355961H4d.LIZ(th);
    }

    public static void throwOrReport(Throwable th, InterfaceC2355561H2p<?> interfaceC2355561H2p) {
        throwIfFatal(th);
        interfaceC2355561H2p.onError(th);
    }

    public static void addCause(Throwable th, Throwable th2) {
        HashSet hashSet = new HashSet();
        int i = 0;
        while (th.getCause() != null) {
            int i2 = i + 1;
            if (i >= 25) {
                return;
            }
            th = th.getCause();
            if (!hashSet.contains(th.getCause())) {
                hashSet.add(th.getCause());
                i = i2;
            }
        }
        try {
            th.initCause(th2);
        } catch (Throwable unused) {
        }
    }

    public static void throwOrReport(Throwable th, AbstractC2355961H4d<?> abstractC2355961H4d, Object obj) throws Throwable {
        throwIfFatal(th);
        abstractC2355961H4d.LIZ(OnErrorThrowable.addValueAsLastCause(th, obj));
    }

    public static void throwOrReport(Throwable th, InterfaceC2355561H2p<?> interfaceC2355561H2p, Object obj) throws Throwable {
        throwIfFatal(th);
        interfaceC2355561H2p.onError(OnErrorThrowable.addValueAsLastCause(th, obj));
    }
}
