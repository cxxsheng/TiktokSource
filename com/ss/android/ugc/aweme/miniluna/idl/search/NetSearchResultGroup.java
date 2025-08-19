package com.ss.android.ugc.aweme.miniluna.idl.search;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes36.dex */
public final class NetSearchResultGroup {

    @SerializedName("data")
    public List<NetSearchResultItem> data;

    @SerializedName("display_title")
    public String displayTitle;

    @SerializedName("display_view_all")
    public Boolean displayViewAll;

    @SerializedName("has_more")
    public Boolean hasMore;

    @SerializedName("id")
    public String id;

    @SerializedName("next_cursor")
    public String nextCursor;

    public final List<NetSearchResultItem> getData() {
        return this.data;
    }

    public final String getDisplayTitle() {
        return this.displayTitle;
    }

    public final Boolean getDisplayViewAll() {
        return this.displayViewAll;
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final String getId() {
        return this.id;
    }

    public final String getNextCursor() {
        return this.nextCursor;
    }

    public NetSearchResultGroup() {
        this(null, null, null, null, null, null);
    }

    public final void setData(List<NetSearchResultItem> list) {
        this.data = list;
    }

    public final void setDisplayTitle(String str) {
        this.displayTitle = str;
    }

    public final void setDisplayViewAll(Boolean bool) {
        this.displayViewAll = bool;
    }

    public final void setHasMore(Boolean bool) {
        this.hasMore = bool;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setNextCursor(String str) {
        this.nextCursor = str;
    }

    public NetSearchResultGroup(String str, String str2, Boolean bool, List<NetSearchResultItem> list, Boolean bool2, String str3) {
        this.id = str;
        this.nextCursor = str2;
        this.hasMore = bool;
        this.data = list;
        this.displayViewAll = bool2;
        this.displayTitle = str3;
    }
}
