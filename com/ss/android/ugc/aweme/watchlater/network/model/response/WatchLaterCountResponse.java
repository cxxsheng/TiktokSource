package com.ss.android.ugc.aweme.watchlater.network.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class WatchLaterCountResponse implements Serializable {

    @SerializedName("user_watchlater_count")
    public int count;

    @SerializedName("status_code")
    public int statusCode = -1;

    @SerializedName("status_msg")
    public String statusMsg = "";

    public final int getCount() {
        return this.count;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }
}
