package com.ss.android.ugc.aweme.feedliveshare.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes2.dex */
public final class FeedShareAwemeDetailsResp extends BaseResponse {

    @SerializedName("aweme_detail")
    public List<? extends Aweme> a;

    @SerializedName("filtered_aweme_ids")
    public List<String> b;

    @SerializedName("log_pb")
    public LogPbBean c;

    public final List<String> LJJLIIIJLJLI() {
        return this.b;
    }

    public final List<Aweme> getItems() {
        return this.a;
    }

    public final LogPbBean getLogPb() {
        return this.c;
    }

    public final void setItems(List<? extends Aweme> list) {
        this.a = list;
    }
}
