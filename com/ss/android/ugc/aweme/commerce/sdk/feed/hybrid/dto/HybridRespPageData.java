package com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class HybridRespPageData implements Serializable {

    @SerializedName("cursor")
    public int cursor;

    @SerializedName("more")
    public boolean hasMore;

    public final int getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final void setCursor(int i) {
        this.cursor = i;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }
}
