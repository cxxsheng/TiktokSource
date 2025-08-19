package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class FirstPublishGuideInfo implements Serializable {

    @SerializedName("btn_text")
    public String btnText;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("link_index")
    public int linkIndex;

    @SerializedName("link_length")
    public int linkLength;

    @SerializedName("link_url")
    public String linkUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final String getBtnText() {
        return this.btnText;
    }

    public final String getContent() {
        return this.content;
    }

    public final int getLinkIndex() {
        return this.linkIndex;
    }

    public final int getLinkLength() {
        return this.linkLength;
    }

    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setBtnText(String str) {
        this.btnText = str;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setLinkIndex(int i) {
        this.linkIndex = i;
    }

    public final void setLinkLength(int i) {
        this.linkLength = i;
    }

    public final void setLinkUrl(String str) {
        this.linkUrl = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
