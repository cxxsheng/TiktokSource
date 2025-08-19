package kotlin.coroutines.cancellation;

import java.util.concurrent.CancellationException;

/* loaded from: classes54.dex */
public final class CancellationExceptionKt {
    public static /* synthetic */ void CancellationException$annotations() {
    }

    public static final CancellationException CancellationException(Throwable th) {
        String string;
        if (th != null) {
            string = th.toString();
        } else {
            string = null;
        }
        CancellationException cancellationException = new CancellationException(string);
        cancellationException.initCause(th);
        return cancellationException;
    }

    public static final CancellationException CancellationException(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }
}
