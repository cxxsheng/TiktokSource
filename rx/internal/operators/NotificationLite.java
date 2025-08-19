package rx.internal.operators;

import X.InterfaceC2355561H2p;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class NotificationLite {
    public static final Object LIZ = new Serializable() { // from class: rx.internal.operators.NotificationLite.1
        public static final long serialVersionUID = 1;

        public String toString() {
            return "Notification=>Completed";
        }
    };
    public static final Object LIZIZ = new Serializable() { // from class: rx.internal.operators.NotificationLite.2
        public static final long serialVersionUID = 2;

        public String toString() {
            return "Notification=>NULL";
        }
    };

    public static final class OnErrorSentinel implements Serializable {
        public static final long serialVersionUID = 3;
        public final Throwable e;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Notification=>Error:");
            sb.append(this.e);
            return StringBuilderCache.release(sb);
        }

        public OnErrorSentinel(Throwable th) {
            this.e = th;
        }
    }

    public static Object LIZIZ(Throwable th) {
        return new OnErrorSentinel(th);
    }

    public static boolean LIZJ(Object obj) {
        if (obj == LIZ) {
            return true;
        }
        return false;
    }

    public static <T> boolean LIZ(InterfaceC2355561H2p<? super T> interfaceC2355561H2p, Object obj) {
        if (obj == LIZ) {
            interfaceC2355561H2p.onCompleted();
            return true;
        }
        if (obj == LIZIZ) {
            interfaceC2355561H2p.onNext(null);
            return false;
        }
        if (obj != null) {
            if (obj.getClass() == OnErrorSentinel.class) {
                interfaceC2355561H2p.onError(((OnErrorSentinel) obj).e);
                return true;
            }
            interfaceC2355561H2p.onNext(obj);
            return false;
        }
        throw new IllegalArgumentException("The lite notification can not be null");
    }
}
