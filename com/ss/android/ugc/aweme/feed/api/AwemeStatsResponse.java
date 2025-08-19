package com.ss.android.ugc.aweme.feed.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;

/* loaded from: classes19.dex */
public class AwemeStatsResponse extends BaseResponse {

    @SerializedName("log_pb")
    public LogPbBean logPb;

    public LogPbBean getLogPb() {
        return this.logPb;
    }
}
