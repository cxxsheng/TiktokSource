package com.ss.android.ugc.aweme.commercialize.utils;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes35.dex */
public final class OrderResponse implements Serializable {

    @SerializedName("pay_info")
    public String payInfo;

    @SerializedName("status_code")
    public Integer statusCode = 0;

    @SerializedName("status_msg")
    public String statusMsg;

    public final String getPayInfo() {
        return this.payInfo;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final void setPayInfo(String str) {
        this.payInfo = str;
    }

    public final void setStatusCode(Integer num) {
        this.statusCode = num;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }
}
