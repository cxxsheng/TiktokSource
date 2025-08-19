package com.ss.android.ugc.aweme.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;

/* loaded from: classes2.dex */
public final class AwemeDetail extends BaseResponse {

    @SerializedName("aweme_detail")
    public Aweme a;

    @SerializedName("log_pb")
    public LogPbBean b;

    public final Aweme LJJLIIIJLJLI() {
        return this.a;
    }

    public final LogPbBean getLogPb() {
        return this.b;
    }
}
