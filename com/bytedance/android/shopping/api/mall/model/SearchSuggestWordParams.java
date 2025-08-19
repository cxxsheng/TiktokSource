package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SearchSuggestWordParams {

    @SerializedName("extra_info")
    public final SearchSuggestWordExtra extra;

    public final SearchSuggestWordParams copy(SearchSuggestWordExtra searchSuggestWordExtra) {
        return new SearchSuggestWordParams(searchSuggestWordExtra);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SearchSuggestWordParams) && Intrinsics.areEqual(this.extra, ((SearchSuggestWordParams) obj).extra);
    }

    public int hashCode() {
        SearchSuggestWordExtra searchSuggestWordExtra = this.extra;
        if (searchSuggestWordExtra == null) {
            return 0;
        }
        return searchSuggestWordExtra.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSuggestWordParams(extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SearchSuggestWordExtra getExtra() {
        return this.extra;
    }

    public SearchSuggestWordParams() {
        this(null);
    }

    public SearchSuggestWordParams(SearchSuggestWordExtra searchSuggestWordExtra) {
        this.extra = searchSuggestWordExtra;
    }
}
