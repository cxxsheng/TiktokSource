package com.ss.android.ugc.aweme.playlet.cinema.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.playlet.model.PlayletCinemaCardFeedStruct;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes42.dex */
public final class PlayletCinemaResponse extends BaseResponse {

    @SerializedName("card_list")
    public List<? extends PlayletCinemaCardFeedStruct> a = new ArrayList();

    @SerializedName("offset")
    public int b;

    @SerializedName("has_more")
    public boolean c;

    @SerializedName("log_pb")
    public LogPbBean d;

    public final List<PlayletCinemaCardFeedStruct> getCardList() {
        return this.a;
    }

    public final boolean getHasMore() {
        return this.c;
    }

    public final LogPbBean getLogPb() {
        return this.d;
    }

    public final int getOffset() {
        return this.b;
    }

    public final void setCardList(List<? extends PlayletCinemaCardFeedStruct> list) {
        this.a = list;
    }
}
