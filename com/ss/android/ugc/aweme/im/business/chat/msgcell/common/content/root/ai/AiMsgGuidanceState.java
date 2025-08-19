package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AiMsgGuidanceState extends C05I4 {
    public final boolean canShow;
    public final boolean isWallpaperFinalSet;
    public final Message msg;

    public final AiMsgGuidanceState copy(boolean z, Message message, boolean z2) {
        return new AiMsgGuidanceState(z, message, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiMsgGuidanceState)) {
            return false;
        }
        AiMsgGuidanceState aiMsgGuidanceState = (AiMsgGuidanceState) obj;
        return this.canShow == aiMsgGuidanceState.canShow && Intrinsics.areEqual(this.msg, aiMsgGuidanceState.msg) && this.isWallpaperFinalSet == aiMsgGuidanceState.isWallpaperFinalSet;
    }

    public int hashCode() {
        int i = (this.canShow ? 1231 : 1237) * 31;
        Message message = this.msg;
        return ((i + (message == null ? 0 : message.hashCode())) * 31) + (this.isWallpaperFinalSet ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiMsgGuidanceState(canShow=");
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

    public AiMsgGuidanceState() {
        this(false, null, false);
    }

    public AiMsgGuidanceState(boolean z, Message message, boolean z2) {
        this.canShow = z;
        this.msg = message;
        this.isWallpaperFinalSet = z2;
    }
}
