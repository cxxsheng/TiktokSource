package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class WindowCommentUserGuide implements Serializable {

    @SerializedName("btn_text")
    public String btnText;

    @SerializedName("btn_url")
    public String btnUrl;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("position")
    public Integer position;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final String getBtnText() {
        return this.btnText;
    }

    public final String getBtnUrl() {
        return this.btnUrl;
    }

    public final String getContent() {
        return this.content;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final String getTitle() {
        return this.title;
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

    public final void setPosition(Integer num) {
        this.position = num;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
