package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.xplanoevideo;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.XPlanOeVideoContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class XPlanOeVideoState extends ShareBaseCellState {
    public final XPlanOeVideoContent content;
    public final Message msg;
    public final SessionInfo sessionInfo;

    public final XPlanOeVideoState copy(Message message, XPlanOeVideoContent xPlanOeVideoContent, SessionInfo sessionInfo) {
        return new XPlanOeVideoState(message, xPlanOeVideoContent, sessionInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XPlanOeVideoState)) {
            return false;
        }
        XPlanOeVideoState xPlanOeVideoState = (XPlanOeVideoState) obj;
        return Intrinsics.areEqual(this.msg, xPlanOeVideoState.msg) && Intrinsics.areEqual(this.content, xPlanOeVideoState.content) && Intrinsics.areEqual(this.sessionInfo, xPlanOeVideoState.sessionInfo);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        XPlanOeVideoContent xPlanOeVideoContent = this.content;
        int iHashCode2 = (iHashCode + (xPlanOeVideoContent == null ? 0 : xPlanOeVideoContent.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        return iHashCode2 + (sessionInfo != null ? sessionInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XPlanOeVideoState(msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final XPlanOeVideoContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState
    public Message getMsg() {
        return this.msg;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public XPlanOeVideoState() {
        this(null, null, null);
    }

    public XPlanOeVideoState(Message message, XPlanOeVideoContent xPlanOeVideoContent, SessionInfo sessionInfo) {
        super(message);
        this.msg = message;
        this.content = xPlanOeVideoContent;
        this.sessionInfo = sessionInfo;
    }
}
