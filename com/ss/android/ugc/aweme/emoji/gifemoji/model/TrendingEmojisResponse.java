package com.ss.android.ugc.aweme.emoji.gifemoji.model;

import X.C1741380vJ7;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;

/* loaded from: classes29.dex */
public final class TrendingEmojisResponse extends BaseResponse {

    @SerializedName("emoticon_data")
    public C1741380vJ7 a;

    @SerializedName("log_pb")
    public LogPbBean b;

    public final C1741380vJ7 LJJLIIIJLJLI() {
        return this.a;
    }

    public final LogPbBean getLogPb() {
        return this.b;
    }
}
