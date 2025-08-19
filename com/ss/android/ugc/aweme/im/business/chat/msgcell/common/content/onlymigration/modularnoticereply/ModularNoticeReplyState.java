package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.modularnoticereply;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ModularNoticeReplyContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ModularNoticeReplyState extends C05I4 {
    public final ModularNoticeReplyContent content;
    public final boolean isSender;
    public final Message message;
    public final SessionInfo sessionInfo;

    public final ModularNoticeReplyState copy(ModularNoticeReplyContent modularNoticeReplyContent, Message message, SessionInfo sessionInfo, boolean z) {
        return new ModularNoticeReplyState(modularNoticeReplyContent, message, sessionInfo, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModularNoticeReplyState)) {
            return false;
        }
        ModularNoticeReplyState modularNoticeReplyState = (ModularNoticeReplyState) obj;
        return Intrinsics.areEqual(this.content, modularNoticeReplyState.content) && Intrinsics.areEqual(this.message, modularNoticeReplyState.message) && Intrinsics.areEqual(this.sessionInfo, modularNoticeReplyState.sessionInfo) && this.isSender == modularNoticeReplyState.isSender;
    }

    public int hashCode() {
        ModularNoticeReplyContent modularNoticeReplyContent = this.content;
        int iHashCode = (modularNoticeReplyContent == null ? 0 : modularNoticeReplyContent.hashCode()) * 31;
        Message message = this.message;
        int iHashCode2 = (iHashCode + (message == null ? 0 : message.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        return ((iHashCode2 + (sessionInfo != null ? sessionInfo.hashCode() : 0)) * 31) + (this.isSender ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ModularNoticeReplyState(content=");
        sb.append(this.content);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(", isSender=");
        sb.append(this.isSender);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ModularNoticeReplyContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final boolean isSender() {
        return this.isSender;
    }

    public ModularNoticeReplyState() {
        this(null, null, null, false);
    }

    public ModularNoticeReplyState(ModularNoticeReplyContent modularNoticeReplyContent, Message message, SessionInfo sessionInfo, boolean z) {
        this.content = modularNoticeReplyContent;
        this.message = message;
        this.sessionInfo = sessionInfo;
        this.isSender = z;
    }
}
