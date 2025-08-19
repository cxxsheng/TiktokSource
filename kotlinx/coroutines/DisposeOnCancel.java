package kotlinx.coroutines;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes6.dex */
public final class DisposeOnCancel implements CancelHandler {
    public final DisposableHandle handle;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DisposeOnCancel[");
        sb.append(this.handle);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public DisposeOnCancel(DisposableHandle disposableHandle) {
        this.handle = disposableHandle;
    }

    @Override // kotlinx.coroutines.CancelHandler
    public void invoke(Throwable th) {
        this.handle.dispose();
    }
}
