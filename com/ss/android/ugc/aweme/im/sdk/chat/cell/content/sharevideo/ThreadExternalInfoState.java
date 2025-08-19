package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharevideo;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ThreadExternalInfoState extends C05I4 {
    public final boolean canShow;
    public final boolean isWallpaperFinalSet;
    public final Message msg;

    public final ThreadExternalInfoState copy(boolean z, Message message, boolean z2) {
        return new ThreadExternalInfoState(z, message, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThreadExternalInfoState)) {
            return false;
        }
        ThreadExternalInfoState threadExternalInfoState = (ThreadExternalInfoState) obj;
        return this.canShow == threadExternalInfoState.canShow && Intrinsics.areEqual(this.msg, threadExternalInfoState.msg) && this.isWallpaperFinalSet == threadExternalInfoState.isWallpaperFinalSet;
    }

    public int hashCode() {
        int i = (this.canShow ? 1231 : 1237) * 31;
        Message message = this.msg;
        return ((i + (message == null ? 0 : message.hashCode())) * 31) + (this.isWallpaperFinalSet ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadExternalInfoState(canShow=");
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

    public ThreadExternalInfoState() {
        this(false, null, false);
    }

    public ThreadExternalInfoState(boolean z, Message message, boolean z2) {
        this.canShow = z;
        this.msg = message;
        this.isWallpaperFinalSet = z2;
    }
}
