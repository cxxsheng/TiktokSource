package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes23.dex */
public final class CommentControlInfo implements Serializable {

    @SerializedName("icon_url_dark")
    public String controlIconDark;

    @SerializedName("icon_url_light")
    public String controlIconLight;

    @SerializedName("link")
    public String controlLink;

    @SerializedName("option_content")
    public CommentControlOptionContent controlOptionContent;

    @SerializedName("text")
    public String controlText;

    @SerializedName("type")
    public Integer controlType;

    @SerializedName("msg_type")
    public Integer msgType;

    public final String getControlIconDark() {
        return this.controlIconDark;
    }

    public final String getControlIconLight() {
        return this.controlIconLight;
    }

    public final String getControlLink() {
        return this.controlLink;
    }

    public final CommentControlOptionContent getControlOptionContent() {
        return this.controlOptionContent;
    }

    public final String getControlText() {
        return this.controlText;
    }

    public final Integer getControlType() {
        return this.controlType;
    }

    public final Integer getMsgType() {
        return this.msgType;
    }

    public final void setControlIconDark(String str) {
        this.controlIconDark = str;
    }

    public final void setControlIconLight(String str) {
        this.controlIconLight = str;
    }

    public final void setControlLink(String str) {
        this.controlLink = str;
    }

    public final void setControlOptionContent(CommentControlOptionContent commentControlOptionContent) {
        this.controlOptionContent = commentControlOptionContent;
    }

    public final void setControlText(String str) {
        this.controlText = str;
    }

    public final void setControlType(Integer num) {
        this.controlType = num;
    }

    public final void setMsgType(Integer num) {
        this.msgType = num;
    }
}
