package com.larus.business.markdown.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ListConfig {
    public final Integer LIZ;
    public final Integer LIZIZ;

    public ListConfig() {
        this(null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ListConfig)) {
            return false;
        }
        ListConfig listConfig = (ListConfig) obj;
        return Intrinsics.areEqual(this.LIZ, listConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, listConfig.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ListConfig(orderedListItemColor=");
        sb.append(this.LIZ);
        sb.append(", bulletListItemColor=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ListConfig(Integer num, int i) {
        num = (i & 2) != 0 ? null : num;
        this.LIZ = null;
        this.LIZIZ = num;
    }
}
