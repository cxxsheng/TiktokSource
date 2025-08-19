package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LLMChatChunkedResponse {

    @SerializedName("chunk_index")
    public final int chunkIndex;

    @SerializedName("event")
    public final int event;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra extra;

    @SerializedName("msg")
    public final Msg msg;

    @SerializedName("msg_content_patch")
    public final MsgContentPatch msgContentPatch;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("sug")
    public final List<Sug> sugList;

    @SerializedName("Tag")
    public final Tag tag;

    public final LLMChatChunkedResponse copy(int i, String str, int i2, int i3, Msg msg, List<Sug> list, MsgContentPatch msgContentPatch, Extra extra, Tag tag) {
        return new LLMChatChunkedResponse(i, str, i2, i3, msg, list, msgContentPatch, extra, tag);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LLMChatChunkedResponse)) {
            return false;
        }
        LLMChatChunkedResponse lLMChatChunkedResponse = (LLMChatChunkedResponse) obj;
        return this.statusCode == lLMChatChunkedResponse.statusCode && Intrinsics.areEqual(this.statusMsg, lLMChatChunkedResponse.statusMsg) && this.event == lLMChatChunkedResponse.event && this.chunkIndex == lLMChatChunkedResponse.chunkIndex && Intrinsics.areEqual(this.msg, lLMChatChunkedResponse.msg) && Intrinsics.areEqual(this.sugList, lLMChatChunkedResponse.sugList) && Intrinsics.areEqual(this.msgContentPatch, lLMChatChunkedResponse.msgContentPatch) && Intrinsics.areEqual(this.extra, lLMChatChunkedResponse.extra) && Intrinsics.areEqual(this.tag, lLMChatChunkedResponse.tag);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + this.event) * 31) + this.chunkIndex) * 31;
        Msg msg = this.msg;
        int iHashCode2 = (iHashCode + (msg == null ? 0 : msg.hashCode())) * 31;
        List<Sug> list = this.sugList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        MsgContentPatch msgContentPatch = this.msgContentPatch;
        int iHashCode4 = (iHashCode3 + (msgContentPatch == null ? 0 : msgContentPatch.hashCode())) * 31;
        Extra extra = this.extra;
        int iHashCode5 = (iHashCode4 + (extra == null ? 0 : extra.hashCode())) * 31;
        Tag tag = this.tag;
        return iHashCode5 + (tag != null ? tag.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LLMChatChunkedResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", event=");
        sb.append(this.event);
        sb.append(", chunkIndex=");
        sb.append(this.chunkIndex);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", sugList=");
        sb.append(this.sugList);
        sb.append(", msgContentPatch=");
        sb.append(this.msgContentPatch);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", tag=");
        sb.append(this.tag);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getChunkIndex() {
        return this.chunkIndex;
    }

    public final int getEvent() {
        return this.event;
    }

    public final Extra getExtra() {
        return this.extra;
    }

    public final Msg getMsg() {
        return this.msg;
    }

    public final MsgContentPatch getMsgContentPatch() {
        return this.msgContentPatch;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final List<Sug> getSugList() {
        return this.sugList;
    }

    public final Tag getTag() {
        return this.tag;
    }

    public LLMChatChunkedResponse() {
        this(0, null, 0, 0, null, null, null, null, null);
    }

    public LLMChatChunkedResponse(int i, String str, int i2, int i3, Msg msg, List<Sug> list, MsgContentPatch msgContentPatch, Extra extra, Tag tag) {
        this.statusCode = i;
        this.statusMsg = str;
        this.event = i2;
        this.chunkIndex = i3;
        this.msg = msg;
        this.sugList = list;
        this.msgContentPatch = msgContentPatch;
        this.extra = extra;
        this.tag = tag;
    }
}
