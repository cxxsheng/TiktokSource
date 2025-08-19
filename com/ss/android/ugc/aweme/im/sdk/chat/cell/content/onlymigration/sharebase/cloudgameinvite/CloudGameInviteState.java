package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.cloudgameinvite;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMCloudGameInviteContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CloudGameInviteState extends ShareBaseCellState {
    public final IMCloudGameInviteContent content;
    public final boolean isSender;
    public final Message msg;
    public final SessionInfo sessionInfo;

    public final CloudGameInviteState copy(Message message, IMCloudGameInviteContent iMCloudGameInviteContent, SessionInfo sessionInfo, boolean z) {
        return new CloudGameInviteState(message, iMCloudGameInviteContent, sessionInfo, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloudGameInviteState)) {
            return false;
        }
        CloudGameInviteState cloudGameInviteState = (CloudGameInviteState) obj;
        return Intrinsics.areEqual(this.msg, cloudGameInviteState.msg) && Intrinsics.areEqual(this.content, cloudGameInviteState.content) && Intrinsics.areEqual(this.sessionInfo, cloudGameInviteState.sessionInfo) && this.isSender == cloudGameInviteState.isSender;
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        IMCloudGameInviteContent iMCloudGameInviteContent = this.content;
        int iHashCode2 = (iHashCode + (iMCloudGameInviteContent == null ? 0 : iMCloudGameInviteContent.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        return ((iHashCode2 + (sessionInfo != null ? sessionInfo.hashCode() : 0)) * 31) + (this.isSender ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudGameInviteState(msg=");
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

    public final IMCloudGameInviteContent getContent() {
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

    public CloudGameInviteState() {
        this(null, null, null, false);
    }

    public CloudGameInviteState(Message message, IMCloudGameInviteContent iMCloudGameInviteContent, SessionInfo sessionInfo, boolean z) {
        super(message);
        this.msg = message;
        this.content = iMCloudGameInviteContent;
        this.sessionInfo = sessionInfo;
        this.isSender = z;
    }
}
