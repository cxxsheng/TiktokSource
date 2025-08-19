package com.ss.android.ugc.aweme.ad.feed.detail;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model.DrawAdBaseResponse;

/* loaded from: classes28.dex */
public final class PlayletResponse extends DrawAdBaseResponse {

    @SerializedName("has_more")
    public boolean hasMore;

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }
}
