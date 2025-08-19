package com.ss.android.ugc.aweme.lego.component;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ExceptionMsg {
    public final String msgContent;
    public int msgType;

    public final String getMsgContent() {
        return this.msgContent;
    }

    public final int getMsgType() {
        return this.msgType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExceptionMsg(msgType=");
        sb.append(this.msgType);
        sb.append(", msgContent='");
        sb.append(this.msgContent);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public final void setMsgType(int i) {
        this.msgType = i;
    }

    public ExceptionMsg(int i, String msgContent) {
        Intrinsics.checkNotNullParameter(msgContent, "msgContent");
        this.msgType = i;
        this.msgContent = msgContent;
    }
}
