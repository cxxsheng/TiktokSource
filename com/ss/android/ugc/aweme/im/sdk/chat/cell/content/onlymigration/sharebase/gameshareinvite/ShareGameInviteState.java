package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.gameshareinvite;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ShareGameInviteState extends ShareBaseCellState {
    public final IMGameShareInviteContent content;
    public final boolean isSender;
    public final Message msg;
    public final SessionInfo sessionInfo;

    public final ShareGameInviteState copy(Message message, IMGameShareInviteContent iMGameShareInviteContent, SessionInfo sessionInfo, boolean z) {
        return new ShareGameInviteState(message, iMGameShareInviteContent, sessionInfo, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareGameInviteState)) {
            return false;
        }
        ShareGameInviteState shareGameInviteState = (ShareGameInviteState) obj;
        return Intrinsics.areEqual(this.msg, shareGameInviteState.msg) && Intrinsics.areEqual(this.content, shareGameInviteState.content) && Intrinsics.areEqual(this.sessionInfo, shareGameInviteState.sessionInfo) && this.isSender == shareGameInviteState.isSender;
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        IMGameShareInviteContent iMGameShareInviteContent = this.content;
        int iHashCode2 = (iHashCode + (iMGameShareInviteContent == null ? 0 : iMGameShareInviteContent.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        return ((iHashCode2 + (sessionInfo != null ? sessionInfo.hashCode() : 0)) * 31) + (this.isSender ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareGameInviteState(msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(", isSender=");
        sb.append(this.isSender);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IMGameShareInviteContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState
    public Message getMsg() {
        return this.msg;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final boolean isSender() {
        return this.isSender;
    }

    public ShareGameInviteState() {
        this(null, null, null, false);
    }

    public ShareGameInviteState(Message message, IMGameShareInviteContent iMGameShareInviteContent, SessionInfo sessionInfo, boolean z) {
        super(message);
        this.msg = message;
        this.content = iMGameShareInviteContent;
        this.sessionInfo = sessionInfo;
        this.isSender = z;
    }
}
