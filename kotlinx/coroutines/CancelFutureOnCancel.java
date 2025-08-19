package kotlinx.coroutines;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.Future;

/* loaded from: classes6.dex */
public final class CancelFutureOnCancel implements CancelHandler {
    public final Future<?> future;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CancelFutureOnCancel[");
        sb.append(this.future);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public CancelFutureOnCancel(Future<?> future) {
        this.future = future;
    }

    @Override // kotlinx.coroutines.CancelHandler
    public void invoke(Throwable th) {
        if (th != null) {
            this.future.cancel(false);
        }
    }
}
