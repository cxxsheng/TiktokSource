package kotlinx.coroutines.channels;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public class ActorCoroutine<E> extends ChannelCoroutine<E> implements ActorScope<E> {
    @Override // kotlinx.coroutines.JobSupport
    public boolean handleJobException(Throwable th) {
        CoroutineExceptionHandlerKt.handleCoroutineException(getContext(), th);
        return true;
    }

    @Override // kotlinx.coroutines.JobSupport
    public void onCancelling(Throwable th) {
        Channel<E> channel = get_channel();
        CancellationException CancellationException = null;
        if (th != null && (!(th instanceof CancellationException) || (CancellationException = (CancellationException) th) == null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(DebugStringsKt.getClassSimpleName(this));
            sb.append(" was cancelled");
            CancellationException = ExceptionsKt.CancellationException(StringBuilderCache.release(sb), th);
        }
        channel.cancel(CancellationException);
    }

    public ActorCoroutine(CoroutineContext coroutineContext, Channel<E> channel, boolean z) {
        super(coroutineContext, channel, false, z);
        initParentJob((Job) coroutineContext.get(Job.Key));
    }
}
