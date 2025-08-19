package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.gameinvite2;

import X.C1746200vQt;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameInviteV2Content;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareGameInviteV2State extends ShareBaseCellState {
    public final IMGameInviteV2Content content;
    public final boolean isSender;
    public final Message msg;
    public final C1746200vQt preLoadPicData;
    public final SessionInfo sessionInfo;

    public final ShareGameInviteV2State copy(Message message, IMGameInviteV2Content iMGameInviteV2Content, SessionInfo sessionInfo, boolean z, C1746200vQt c1746200vQt) {
        return new ShareGameInviteV2State(message, iMGameInviteV2Content, sessionInfo, z, c1746200vQt);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareGameInviteV2State)) {
            return false;
        }
        ShareGameInviteV2State shareGameInviteV2State = (ShareGameInviteV2State) obj;
        return Intrinsics.areEqual(this.msg, shareGameInviteV2State.msg) && Intrinsics.areEqual(this.content, shareGameInviteV2State.content) && Intrinsics.areEqual(this.sessionInfo, shareGameInviteV2State.sessionInfo) && this.isSender == shareGameInviteV2State.isSender && Intrinsics.areEqual(this.preLoadPicData, shareGameInviteV2State.preLoadPicData);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        IMGameInviteV2Content iMGameInviteV2Content = this.content;
        int iHashCode2 = (iHashCode + (iMGameInviteV2Content == null ? 0 : iMGameInviteV2Content.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        int iHashCode3 = (((iHashCode2 + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31) + (this.isSender ? 1231 : 1237)) * 31;
        C1746200vQt c1746200vQt = this.preLoadPicData;
        return iHashCode3 + (c1746200vQt != null ? c1746200vQt.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareGameInviteV2State(msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(", isSender=");
        sb.append(this.isSender);
        sb.append(", preLoadPicData=");
        sb.append(this.preLoadPicData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IMGameInviteV2Content getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState
    public Message getMsg() {
        return this.msg;
    }

    public final C1746200vQt getPreLoadPicData() {
        return this.preLoadPicData;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final boolean isSender() {
        return this.isSender;
    }

    public ShareGameInviteV2State() {
        this(null, null, null, false, null);
    }

    public ShareGameInviteV2State(Message message, IMGameInviteV2Content iMGameInviteV2Content, SessionInfo sessionInfo, boolean z, C1746200vQt c1746200vQt) {
        super(message);
        this.msg = message;
        this.content = iMGameInviteV2Content;
        this.sessionInfo = sessionInfo;
        this.isSender = z;
        this.preLoadPicData = c1746200vQt;
    }
}
