package com.ss.android.ugc.aweme.tools.infini.filter.feature.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FilterConfigExtra {

    @SerializedName("filterconfig")
    public String filterconfig;

    public final FilterConfigExtra copy(String str) {
        return new FilterConfigExtra(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FilterConfigExtra) && Intrinsics.areEqual(this.filterconfig, ((FilterConfigExtra) obj).filterconfig);
    }

    public int hashCode() {
        String str = this.filterconfig;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterConfigExtra(filterconfig=");
        sb.append(this.filterconfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFilterconfig() {
        return this.filterconfig;
    }

    public FilterConfigExtra() {
        this(null);
    }

    public final void setFilterconfig(String str) {
        this.filterconfig = str;
    }

    public FilterConfigExtra(String str) {
        this.filterconfig = str;
    }
}
