package kotlinx.coroutines.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlinx.coroutines.DebugStringsKt;

/* loaded from: classes6.dex */
public abstract class OpDescriptor {
    public abstract Object perform(Object obj);

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DebugStringsKt.getClassSimpleName(this));
        sb.append('@');
        sb.append(DebugStringsKt.getHexAddress(this));
        return StringBuilderCache.release(sb);
    }
}
