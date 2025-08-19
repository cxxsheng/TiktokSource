package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SearchSuggestWordExtra {

    @SerializedName("load_frequency_according_to_loadmore")
    public final String loadMore;

    @SerializedName("load_frequency_according_to_refresh")
    public final String refresh;

    public final SearchSuggestWordExtra copy(String str, String str2) {
        return new SearchSuggestWordExtra(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchSuggestWordExtra)) {
            return false;
        }
        SearchSuggestWordExtra searchSuggestWordExtra = (SearchSuggestWordExtra) obj;
        return Intrinsics.areEqual(this.loadMore, searchSuggestWordExtra.loadMore) && Intrinsics.areEqual(this.refresh, searchSuggestWordExtra.refresh);
    }

    public int hashCode() {
        String str = this.loadMore;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.refresh;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSuggestWordExtra(loadMore=");
        sb.append(this.loadMore);
        sb.append(", refresh=");
        sb.append(this.refresh);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLoadMore() {
        return this.loadMore;
    }

    public final String getRefresh() {
        return this.refresh;
    }

    public SearchSuggestWordExtra() {
        this(null, null);
    }

    public SearchSuggestWordExtra(String str, String str2) {
        this.loadMore = str;
        this.refresh = str2;
    }
}
