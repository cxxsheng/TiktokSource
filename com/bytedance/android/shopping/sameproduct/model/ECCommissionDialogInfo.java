package com.bytedance.android.shopping.sameproduct.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class ECCommissionDialogInfo implements Serializable {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content = "";

    @SerializedName("button_text")
    public String buttonText = "";

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
