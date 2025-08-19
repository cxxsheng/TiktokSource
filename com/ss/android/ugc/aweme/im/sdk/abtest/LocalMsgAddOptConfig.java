package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes29.dex */
public final class LocalMsgAddOptConfig {

    @SerializedName("enable")
    public boolean enable = true;

    @SerializedName("msg_type")
    public Integer[] optMsgType = {74};

    public final boolean getEnable() {
        return this.enable;
    }

    public final Integer[] getOptMsgType() {
        return this.optMsgType;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setOptMsgType(Integer[] numArr) {
        this.optMsgType = numArr;
    }
}
