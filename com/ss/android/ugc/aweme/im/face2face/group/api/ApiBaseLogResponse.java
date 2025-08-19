package com.ss.android.ugc.aweme.im.face2face.group.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;

/* loaded from: classes2.dex */
public class ApiBaseLogResponse extends BaseResponse {

    @SerializedName("log_pb")
    public LogPbBean a;

    public final String LJJLIIIJLJLI() {
        BaseResponse.ServerTimeExtra serverTimeExtra;
        String imprId;
        LogPbBean logPbBean = this.a;
        if ((logPbBean != null && (imprId = logPbBean.getImprId()) != null && imprId.length() > 0) || ((serverTimeExtra = this.extra) != null && (imprId = serverTimeExtra.logid) != null)) {
            return imprId;
        }
        return "";
    }
}
