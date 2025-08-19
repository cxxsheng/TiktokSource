package kotlinx.coroutines;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.Future;

/* loaded from: classes54.dex */
public final class DisposableFutureHandle implements DisposableHandle {
    public final Future<?> future;

    @Override // kotlinx.coroutines.DisposableHandle
    public void dispose() {
        this.future.cancel(false);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DisposableFutureHandle[");
        sb.append(this.future);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public DisposableFutureHandle(Future<?> future) {
        this.future = future;
    }
}
