package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AIMsgGenerateSourceState extends C05I4 {
    public final boolean canShow;
    public final boolean isWallpaperFinalSet;
    public final Message msg;

    public final AIMsgGenerateSourceState copy(boolean z, Message message, boolean z2) {
        return new AIMsgGenerateSourceState(z, message, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIMsgGenerateSourceState)) {
            return false;
        }
        AIMsgGenerateSourceState aIMsgGenerateSourceState = (AIMsgGenerateSourceState) obj;
        return this.canShow == aIMsgGenerateSourceState.canShow && Intrinsics.areEqual(this.msg, aIMsgGenerateSourceState.msg) && this.isWallpaperFinalSet == aIMsgGenerateSourceState.isWallpaperFinalSet;
    }

    public int hashCode() {
        int i = (this.canShow ? 1231 : 1237) * 31;
        Message message = this.msg;
        return ((i + (message == null ? 0 : message.hashCode())) * 31) + (this.isWallpaperFinalSet ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIMsgGenerateSourceState(canShow=");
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

    public AIMsgGenerateSourceState() {
        this(false, null, false);
    }

    public AIMsgGenerateSourceState(boolean z, Message message, boolean z2) {
        this.canShow = z;
        this.msg = message;
        this.isWallpaperFinalSet = z2;
    }
}
