package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C2171008Vt;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LegacySendState extends C05I4 {
    public final boolean isWallpaperFinalSet;
    public final Message message;
    public final boolean show;
    public final C2171008Vt stateContext;

    public final LegacySendState copy(boolean z, Message message, C2171008Vt c2171008Vt, boolean z2) {
        return new LegacySendState(z, message, c2171008Vt, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LegacySendState)) {
            return false;
        }
        LegacySendState legacySendState = (LegacySendState) obj;
        return this.show == legacySendState.show && Intrinsics.areEqual(this.message, legacySendState.message) && Intrinsics.areEqual(this.stateContext, legacySendState.stateContext) && this.isWallpaperFinalSet == legacySendState.isWallpaperFinalSet;
    }

    public int hashCode() {
        int i = (this.show ? 1231 : 1237) * 31;
        Message message = this.message;
        int iHashCode = (i + (message == null ? 0 : message.hashCode())) * 31;
        C2171008Vt c2171008Vt = this.stateContext;
        return ((iHashCode + (c2171008Vt != null ? c2171008Vt.hashCode() : 0)) * 31) + (this.isWallpaperFinalSet ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LegacySendState(show=");
        sb.append(this.show);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", stateContext=");
        sb.append(this.stateContext);
        sb.append(", isWallpaperFinalSet=");
        sb.append(this.isWallpaperFinalSet);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Message getMessage() {
        return this.message;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final C2171008Vt getStateContext() {
        return this.stateContext;
    }

    public final boolean isWallpaperFinalSet() {
        return this.isWallpaperFinalSet;
    }

    public LegacySendState() {
        this(false, null, null, false);
    }

    public LegacySendState(boolean z, Message message, C2171008Vt c2171008Vt, boolean z2) {
        this.show = z;
        this.message = message;
        this.stateContext = c2171008Vt;
        this.isWallpaperFinalSet = z2;
    }
}
