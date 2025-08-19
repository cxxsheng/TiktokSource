package com.ss.android.ugc.aweme.emoji.serialrecommend;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public final class SerialRecommendEmojiResponse implements Serializable {

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("next_cursor")
    public long nextCursor;

    @SerializedName("recommend_resources")
    public List<Object> serialRecommendResources;

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final long getNextCursor() {
        return this.nextCursor;
    }

    public final List<Object> getSerialRecommendResources() {
        return this.serialRecommendResources;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setNextCursor(long j) {
        this.nextCursor = j;
    }

    public final void setSerialRecommendResources(List<Object> list) {
        this.serialRecommendResources = list;
    }
}
