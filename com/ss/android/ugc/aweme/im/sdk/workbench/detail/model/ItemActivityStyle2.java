package com.ss.android.ugc.aweme.im.sdk.workbench.detail.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class ItemActivityStyle2 implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("pre_text")
    public String iconText;

    public final String getContent() {
        return this.content;
    }

    public final String getIconText() {
        return this.iconText;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setIconText(String str) {
        this.iconText = str;
    }
}
