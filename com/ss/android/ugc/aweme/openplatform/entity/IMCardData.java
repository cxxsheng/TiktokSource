package com.ss.android.ugc.aweme.openplatform.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public final class IMCardData {

    @SerializedName("msg_content")
    public String msgContent;

    @SerializedName("msg_type")
    public Integer msgType;

    public final String getMsgContent() {
        return this.msgContent;
    }

    public final Integer getMsgType() {
        return this.msgType;
    }

    public final void setMsgContent(String str) {
        this.msgContent = str;
    }

    public final void setMsgType(Integer num) {
        this.msgType = num;
    }
}
