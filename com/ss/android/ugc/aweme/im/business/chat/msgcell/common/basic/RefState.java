package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RefState extends C05I4 {
    public final boolean isHighLight;
    public final boolean isLimitedWidth;
    public final boolean isSender;
    public final boolean isWallpaperSet;
    public final Message msg;
    public final RefMsgHint refHint;
    public final Boolean showMsgBubble;

    public final RefState copy(Message message, RefMsgHint refMsgHint, boolean z, boolean z2, boolean z3, Boolean bool, boolean z4) {
        return new RefState(message, refMsgHint, z, z2, z3, bool, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RefState)) {
            return false;
        }
        RefState refState = (RefState) obj;
        return Intrinsics.areEqual(this.msg, refState.msg) && Intrinsics.areEqual(this.refHint, refState.refHint) && this.isSender == refState.isSender && this.isHighLight == refState.isHighLight && this.isWallpaperSet == refState.isWallpaperSet && Intrinsics.areEqual(this.showMsgBubble, refState.showMsgBubble) && this.isLimitedWidth == refState.isLimitedWidth;
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        RefMsgHint refMsgHint = this.refHint;
        int iHashCode2 = (((((((iHashCode + (refMsgHint == null ? 0 : refMsgHint.hashCode())) * 31) + (this.isSender ? 1231 : 1237)) * 31) + (this.isHighLight ? 1231 : 1237)) * 31) + (this.isWallpaperSet ? 1231 : 1237)) * 31;
        Boolean bool = this.showMsgBubble;
        return ((iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31) + (this.isLimitedWidth ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefState(msg=");
        sb.append(this.msg);
        sb.append(", refHint=");
        sb.append(this.refHint);
        sb.append(", isSender=");
        sb.append(this.isSender);
        sb.append(", isHighLight=");
        sb.append(this.isHighLight);
        sb.append(", isWallpaperSet=");
        sb.append(this.isWallpaperSet);
        sb.append(", showMsgBubble=");
        sb.append(this.showMsgBubble);
        sb.append(", isLimitedWidth=");
        sb.append(this.isLimitedWidth);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final RefMsgHint getRefHint() {
        return this.refHint;
    }

    public final Boolean getShowMsgBubble() {
        return this.showMsgBubble;
    }

    public final boolean isHighLight() {
        return this.isHighLight;
    }

    public final boolean isLimitedWidth() {
        return this.isLimitedWidth;
    }

    public final boolean isSender() {
        return this.isSender;
    }

    public final boolean isWallpaperSet() {
        return this.isWallpaperSet;
    }

    public RefState() {
        this(null, null, false, false, false, null, false);
    }

    public RefState(Message message, RefMsgHint refMsgHint, boolean z, boolean z2, boolean z3, Boolean bool, boolean z4) {
        this.msg = message;
        this.refHint = refMsgHint;
        this.isSender = z;
        this.isHighLight = z2;
        this.isWallpaperSet = z3;
        this.showMsgBubble = bool;
        this.isLimitedWidth = z4;
    }
}
