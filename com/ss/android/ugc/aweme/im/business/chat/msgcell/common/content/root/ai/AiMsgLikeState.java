package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AiMsgLikeState extends C05I4 {
    public final boolean canShow;
    public final boolean isWallpaperFinalSet;
    public final Message msg;
    public final boolean showPublish;

    public final AiMsgLikeState copy(boolean z, Message message, boolean z2, boolean z3) {
        return new AiMsgLikeState(z, message, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiMsgLikeState)) {
            return false;
        }
        AiMsgLikeState aiMsgLikeState = (AiMsgLikeState) obj;
        return this.canShow == aiMsgLikeState.canShow && Intrinsics.areEqual(this.msg, aiMsgLikeState.msg) && this.isWallpaperFinalSet == aiMsgLikeState.isWallpaperFinalSet && this.showPublish == aiMsgLikeState.showPublish;
    }

    public int hashCode() {
        int i = (this.canShow ? 1231 : 1237) * 31;
        Message message = this.msg;
        return ((((i + (message == null ? 0 : message.hashCode())) * 31) + (this.isWallpaperFinalSet ? 1231 : 1237)) * 31) + (this.showPublish ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiMsgLikeState(canShow=");
        sb.append(this.canShow);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", isWallpaperFinalSet=");
        sb.append(this.isWallpaperFinalSet);
        sb.append(", showPublish=");
        sb.append(this.showPublish);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCanShow() {
        return this.canShow;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final boolean getShowPublish() {
        return this.showPublish;
    }

    public final boolean isWallpaperFinalSet() {
        return this.isWallpaperFinalSet;
    }

    public AiMsgLikeState() {
        this(false, null, false, false);
    }

    public AiMsgLikeState(boolean z, Message message, boolean z2, boolean z3) {
        this.canShow = z;
        this.msg = message;
        this.isWallpaperFinalSet = z2;
        this.showPublish = z3;
    }
}
