package com.bytedance.android.shopping.anchorv4.dto.meta;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SearchItemTrackParams implements Serializable {

    @SerializedName("click_search_bar")
    public final Map<String, Object> clickSearchBar;

    @SerializedName("show_search")
    public final Map<String, Object> showSearch;

    public final SearchItemTrackParams copy(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        return new SearchItemTrackParams(map, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchItemTrackParams)) {
            return false;
        }
        SearchItemTrackParams searchItemTrackParams = (SearchItemTrackParams) obj;
        return Intrinsics.areEqual(this.clickSearchBar, searchItemTrackParams.clickSearchBar) && Intrinsics.areEqual(this.showSearch, searchItemTrackParams.showSearch);
    }

    public int hashCode() {
        Map<String, Object> map = this.clickSearchBar;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, Object> map2 = this.showSearch;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchItemTrackParams(clickSearchBar=");
        sb.append(this.clickSearchBar);
        sb.append(", showSearch=");
        sb.append(this.showSearch);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getClickSearchBar() {
        return this.clickSearchBar;
    }

    public final Map<String, Object> getShowSearch() {
        return this.showSearch;
    }

    public SearchItemTrackParams() {
        this(null, null);
    }

    public SearchItemTrackParams(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        this.clickSearchBar = map;
        this.showSearch = map2;
    }
}
