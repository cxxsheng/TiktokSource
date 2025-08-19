package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIChatStatusServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SystemState extends C05I4 {
    public final AIChatStatusServiceLogic aiChatStatusServiceLogic;
    public final SystemContent content;
    public final Message message;
    public final SessionInfo sessionInfo;

    public final SystemState copy(Message message, SessionInfo sessionInfo, SystemContent systemContent, AIChatStatusServiceLogic aIChatStatusServiceLogic) {
        return new SystemState(message, sessionInfo, systemContent, aIChatStatusServiceLogic);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SystemState)) {
            return false;
        }
        SystemState systemState = (SystemState) obj;
        return Intrinsics.areEqual(this.message, systemState.message) && Intrinsics.areEqual(this.sessionInfo, systemState.sessionInfo) && Intrinsics.areEqual(this.content, systemState.content) && Intrinsics.areEqual(this.aiChatStatusServiceLogic, systemState.aiChatStatusServiceLogic);
    }

    public int hashCode() {
        Message message = this.message;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        int iHashCode2 = (iHashCode + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31;
        SystemContent systemContent = this.content;
        int iHashCode3 = (iHashCode2 + (systemContent == null ? 0 : systemContent.hashCode())) * 31;
        AIChatStatusServiceLogic aIChatStatusServiceLogic = this.aiChatStatusServiceLogic;
        return iHashCode3 + (aIChatStatusServiceLogic != null ? aIChatStatusServiceLogic.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SystemState(message=");
        sb.append(this.message);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", aiChatStatusServiceLogic=");
        sb.append(this.aiChatStatusServiceLogic);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AIChatStatusServiceLogic getAiChatStatusServiceLogic() {
        return this.aiChatStatusServiceLogic;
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

    public SystemState() {
        this(null, null, null, null);
    }

    public SystemState(Message message, SessionInfo sessionInfo, SystemContent systemContent, AIChatStatusServiceLogic aIChatStatusServiceLogic) {
        this.message = message;
        this.sessionInfo = sessionInfo;
        this.content = systemContent;
        this.aiChatStatusServiceLogic = aIChatStatusServiceLogic;
    }
}
