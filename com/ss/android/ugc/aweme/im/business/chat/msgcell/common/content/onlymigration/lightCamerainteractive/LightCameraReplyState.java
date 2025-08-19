package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.lightCamerainteractive;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LightCameraReplyState extends C05I4 {
    public final Message message;
    public final SessionInfo sessionInfo;

    public final LightCameraReplyState copy(Message message, SessionInfo sessionInfo) {
        return new LightCameraReplyState(message, sessionInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LightCameraReplyState)) {
            return false;
        }
        LightCameraReplyState lightCameraReplyState = (LightCameraReplyState) obj;
        return Intrinsics.areEqual(this.message, lightCameraReplyState.message) && Intrinsics.areEqual(this.sessionInfo, lightCameraReplyState.sessionInfo);
    }

    public int hashCode() {
        Message message = this.message;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        return iHashCode + (sessionInfo != null ? sessionInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LightCameraReplyState(message=");
        sb.append(this.message);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Message getMessage() {
        return this.message;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public LightCameraReplyState() {
        this(null, null);
    }

    public LightCameraReplyState(Message message, SessionInfo sessionInfo) {
        this.message = message;
        this.sessionInfo = sessionInfo;
    }
}
