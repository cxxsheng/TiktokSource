package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.detail;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;

/* loaded from: classes20.dex */
public class RNAweme extends Aweme {

    @SerializedName("log_pb")
    public LogPbBean logPbBean;

    @SerializedName("request_id")
    public String requestIdFromRN;

    public LogPbBean getLogPbBean() {
        return this.logPbBean;
    }

    public String getRequestIdFromRN() {
        return this.requestIdFromRN;
    }

    public void setLogPbBean(LogPbBean logPbBean) {
        this.logPbBean = logPbBean;
    }

    public void setRequestIdFromRN(String str) {
        this.requestIdFromRN = str;
    }
}
