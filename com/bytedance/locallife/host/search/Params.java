package com.bytedance.locallife.host.search;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class Params implements Serializable {

    @SerializedName("extra_info")
    public final CommentExtraInfo extraInfo;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public final String recallSource;

    @SerializedName("image_url")
    public String wordImg;

    public final CommentExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public final String getRecallSource() {
        return this.recallSource;
    }

    public final String getWordImg() {
        return this.wordImg;
    }

    public final void setWordImg(String str) {
        this.wordImg = str;
    }
}
