package com.bytedance.im.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareMergeMsgDbModel {
    public long LIZ;
    public String LIZIZ = "";
    public Message LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;

    public final String getCardConversationId() {
        return this.LIZIZ;
    }

    public final long getCreateTime() {
        return this.LIZLLL;
    }

    public final Message getMsg() {
        return this.LIZJ;
    }

    public final long getMsgId() {
        return this.LIZ;
    }

    public final long getRequestTime() {
        return this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareMergeMsgDbModel(msgId=");
        sb.append(this.LIZ);
        sb.append(", originMsgId=");
        sb.append(this.LIZIZ);
        sb.append(", createTime=");
        sb.append(this.LIZLLL);
        sb.append(", requestTime=");
        sb.append(this.LJ);
        sb.append(", originShareMergeMsgId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setCreateTime(long j) {
        this.LIZLLL = j;
    }

    public final void setMsg(Message message) {
        this.LIZJ = message;
    }

    public final void setMsgId(long j) {
        this.LIZ = j;
    }

    public final void setRequestTime(long j) {
        this.LJ = j;
    }

    public final void setCardConversationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }
}
