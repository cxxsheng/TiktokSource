package com.ss.android.ugc.aweme.teen.search.api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;

/* loaded from: classes22.dex */
public class TeenSearchApiResult extends BaseResponse {

    @SerializedName("log_pb")
    public final LogPbBean logPb;

    public final LogPbBean getLogPb() {
        return this.logPb;
    }
}
