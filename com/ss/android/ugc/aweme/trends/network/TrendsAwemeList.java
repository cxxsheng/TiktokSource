package com.ss.android.ugc.aweme.trends.network;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobItem;
import java.util.List;

/* loaded from: classes22.dex */
public final class TrendsAwemeList extends BaseResponse {

    @SerializedName("trends_aweme_list")
    public List<FlashMobItem> a;

    @SerializedName("cursor")
    public long b;

    @SerializedName("has_more")
    public int c;

    @SerializedName("log_pb")
    public LogPbBean d;

    public final long getCursor() {
        return this.b;
    }

    public final int getHasMore() {
        return this.c;
    }

    public final List<FlashMobItem> getItems() {
        return this.a;
    }

    public final LogPbBean getLogPb() {
        return this.d;
    }

    public final boolean isHasMore() {
        if (this.c == 1) {
            return true;
        }
        return false;
    }

    public final void setCursor(long j) {
        this.b = j;
    }

    public final void setHasMore(int i) {
        this.c = i;
    }

    public final void setItems(List<FlashMobItem> list) {
        this.a = list;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.d = logPbBean;
    }
}
