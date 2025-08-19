package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FormatMsgSourceState extends C05I4 {
    public final boolean canShow;
    public final boolean isWallpaperFinalSet;
    public final Message msg;

    public final FormatMsgSourceState copy(boolean z, Message message, boolean z2) {
        return new FormatMsgSourceState(z, message, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FormatMsgSourceState)) {
            return false;
        }
        FormatMsgSourceState formatMsgSourceState = (FormatMsgSourceState) obj;
        return this.canShow == formatMsgSourceState.canShow && Intrinsics.areEqual(this.msg, formatMsgSourceState.msg) && this.isWallpaperFinalSet == formatMsgSourceState.isWallpaperFinalSet;
    }

    public int hashCode() {
        int i = (this.canShow ? 1231 : 1237) * 31;
        Message message = this.msg;
        return ((i + (message == null ? 0 : message.hashCode())) * 31) + (this.isWallpaperFinalSet ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatMsgSourceState(canShow=");
        sb.append(this.canShow);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", isWallpaperFinalSet=");
        sb.append(this.isWallpaperFinalSet);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCanShow() {
        return this.canShow;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final boolean isWallpaperFinalSet() {
        return this.isWallpaperFinalSet;
    }

    public FormatMsgSourceState() {
        this(false, null, false);
    }

    public FormatMsgSourceState(boolean z, Message message, boolean z2) {
        this.canShow = z;
        this.msg = message;
        this.isWallpaperFinalSet = z2;
    }
}
