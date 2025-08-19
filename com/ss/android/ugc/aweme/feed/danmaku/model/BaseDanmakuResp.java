package com.ss.android.ugc.aweme.feed.danmaku.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;

/* loaded from: classes54.dex */
public class BaseDanmakuResp extends BaseResponse {

    @SerializedName("log_pb")
    public final LogPbBean logPb;

    public final LogPbBean getLogPb() {
        return this.logPb;
    }
}
