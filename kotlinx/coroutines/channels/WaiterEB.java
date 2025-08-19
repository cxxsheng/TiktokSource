package kotlinx.coroutines.channels;

import com.bytedance.memoryx.StringBuilderCache;
import kotlinx.coroutines.Waiter;

/* loaded from: classes6.dex */
public final class WaiterEB {
    public final Waiter waiter;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WaiterEB(");
        sb.append(this.waiter);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public WaiterEB(Waiter waiter) {
        this.waiter = waiter;
    }
}
