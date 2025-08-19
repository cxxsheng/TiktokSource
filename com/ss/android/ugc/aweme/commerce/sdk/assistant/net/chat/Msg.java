package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class Msg {

    @SerializedName("conversation_id")
    public final String conversationId;

    @SerializedName("msg_content")
    public final String msgContent;

    @SerializedName("msg_id")
    public final String msgId;

    public final Msg copy(String str, String str2, String str3) {
        return new Msg(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Msg)) {
            return false;
        }
        Msg msg = (Msg) obj;
        return Intrinsics.areEqual(this.msgId, msg.msgId) && Intrinsics.areEqual(this.msgContent, msg.msgContent) && Intrinsics.areEqual(this.conversationId, msg.conversationId);
    }

    public int hashCode() {
        String str = this.msgId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.msgContent;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.conversationId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Msg(msgId=");
        sb.append(this.msgId);
        sb.append(", msgContent=");
        sb.append(this.msgContent);
        sb.append(", conversationId=");
        sb.append(this.conversationId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getMsgContent() {
        return this.msgContent;
    }

    public final String getMsgId() {
        return this.msgId;
    }

    public Msg() {
        this(null, null, null);
    }

    public Msg(String str, String str2, String str3) {
        this.msgId = str;
        this.msgContent = str2;
        this.conversationId = str3;
    }
}
