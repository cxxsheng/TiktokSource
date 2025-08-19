package com.bytedance.bdlocation.traceroute.response;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes41.dex */
public class TraceRouterResp {

    @SerializedName("message")
    public String resultMessage;

    @SerializedName("err_msg")
    public String resultMsg;

    @SerializedName("err_tip")
    public String resultTip;

    @SerializedName("status")
    public int resultStatus = -1;

    @SerializedName("err_no")
    public int resultCode = -1;
}
