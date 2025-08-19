package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.ExceptionsKt;

/* loaded from: classes6.dex */
public final /* synthetic */ class ChannelsKt__Channels_commonKt {
    public static final void cancelConsumed(ReceiveChannel<?> receiveChannel, Throwable th) {
        CancellationException CancellationException = null;
        if (th != null && (!(th instanceof CancellationException) || (CancellationException = (CancellationException) th) == null)) {
            CancellationException = ExceptionsKt.CancellationException("Channel was consumed, consumer had failed", th);
        }
        receiveChannel.cancel(CancellationException);
    }
}
