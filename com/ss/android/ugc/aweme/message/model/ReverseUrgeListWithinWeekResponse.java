package com.ss.android.ugc.aweme.message.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.Required;

/* loaded from: classes22.dex */
public final class ReverseUrgeListWithinWeekResponse extends ReverseUrgeListResponse {

    @SerializedName("cursor")
    @Required
    public long cursor;

    @SerializedName("has_more")
    @Required
    public int hasMore;

    @SerializedName("send_gift_cnt")
    public int sendGiftCount;

    @SerializedName("send_gift_statistics")
    public GiftStatisticsStruct sendGiftStatistics;

    @SerializedName("top_title")
    public String topTitle;

    @SerializedName("urge_live_cnt")
    public int urgeLiveCount;

    public final int LJJLIIIJLLLLLLLZ() {
        return this.sendGiftCount;
    }

    public final GiftStatisticsStruct LJJLIIJ() {
        return this.sendGiftStatistics;
    }

    public final String LJJLJ() {
        return this.topTitle;
    }

    public final int LJJLJLI() {
        return this.urgeLiveCount;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final int getHasMore() {
        return this.hasMore;
    }
}
