package com.ss.android.ugc.aweme.feed.detail_page_panel.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.playlet.model.PlayletCinemaCardFeedStruct;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class DPPPlayletResponse extends BaseResponse {

    @SerializedName("card_list")
    public List<? extends PlayletCinemaCardFeedStruct> cardList = new ArrayList();

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("offset")
    public int offset;

    public final List<PlayletCinemaCardFeedStruct> getCardList() {
        return this.cardList;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final int getOffset() {
        return this.offset;
    }

    public final void setCardList(List<? extends PlayletCinemaCardFeedStruct> list) {
        this.cardList = list;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setOffset(int i) {
        this.offset = i;
    }
}
