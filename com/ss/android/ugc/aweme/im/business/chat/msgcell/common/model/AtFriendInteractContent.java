package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;

/* loaded from: classes6.dex */
public final class AtFriendInteractContent extends BaseContent {

    @SerializedName("itemId")
    public String itemId = "";

    @SerializedName("content_title")
    public String contentTitle = "";

    @SerializedName("text")
    public String text = "";

    @SerializedName("uid")
    public String senderUid = "";

    public final String getContentTitle() {
        return this.contentTitle;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getSenderUid() {
        return this.senderUid;
    }

    public final String getText() {
        return this.text;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        String str = this.text;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void setContentTitle(String str) {
        this.contentTitle = str;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setSenderUid(String str) {
        this.senderUid = str;
    }

    public final void setText(String str) {
        this.text = str;
    }
}
