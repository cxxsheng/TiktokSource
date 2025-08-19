package com.ss.android.ugc.aweme.longvideoplus.ad.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.io.Serializable;

/* loaded from: classes36.dex */
public final class MLVideoMidAdsResponse extends BaseResponse implements Serializable {

    @SerializedName("log_pb")
    public LogPbBean logPbBean;

    @SerializedName("raw_data")
    public String rawData;

    public final LogPbBean getLogPbBean() {
        return this.logPbBean;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final void setLogPbBean(LogPbBean logPbBean) {
        this.logPbBean = logPbBean;
    }

    public final void setRawData(String str) {
        this.rawData = str;
    }
}
