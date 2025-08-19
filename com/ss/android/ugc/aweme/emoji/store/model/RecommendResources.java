package com.ss.android.ugc.aweme.emoji.store.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes29.dex */
public final class RecommendResources implements Serializable {

    @SerializedName("has_more")
    public Boolean hasMore;

    @SerializedName("next_cursor")
    public int nextCursor;

    @SerializedName("recommend_resources")
    public List<? extends Resources> recommendList;

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final int getNextCursor() {
        return this.nextCursor;
    }

    public final List<Resources> getRecommendList() {
        return this.recommendList;
    }

    public final void setHasMore(Boolean bool) {
        this.hasMore = bool;
    }

    public final void setNextCursor(int i) {
        this.nextCursor = i;
    }

    public final void setRecommendList(List<? extends Resources> list) {
        this.recommendList = list;
    }
}
