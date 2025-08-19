package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.newsystem;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NewSystemState extends C05I4 {
    public final SystemContent content;
    public final Message message;
    public final SessionInfo sessionInfo;

    public final NewSystemState copy(Message message, SessionInfo sessionInfo, SystemContent systemContent) {
        return new NewSystemState(message, sessionInfo, systemContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewSystemState)) {
            return false;
        }
        NewSystemState newSystemState = (NewSystemState) obj;
        return Intrinsics.areEqual(this.message, newSystemState.message) && Intrinsics.areEqual(this.sessionInfo, newSystemState.sessionInfo) && Intrinsics.areEqual(this.content, newSystemState.content);
    }

    public int hashCode() {
        Message message = this.message;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        int iHashCode2 = (iHashCode + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31;
        SystemContent systemContent = this.content;
        return iHashCode2 + (systemContent != null ? systemContent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewSystemState(message=");
        sb.append(this.message);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SystemContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public NewSystemState() {
        this(null, null, null);
    }

    public NewSystemState(Message message, SessionInfo sessionInfo, SystemContent systemContent) {
        this.message = message;
        this.sessionInfo = sessionInfo;
        this.content = systemContent;
    }
}
