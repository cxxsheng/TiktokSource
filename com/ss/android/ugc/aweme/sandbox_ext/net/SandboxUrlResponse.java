package com.ss.android.ugc.aweme.sandbox_ext.net;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.sandbox_ext.net.data.SandboxUrlData;

/* loaded from: classes3.dex */
public class SandboxUrlResponse extends BaseResponse {

    @SerializedName("data")
    public SandboxUrlData data;

    @SerializedName("err_msg")
    public String errMsg;

    @SerializedName("err_no")
    public int errNo;

    @SerializedName("log_id")
    public String logId;

    public SandboxUrlData getData() {
        return this.data;
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    public int getErrNo() {
        return this.errNo;
    }

    public String getLogId() {
        return this.logId;
    }

    public void setData(SandboxUrlData sandboxUrlData) {
        this.data = sandboxUrlData;
    }

    public void setErrMsg(String str) {
        this.errMsg = str;
    }

    public void setErrNo(int i) {
        this.errNo = i;
    }

    public void setLogId(String str) {
        this.logId = str;
    }
}
