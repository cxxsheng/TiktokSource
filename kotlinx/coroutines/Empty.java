package kotlinx.coroutines;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes6.dex */
public final class Empty implements Incomplete {
    public final boolean isActive;

    @Override // kotlinx.coroutines.Incomplete
    public NodeList getList() {
        return null;
    }

    @Override // kotlinx.coroutines.Incomplete
    public boolean isActive() {
        return this.isActive;
    }

    public String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Empty{");
        if (isActive()) {
            str = "Active";
        } else {
            str = "New";
        }
        sb.append(str);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public Empty(boolean z) {
        this.isActive = z;
    }
}
