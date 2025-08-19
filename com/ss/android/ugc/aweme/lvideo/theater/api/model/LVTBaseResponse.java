package com.ss.android.ugc.aweme.lvideo.theater.api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;

/* loaded from: classes45.dex */
public class LVTBaseResponse extends BaseResponse {

    @SerializedName("log_pb")
    public final LogPbBean logPB;

    public int getDataCount() {
        return 0;
    }

    public LogPbBean getLogPB() {
        return this.logPB;
    }
}
