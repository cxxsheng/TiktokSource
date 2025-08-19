package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CoverTopTipsState extends C05I4 {
    public final Message msg;
    public final String text;

    public final CoverTopTipsState copy(Message message, String str) {
        return new CoverTopTipsState(message, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoverTopTipsState)) {
            return false;
        }
        CoverTopTipsState coverTopTipsState = (CoverTopTipsState) obj;
        return Intrinsics.areEqual(this.msg, coverTopTipsState.msg) && Intrinsics.areEqual(this.text, coverTopTipsState.text);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        String str = this.text;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverTopTipsState(msg=");
        sb.append(this.msg);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final String getText() {
        return this.text;
    }

    public CoverTopTipsState() {
        this(null, null);
    }

    public CoverTopTipsState(Message message, String str) {
        this.msg = message;
        this.text = str;
    }
}
