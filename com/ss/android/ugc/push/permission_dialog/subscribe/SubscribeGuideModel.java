package com.ss.android.ugc.push.permission_dialog.subscribe;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.push.permission_dialog.modelview.PushNoticeAction;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class SubscribeGuideModel implements Serializable {

    @SerializedName("push_action")
    public PushNoticeAction pushAction;

    @SerializedName("toast_text")
    public String toastText;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("text")
    public String text = "";

    @SerializedName("negative_btn_text")
    public String leftBtnText = "";

    @SerializedName("positive_btn_text")
    public String rightBtnText = "";

    public final String getLeftBtnText() {
        return this.leftBtnText;
    }

    public final PushNoticeAction getPushAction() {
        return this.pushAction;
    }

    public final String getRightBtnText() {
        return this.rightBtnText;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getToastText() {
        return this.toastText;
    }

    public final void setLeftBtnText(String str) {
        this.leftBtnText = str;
    }

    public final void setPushAction(PushNoticeAction pushNoticeAction) {
        this.pushAction = pushNoticeAction;
    }

    public final void setRightBtnText(String str) {
        this.rightBtnText = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setToastText(String str) {
        this.toastText = str;
    }
}
