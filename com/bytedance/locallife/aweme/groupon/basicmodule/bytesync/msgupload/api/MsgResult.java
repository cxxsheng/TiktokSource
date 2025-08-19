package com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MsgResult {

    @SerializedName("message_id")
    public final String messageId;

    @SerializedName("msg")
    public final String msg;

    @SerializedName("result")
    public final Boolean result;

    public final MsgResult copy(String str, Boolean bool, String str2) {
        return new MsgResult(str, bool, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MsgResult)) {
            return false;
        }
        MsgResult msgResult = (MsgResult) obj;
        return Intrinsics.areEqual(this.messageId, msgResult.messageId) && Intrinsics.areEqual(this.result, msgResult.result) && Intrinsics.areEqual(this.msg, msgResult.msg);
    }

    public int hashCode() {
        String str = this.messageId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.result;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.msg;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgResult(messageId=");
        sb.append(this.messageId);
        sb.append(", result=");
        sb.append(this.result);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final Boolean getResult() {
        return this.result;
    }

    public MsgResult() {
        this("", Boolean.FALSE, "");
    }

    public MsgResult(String str, Boolean bool, String str2) {
        this.messageId = str;
        this.result = bool;
        this.msg = str2;
    }
}
