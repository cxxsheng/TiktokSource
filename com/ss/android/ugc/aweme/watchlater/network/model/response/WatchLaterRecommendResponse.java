package com.ss.android.ugc.aweme.watchlater.network.model.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public final class WatchLaterRecommendResponse implements Serializable {

    @SerializedName("items")
    public List<? extends Aweme> items;

    @SerializedName("log_pb")
    public LogPbBean logPB;

    @SerializedName("status_code")
    public int statusCode = -1;

    @SerializedName("status_msg")
    public String statusMsg = "";

    public final List<Aweme> getItems() {
        return this.items;
    }

    public final LogPbBean getLogPB() {
        return this.logPB;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final void setItems(List<? extends Aweme> list) {
        this.items = list;
    }

    public final void setLogPB(LogPbBean logPbBean) {
        this.logPB = logPbBean;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }
}
