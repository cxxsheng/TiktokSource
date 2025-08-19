package rx.exceptions;

/* loaded from: classes48.dex */
public class OnErrorNotImplementedException extends RuntimeException {
    public static final long serialVersionUID = -6298857009889503852L;

    /* JADX WARN: Illegal instructions before constructor call */
    public OnErrorNotImplementedException(Throwable th) {
        String message;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
            th = new NullPointerException();
        }
        super(message, th);
    }

    public OnErrorNotImplementedException(String str, Throwable th) {
        super(str, th == null ? new NullPointerException() : th);
    }
}
