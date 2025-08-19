package com.ss.android.ugc.aweme.openplatform.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public final class DYContactOpenRoomResponse {

    @SerializedName("data")
    public DYContactOpenRoomUserId data;

    @SerializedName("err_no")
    public Integer errNo;

    @SerializedName("err_tips")
    public String errTips;

    public final DYContactOpenRoomUserId getData() {
        return this.data;
    }

    public final Integer getErrNo() {
        return this.errNo;
    }

    public final String getErrTips() {
        return this.errTips;
    }

    public final void setData(DYContactOpenRoomUserId dYContactOpenRoomUserId) {
        this.data = dYContactOpenRoomUserId;
    }

    public final void setErrNo(Integer num) {
        this.errNo = num;
    }

    public final void setErrTips(String str) {
        this.errTips = str;
    }
}
