package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareclosefriend;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareCloseFriendState extends C05I4 {
    public final ShareCloseFriendContent content;
    public final Message message;
    public final SessionInfo sessionInfo;

    public final ShareCloseFriendState copy(Message message, SessionInfo sessionInfo, ShareCloseFriendContent shareCloseFriendContent) {
        return new ShareCloseFriendState(message, sessionInfo, shareCloseFriendContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareCloseFriendState)) {
            return false;
        }
        ShareCloseFriendState shareCloseFriendState = (ShareCloseFriendState) obj;
        return Intrinsics.areEqual(this.message, shareCloseFriendState.message) && Intrinsics.areEqual(this.sessionInfo, shareCloseFriendState.sessionInfo) && Intrinsics.areEqual(this.content, shareCloseFriendState.content);
    }

    public int hashCode() {
        Message message = this.message;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        int iHashCode2 = (iHashCode + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31;
        ShareCloseFriendContent shareCloseFriendContent = this.content;
        return iHashCode2 + (shareCloseFriendContent != null ? shareCloseFriendContent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareCloseFriendState(message=");
        sb.append(this.message);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareCloseFriendContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public ShareCloseFriendState() {
        this(null, null, null);
    }

    public ShareCloseFriendState(Message message, SessionInfo sessionInfo, ShareCloseFriendContent shareCloseFriendContent) {
        this.message = message;
        this.sessionInfo = sessionInfo;
        this.content = shareCloseFriendContent;
    }
}
