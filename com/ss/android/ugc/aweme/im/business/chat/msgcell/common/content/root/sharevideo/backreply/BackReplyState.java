package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class BackReplyState extends C05I4 {
    public final boolean canReply;
    public final boolean isRecognize;
    public final boolean isWallpaperSet;
    public final Message msg;
    public final boolean showBackReply;

    public final BackReplyState copy(Message message, boolean z, boolean z2, boolean z3, boolean z4) {
        return new BackReplyState(message, z, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackReplyState)) {
            return false;
        }
        BackReplyState backReplyState = (BackReplyState) obj;
        return Intrinsics.areEqual(this.msg, backReplyState.msg) && this.showBackReply == backReplyState.showBackReply && this.isRecognize == backReplyState.isRecognize && this.isWallpaperSet == backReplyState.isWallpaperSet && this.canReply == backReplyState.canReply;
    }

    public int hashCode() {
        Message message = this.msg;
        return ((((((((message == null ? 0 : message.hashCode()) * 31) + (this.showBackReply ? 1231 : 1237)) * 31) + (this.isRecognize ? 1231 : 1237)) * 31) + (this.isWallpaperSet ? 1231 : 1237)) * 31) + (this.canReply ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackReplyState(msg=");
        sb.append(this.msg);
        sb.append(", showBackReply=");
        sb.append(this.showBackReply);
        sb.append(", isRecognize=");
        sb.append(this.isRecognize);
        sb.append(", isWallpaperSet=");
        sb.append(this.isWallpaperSet);
        sb.append(", canReply=");
        sb.append(this.canReply);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCanReply() {
        return this.canReply;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final boolean getShowBackReply() {
        return this.showBackReply;
    }

    public final boolean isRecognize() {
        return this.isRecognize;
    }

    public final boolean isWallpaperSet() {
        return this.isWallpaperSet;
    }

    public BackReplyState() {
        this(null, false, false, false, false);
    }

    public BackReplyState(Message message, boolean z, boolean z2, boolean z3, boolean z4) {
        this.msg = message;
        this.showBackReply = z;
        this.isRecognize = z2;
        this.isWallpaperSet = z3;
        this.canReply = z4;
    }
}
