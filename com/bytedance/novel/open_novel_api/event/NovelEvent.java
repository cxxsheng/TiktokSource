package com.bytedance.novel.open_novel_api.event;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NovelEvent<T> {
    public final String LIZ;
    public final T LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NovelEvent)) {
            return false;
        }
        NovelEvent novelEvent = (NovelEvent) obj;
        return Intrinsics.areEqual(this.LIZ, novelEvent.LIZ) && Intrinsics.areEqual(this.LIZIZ, novelEvent.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        T t2 = this.LIZIZ;
        return iHashCode + (t2 == null ? 0 : t2.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NovelEvent(name=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public NovelEvent(String name, T t2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = t2;
    }
}
