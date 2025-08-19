package com.ss.android.ugc.push.permission_dialog.modelview;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes3.dex */
public final class UnSelectGuideModel implements Serializable {

    @SerializedName("festival_reward_info")
    public String festivalInfo;

    @SerializedName("guide_video_unselected")
    public String guideVideo;

    @SerializedName("push_action")
    public PushNoticeAction pushAction;

    @SerializedName("layout_type")
    public int type;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("text")
    public String text = "";

    @SerializedName("negative_btn_text")
    public String leftBtnText = "";

    @SerializedName("positive_btn_text")
    public String rightBtnText = "";

    public final String getFestivalInfo() {
        return this.festivalInfo;
    }

    public final String getGuideVideo() {
        return this.guideVideo;
    }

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

    public final int getType() {
        return this.type;
    }

    public final void setFestivalInfo(String str) {
        this.festivalInfo = str;
    }

    public final void setGuideVideo(String str) {
        this.guideVideo = str;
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

    public final void setType(int i) {
        this.type = i;
    }
}
