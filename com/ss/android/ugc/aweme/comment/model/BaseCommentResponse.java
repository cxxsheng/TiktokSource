package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;

/* loaded from: classes18.dex */
public class BaseCommentResponse extends BaseResponse {

    @SerializedName("log_pb")
    public LogPbBean logPd;

    public final LogPbBean LJJLIIIJLJLI() {
        return this.logPd;
    }
}
