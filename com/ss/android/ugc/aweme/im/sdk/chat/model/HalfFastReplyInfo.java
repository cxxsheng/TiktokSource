package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.MentionData;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class HalfFastReplyInfo implements Serializable {

    @SerializedName("external_ref")
    public ExternalRefInfo externalRef;

    @SerializedName("hintContent")
    public String hintContent;

    @SerializedName("mention_data")
    public MentionData mentionData;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final ExternalRefInfo getExternalRef() {
        return this.externalRef;
    }

    public final String getHintContent() {
        return this.hintContent;
    }

    public final MentionData getMentionData() {
        return this.mentionData;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setExternalRef(ExternalRefInfo externalRefInfo) {
        this.externalRef = externalRefInfo;
    }

    public final void setHintContent(String str) {
        this.hintContent = str;
    }

    public final void setMentionData(MentionData mentionData) {
        this.mentionData = mentionData;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
