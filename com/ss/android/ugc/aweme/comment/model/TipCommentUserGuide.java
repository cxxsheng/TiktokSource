package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class TipCommentUserGuide implements Serializable {

    @SerializedName("dark_icon_url")
    public String btnDarkIcon;

    @SerializedName("light_icon_url")
    public String btnLightIcon;

    @SerializedName("btn_text")
    public String btnText;

    @SerializedName("btn_url")
    public String btnUrl;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("has_icon")
    public Boolean hasIcon;

    @SerializedName("position")
    public Integer position;

    @SerializedName("window_guide")
    public WindowCommentUserGuide windowGuide;

    public final String getBtnDarkIcon() {
        return this.btnDarkIcon;
    }

    public final String getBtnLightIcon() {
        return this.btnLightIcon;
    }

    public final String getBtnText() {
        return this.btnText;
    }

    public final String getBtnUrl() {
        return this.btnUrl;
    }

    public final String getContent() {
        return this.content;
    }

    public final Boolean getHasIcon() {
        return this.hasIcon;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final WindowCommentUserGuide getWindowGuide() {
        return this.windowGuide;
    }

    public final void setBtnDarkIcon(String str) {
        this.btnDarkIcon = str;
    }

    public final void setBtnLightIcon(String str) {
        this.btnLightIcon = str;
    }

    public final void setBtnText(String str) {
        this.btnText = str;
    }

    public final void setBtnUrl(String str) {
        this.btnUrl = str;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setHasIcon(Boolean bool) {
        this.hasIcon = bool;
    }

    public final void setPosition(Integer num) {
        this.position = num;
    }

    public final void setWindowGuide(WindowCommentUserGuide windowCommentUserGuide) {
        this.windowGuide = windowCommentUserGuide;
    }
}
