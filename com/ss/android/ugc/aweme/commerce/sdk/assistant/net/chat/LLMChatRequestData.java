package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat;

import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.ExtRequestInfo;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class LLMChatRequestData {

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName("ext")
    public final ExtRequestInfo ext;

    @SerializedName("msg_content")
    public final String msgContent;

    @SerializedName("msg_type")
    public final int msgType;

    @SerializedName("op_type")
    public final int opType;

    @SerializedName("session_id")
    public final String sessionId;

    @SerializedName(UserBox.TYPE)
    public final String uuid;

    public final LLMChatRequestData copy(int i, String uuid, int i2, String str, String str2, String str3, ExtRequestInfo extRequestInfo) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return new LLMChatRequestData(i, uuid, i2, str, str2, str3, extRequestInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LLMChatRequestData)) {
            return false;
        }
        LLMChatRequestData lLMChatRequestData = (LLMChatRequestData) obj;
        return this.opType == lLMChatRequestData.opType && Intrinsics.areEqual(this.uuid, lLMChatRequestData.uuid) && this.msgType == lLMChatRequestData.msgType && Intrinsics.areEqual(this.msgContent, lLMChatRequestData.msgContent) && Intrinsics.areEqual(this.sessionId, lLMChatRequestData.sessionId) && Intrinsics.areEqual(this.enterFrom, lLMChatRequestData.enterFrom) && Intrinsics.areEqual(this.ext, lLMChatRequestData.ext);
    }

    public int hashCode() {
        int iHashCode = ((((this.opType * 31) + this.uuid.hashCode()) * 31) + this.msgType) * 31;
        String str = this.msgContent;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sessionId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enterFrom;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ExtRequestInfo extRequestInfo = this.ext;
        return iHashCode4 + (extRequestInfo != null ? extRequestInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LLMChatRequestData(opType=");
        sb.append(this.opType);
        sb.append(", uuid=");
        sb.append(this.uuid);
        sb.append(", msgType=");
        sb.append(this.msgType);
        sb.append(", msgContent=");
        sb.append(this.msgContent);
        sb.append(", sessionId=");
        sb.append(this.sessionId);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", ext=");
        sb.append(this.ext);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final ExtRequestInfo getExt() {
        return this.ext;
    }

    public final String getMsgContent() {
        return this.msgContent;
    }

    public final int getMsgType() {
        return this.msgType;
    }

    public final int getOpType() {
        return this.opType;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public LLMChatRequestData() {
        this(OpType.DEFAULT.getValue(), UUID.randomUUID().toString(), 1, null, null, null, null);
    }

    public LLMChatRequestData(int i, String uuid, int i2, String str, String str2, String str3, ExtRequestInfo extRequestInfo) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.opType = i;
        this.uuid = uuid;
        this.msgType = i2;
        this.msgContent = str;
        this.sessionId = str2;
        this.enterFrom = str3;
        this.ext = extRequestInfo;
    }
}
