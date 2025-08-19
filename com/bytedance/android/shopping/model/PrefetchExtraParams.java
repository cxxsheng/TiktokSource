package com.bytedance.android.shopping.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PrefetchExtraParams {
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PrefetchExtraParams) && Intrinsics.areEqual(this.LIZ, ((PrefetchExtraParams) obj).LIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrefetchExtraParams(defaultSpecIds=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getDefaultSpecIds() {
        return this.LIZ;
    }

    public PrefetchExtraParams() {
        this(null);
    }

    public PrefetchExtraParams(List<String> list) {
        this.LIZ = list;
    }
}
