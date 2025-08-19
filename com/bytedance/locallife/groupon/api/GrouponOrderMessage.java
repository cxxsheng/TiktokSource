package com.bytedance.locallife.groupon.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class GrouponOrderMessage implements Serializable {

    @SerializedName("msg_type")
    public Integer msgType;

    @SerializedName("status_code")
    public Integer statusCode;

    @SerializedName("toast_content")
    public String toastContent = "";

    @SerializedName("update_time")
    public long updateTime;

    public final Integer getMsgType() {
        return this.msgType;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getToastContent() {
        return this.toastContent;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final void setMsgType(Integer num) {
        this.msgType = num;
    }

    public final void setStatusCode(Integer num) {
        this.statusCode = num;
    }

    public final void setToastContent(String str) {
        this.toastContent = str;
    }

    public final void setUpdateTime(long j) {
        this.updateTime = j;
    }
}
