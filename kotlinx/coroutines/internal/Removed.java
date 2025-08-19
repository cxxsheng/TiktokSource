package kotlinx.coroutines.internal;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes6.dex */
public final class Removed {
    public final LockFreeLinkedListNode ref;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Removed[");
        sb.append(this.ref);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public Removed(LockFreeLinkedListNode lockFreeLinkedListNode) {
        this.ref = lockFreeLinkedListNode;
    }
}
