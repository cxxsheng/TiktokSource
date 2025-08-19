package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.sharepoisimple;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SharePoiSimpleState extends ShareBaseCellState {
    public final SharePoiContent content;
    public final Message msg;
    public final SessionInfo sessionInfo;

    public final SharePoiSimpleState copy(Message message, SharePoiContent sharePoiContent, SessionInfo sessionInfo) {
        return new SharePoiSimpleState(message, sharePoiContent, sessionInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharePoiSimpleState)) {
            return false;
        }
        SharePoiSimpleState sharePoiSimpleState = (SharePoiSimpleState) obj;
        return Intrinsics.areEqual(this.msg, sharePoiSimpleState.msg) && Intrinsics.areEqual(this.content, sharePoiSimpleState.content) && Intrinsics.areEqual(this.sessionInfo, sharePoiSimpleState.sessionInfo);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        SharePoiContent sharePoiContent = this.content;
        int iHashCode2 = (iHashCode + (sharePoiContent == null ? 0 : sharePoiContent.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        return iHashCode2 + (sessionInfo != null ? sessionInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePoiSimpleState(msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SharePoiContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState
    public Message getMsg() {
        return this.msg;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public SharePoiSimpleState() {
        this(null, null, null);
    }

    public SharePoiSimpleState(Message message, SharePoiContent sharePoiContent, SessionInfo sessionInfo) {
        super(message);
        this.msg = message;
        this.content = sharePoiContent;
        this.sessionInfo = sessionInfo;
    }
}
