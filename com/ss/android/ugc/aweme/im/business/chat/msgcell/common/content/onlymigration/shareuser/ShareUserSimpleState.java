package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareuser;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareUserContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareUserSimpleState extends C05I4 {
    public final ShareUserContent content;
    public final Message message;
    public SessionInfo sessionInfo;

    public final ShareUserSimpleState copy(ShareUserContent shareUserContent, Message message, SessionInfo sessionInfo) {
        return new ShareUserSimpleState(shareUserContent, message, sessionInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareUserSimpleState)) {
            return false;
        }
        ShareUserSimpleState shareUserSimpleState = (ShareUserSimpleState) obj;
        return Intrinsics.areEqual(this.content, shareUserSimpleState.content) && Intrinsics.areEqual(this.message, shareUserSimpleState.message) && Intrinsics.areEqual(this.sessionInfo, shareUserSimpleState.sessionInfo);
    }

    public int hashCode() {
        ShareUserContent shareUserContent = this.content;
        int iHashCode = (shareUserContent == null ? 0 : shareUserContent.hashCode()) * 31;
        Message message = this.message;
        int iHashCode2 = (iHashCode + (message == null ? 0 : message.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        return iHashCode2 + (sessionInfo != null ? sessionInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareUserSimpleState(content=");
        sb.append(this.content);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareUserContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public ShareUserSimpleState() {
        this(null, null, null);
    }

    public final void setSessionInfo(SessionInfo sessionInfo) {
        this.sessionInfo = sessionInfo;
    }

    public ShareUserSimpleState(ShareUserContent shareUserContent, Message message, SessionInfo sessionInfo) {
        this.content = shareUserContent;
        this.message = message;
        this.sessionInfo = sessionInfo;
    }
}
