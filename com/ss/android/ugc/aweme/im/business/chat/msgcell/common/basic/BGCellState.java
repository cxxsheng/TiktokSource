package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class BGCellState extends C05I4 {
    public final Message msg;

    public final BGCellState copy(Message message) {
        return new BGCellState(message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BGCellState) && Intrinsics.areEqual(this.msg, ((BGCellState) obj).msg);
    }

    public int hashCode() {
        Message message = this.msg;
        if (message == null) {
            return 0;
        }
        return message.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BGCellState(msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Message getMsg() {
        return this.msg;
    }

    public BGCellState() {
        this(null);
    }

    public BGCellState(Message message) {
        this.msg = message;
    }
}
