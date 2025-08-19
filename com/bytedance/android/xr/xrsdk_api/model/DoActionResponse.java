package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes31.dex */
public final class DoActionResponse {

    @SerializedName("status_code")
    public final Integer statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public DoActionResponse() {
        this(null, null);
    }

    public DoActionResponse(Integer num, String str) {
        this.statusCode = num;
        this.statusMsg = str;
    }
}
