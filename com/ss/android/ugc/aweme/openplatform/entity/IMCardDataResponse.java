package com.ss.android.ugc.aweme.openplatform.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public final class IMCardDataResponse {

    @SerializedName("data")
    public IMCardData data;

    @SerializedName("err_msg")
    public String errMsg;

    @SerializedName("err_no")
    public Integer errNo;

    public final IMCardData getData() {
        return this.data;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final Integer getErrNo() {
        return this.errNo;
    }

    public final void setData(IMCardData iMCardData) {
        this.data = iMCardData;
    }

    public final void setErrMsg(String str) {
        this.errMsg = str;
    }

    public final void setErrNo(Integer num) {
        this.errNo = num;
    }
}
