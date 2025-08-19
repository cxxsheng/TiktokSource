package rx.exceptions;

/* loaded from: classes48.dex */
public class OnErrorFailedException extends RuntimeException {
    public static final long serialVersionUID = -419289748403337611L;

    /* JADX WARN: Illegal instructions before constructor call */
    public OnErrorFailedException(Throwable th) {
        String message;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
            th = new NullPointerException();
        }
        super(message, th);
    }

    public OnErrorFailedException(String str, Throwable th) {
        super(str, th == null ? new NullPointerException() : th);
    }
}
