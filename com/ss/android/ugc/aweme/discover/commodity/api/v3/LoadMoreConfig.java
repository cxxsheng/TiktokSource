package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class LoadMoreConfig implements Serializable {

    @SerializedName("cursor")
    public int cursor;

    @SerializedName("ecom_search_pass_through")
    public String ecomSearchPassThrough;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("loadmore_preload_threshold")
    public int loadMorePreloadThreshold;

    @SerializedName("shown_count")
    public int shownCount;

    public final int getCursor() {
        return this.cursor;
    }

    public final String getEcomSearchPassThrough() {
        return this.ecomSearchPassThrough;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final int getLoadMorePreloadThreshold() {
        return this.loadMorePreloadThreshold;
    }

    public final int getShownCount() {
        return this.shownCount;
    }

    public final void setCursor(int i) {
        this.cursor = i;
    }

    public final void setEcomSearchPassThrough(String str) {
        this.ecomSearchPassThrough = str;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setLoadMorePreloadThreshold(int i) {
        this.loadMorePreloadThreshold = i;
    }

    public final void setShownCount(int i) {
        this.shownCount = i;
    }
}
