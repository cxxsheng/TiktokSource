package com.ss.android.ugc.aweme.search.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes22.dex */
public final class HotSearchDataSource implements Serializable {

    @SerializedName("has_more")
    public final boolean hasMore = true;
    public final String key;
    public final Map<String, String> params;
    public final String path;

    @SerializedName("total_count")
    public final int totalCount;

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getKey() {
        return this.key;
    }

    public final Map<String, String> getParams() {
        return this.params;
    }

    public final String getPath() {
        return this.path;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }
}
