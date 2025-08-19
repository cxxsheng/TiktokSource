package com.ss.android.ugc.aweme.familiar.sticker.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;

/* loaded from: classes.dex */
public final class PostPromoteReportResponse extends BaseResponse {

    @SerializedName("status_code")
    public Integer a;

    @SerializedName("status_msg")
    public String b;

    @SerializedName("log_pb")
    public LogPbBean c;
}
