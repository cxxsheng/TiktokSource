package com.ss.android.ugc.aweme.commerce.sdk.profile;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes54.dex */
public final class ShopUserMessage implements Serializable {

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("has_unread")
    public boolean hasUnread;

    @SerializedName("messages")
    public List<Object> messages;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final boolean getHasUnread() {
        return this.hasUnread;
    }

    public final List<Object> getMessages() {
        return this.messages;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setHasUnread(boolean z) {
        this.hasUnread = z;
    }

    public final void setMessages(List<Object> list) {
        this.messages = list;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }
}
