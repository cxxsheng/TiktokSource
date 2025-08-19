package rx;

/* loaded from: classes48.dex */
public final class Notification<T> {
    public static final Notification<Void> LIZLLL = new Notification<>(Kind.OnCompleted, null, null);
    public final Kind LIZ;
    public final Throwable LIZIZ;
    public final T LIZJ;

    public enum Kind {
        OnNext,
        OnError,
        OnCompleted
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode();
        if (this.LIZ == Kind.OnNext && this.LIZJ != null) {
            iHashCode = (iHashCode * 31) + this.LIZJ.hashCode();
        }
        if (this.LIZ == Kind.OnError && this.LIZIZ != null) {
            return (iHashCode * 31) + this.LIZIZ.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append('[');
        sb.append(super.toString());
        sb.append(' ');
        sb.append(this.LIZ);
        if (this.LIZ == Kind.OnNext && this.LIZJ != null) {
            sb.append(' ');
            sb.append(this.LIZJ);
        }
        if (this.LIZ == Kind.OnError && this.LIZIZ != null) {
            sb.append(' ');
            sb.append(this.LIZIZ.getMessage());
        }
        sb.append(']');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj.getClass() != Notification.class) {
            return false;
        }
        Notification notification = (Notification) obj;
        if (notification.LIZ != this.LIZ) {
            return false;
        }
        T t2 = this.LIZJ;
        T t3 = notification.LIZJ;
        if (t2 != t3 && (t2 == null || !t2.equals(t3))) {
            return false;
        }
        Throwable th = this.LIZIZ;
        Throwable th2 = notification.LIZIZ;
        if (th != th2 && (th == null || !th.equals(th2))) {
            return false;
        }
        return true;
    }

    public Notification(Kind kind, T t2, Throwable th) {
        this.LIZJ = t2;
        this.LIZIZ = th;
        this.LIZ = kind;
    }
}
