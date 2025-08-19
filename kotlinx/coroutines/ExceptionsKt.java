package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* loaded from: classes54.dex */
public final class ExceptionsKt {
    public static final CancellationException CancellationException(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }
}
