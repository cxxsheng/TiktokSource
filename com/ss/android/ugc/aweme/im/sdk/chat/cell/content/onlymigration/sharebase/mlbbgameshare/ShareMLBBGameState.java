package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.mlbbgameshare;

import X.C1733210v5w;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ShareMLBBGameState extends ShareBaseCellState {
    public final IMGameShareInviteContent content;
    public final boolean isSender;
    public final C1733210v5w itemData;
    public final Message msg;
    public final SessionInfo sessionInfo;

    public final ShareMLBBGameState copy(Message message, IMGameShareInviteContent iMGameShareInviteContent, SessionInfo sessionInfo, boolean z, C1733210v5w c1733210v5w) {
        return new ShareMLBBGameState(message, iMGameShareInviteContent, sessionInfo, z, c1733210v5w);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareMLBBGameState)) {
            return false;
        }
        ShareMLBBGameState shareMLBBGameState = (ShareMLBBGameState) obj;
        return Intrinsics.areEqual(this.msg, shareMLBBGameState.msg) && Intrinsics.areEqual(this.content, shareMLBBGameState.content) && Intrinsics.areEqual(this.sessionInfo, shareMLBBGameState.sessionInfo) && this.isSender == shareMLBBGameState.isSender && Intrinsics.areEqual(this.itemData, shareMLBBGameState.itemData);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        IMGameShareInviteContent iMGameShareInviteContent = this.content;
        int iHashCode2 = (iHashCode + (iMGameShareInviteContent == null ? 0 : iMGameShareInviteContent.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        int iHashCode3 = (((iHashCode2 + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31) + (this.isSender ? 1231 : 1237)) * 31;
        C1733210v5w c1733210v5w = this.itemData;
        return iHashCode3 + (c1733210v5w != null ? c1733210v5w.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareMLBBGameState(msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(", isSender=");
        sb.append(this.isSender);
        sb.append(", itemData=");
        sb.append(this.itemData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IMGameShareInviteContent getContent() {
        return this.content;
    }

    public final C1733210v5w getItemData() {
        return this.itemData;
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

    public ShareMLBBGameState() {
        this(null, null, null, false, null);
    }

    public ShareMLBBGameState(Message message, IMGameShareInviteContent iMGameShareInviteContent, SessionInfo sessionInfo, boolean z, C1733210v5w c1733210v5w) {
        super(message);
        this.msg = message;
        this.content = iMGameShareInviteContent;
        this.sessionInfo = sessionInfo;
        this.isSender = z;
        this.itemData = c1733210v5w;
    }
}
