package com.ss.android.ugc.aweme.goldbooster_api.innerpush.model;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;

/* loaded from: classes44.dex */
public final class LongLinkMsgExtra {
    public transient InnerPushMessage message;

    @SerializedName("msg_args")
    public LongLinkMsgArgs msgArgs;

    @SerializedName("msg_content")
    public JsonElement msgContent;
    public transient boolean userPsortParams;
    public transient String title = "";
    public transient String text = "";
    public transient String openUrl = "";
    public transient String imageUrl = "";

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final InnerPushMessage getMessage() {
        return this.message;
    }

    public final LongLinkMsgArgs getMsgArgs() {
        return this.msgArgs;
    }

    public final JsonElement getMsgContent() {
        return this.msgContent;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean getUserPsortParams() {
        return this.userPsortParams;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setMessage(InnerPushMessage innerPushMessage) {
        this.message = innerPushMessage;
    }

    public final void setMsgArgs(LongLinkMsgArgs longLinkMsgArgs) {
        this.msgArgs = longLinkMsgArgs;
    }

    public final void setMsgContent(JsonElement jsonElement) {
        this.msgContent = jsonElement;
    }

    public final void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUserPsortParams(boolean z) {
        this.userPsortParams = z;
    }
}
