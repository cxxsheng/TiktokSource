package com.ss.android.ugc.aweme.comment.model;

import com.coremedia.iso.boxes.UserBox;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class CommentIntentionStruct implements Serializable {

    @SerializedName("biz_type")
    public String bizType;
    public String cid;

    @SerializedName("button_text")
    public String intentionButtonText;

    @SerializedName("button_url")
    public String intentionButtonUrl;

    @SerializedName("text")
    public String intentionText;

    @SerializedName(UserBox.TYPE)
    public String intentionUuid;
    public String replayCid;
    public int status;

    public final String getBizType() {
        return this.bizType;
    }

    public final String getCid() {
        return this.cid;
    }

    public final String getIntentionButtonText() {
        return this.intentionButtonText;
    }

    public final String getIntentionButtonUrl() {
        return this.intentionButtonUrl;
    }

    public final String getIntentionText() {
        return this.intentionText;
    }

    public final String getIntentionUuid() {
        return this.intentionUuid;
    }

    public final String getReplayCid() {
        return this.replayCid;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setBizType(String str) {
        this.bizType = str;
    }

    public final void setCid(String str) {
        this.cid = str;
    }

    public final void setIntentionButtonText(String str) {
        this.intentionButtonText = str;
    }

    public final void setIntentionButtonUrl(String str) {
        this.intentionButtonUrl = str;
    }

    public final void setIntentionText(String str) {
        this.intentionText = str;
    }

    public final void setIntentionUuid(String str) {
        this.intentionUuid = str;
    }

    public final void setReplayCid(String str) {
        this.replayCid = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }
}
