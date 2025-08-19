package com.ss.android.ugc.aweme.filter.repository.internal.main;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FilterCategoryExtra {

    @SerializedName("ab_group")
    public final String abGroup;

    public final FilterCategoryExtra copy(String str) {
        return new FilterCategoryExtra(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FilterCategoryExtra) && Intrinsics.areEqual(this.abGroup, ((FilterCategoryExtra) obj).abGroup);
    }

    public int hashCode() {
        String str = this.abGroup;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterCategoryExtra(abGroup=");
        sb.append(this.abGroup);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAbGroup() {
        return this.abGroup;
    }

    public FilterCategoryExtra() {
        this(null);
    }

    public FilterCategoryExtra(String str) {
        this.abGroup = str;
    }
}
