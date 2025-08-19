package kotlinx.coroutines;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class CancelledContinuation extends CompletedExceptionally {
    public static final /* synthetic */ AtomicIntegerFieldUpdater _resumed$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(CancelledContinuation.class, "_resumed$volatile");
    public volatile /* synthetic */ int _resumed$volatile;

    public final boolean makeResumed() {
        return _resumed$volatile$FU.compareAndSet(this, 0, 1);
    }

    public CancelledContinuation(Continuation<?> continuation, Throwable th, boolean z) {
        if (th == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Continuation ");
            sb.append(continuation);
            sb.append(" was cancelled normally");
            th = new CancellationException(StringBuilderCache.release(sb));
        }
        super(th, z);
        this._resumed$volatile = 0;
    }
}
