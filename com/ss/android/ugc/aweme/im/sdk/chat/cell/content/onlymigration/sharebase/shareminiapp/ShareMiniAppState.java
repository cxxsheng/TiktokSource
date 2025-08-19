package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.sharebase.shareminiapp;

import X.C1746200vQt;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMiniAppContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareMiniAppState extends ShareBaseCellState {
    public final ShareMiniAppContent content;
    public final Message msg;
    public final C1746200vQt prePictureData;
    public final SessionInfo sessionInfo;

    public final ShareMiniAppState copy(Message message, ShareMiniAppContent shareMiniAppContent, SessionInfo sessionInfo, C1746200vQt c1746200vQt) {
        return new ShareMiniAppState(message, shareMiniAppContent, sessionInfo, c1746200vQt);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareMiniAppState)) {
            return false;
        }
        ShareMiniAppState shareMiniAppState = (ShareMiniAppState) obj;
        return Intrinsics.areEqual(this.msg, shareMiniAppState.msg) && Intrinsics.areEqual(this.content, shareMiniAppState.content) && Intrinsics.areEqual(this.sessionInfo, shareMiniAppState.sessionInfo) && Intrinsics.areEqual(this.prePictureData, shareMiniAppState.prePictureData);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        ShareMiniAppContent shareMiniAppContent = this.content;
        int iHashCode2 = (iHashCode + (shareMiniAppContent == null ? 0 : shareMiniAppContent.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        int iHashCode3 = (iHashCode2 + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31;
        C1746200vQt c1746200vQt = this.prePictureData;
        return iHashCode3 + (c1746200vQt != null ? c1746200vQt.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareMiniAppState(msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(", prePictureData=");
        sb.append(this.prePictureData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareMiniAppContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState
    public Message getMsg() {
        return this.msg;
    }

    public final C1746200vQt getPrePictureData() {
        return this.prePictureData;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public ShareMiniAppState() {
        this(null, null, null, null);
    }

    public ShareMiniAppState(Message message, ShareMiniAppContent shareMiniAppContent, SessionInfo sessionInfo, C1746200vQt c1746200vQt) {
        super(message);
        this.msg = message;
        this.content = shareMiniAppContent;
        this.sessionInfo = sessionInfo;
        this.prePictureData = c1746200vQt;
    }
}
