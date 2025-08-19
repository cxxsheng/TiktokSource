package com.ss.android.ugc.aweme.im.sdk.chat;

import com.ss.android.ugc.aweme.im.service.model.ThreadInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ThreadSessionInfo extends SessionInfo {
    public Long attachedConversationShortId;
    public Integer rootMsgType;
    public Integer threadOutDisPlayMsgCount;
    public String attachedConversationId = "";
    public String rootMsgId = "";
    public String rootMsgClientId = "";

    public final String getAttachedConversationId() {
        return this.attachedConversationId;
    }

    public final Long getAttachedConversationShortId() {
        return this.attachedConversationShortId;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo
    public String getChatThemeConversationId() {
        return this.attachedConversationId;
    }

    public final String getRootMsgClientId() {
        return this.rootMsgClientId;
    }

    public final String getRootMsgId() {
        return this.rootMsgId;
    }

    public final Integer getRootMsgType() {
        return this.rootMsgType;
    }

    public final Integer getThreadOutDisPlayMsgCount() {
        return this.threadOutDisPlayMsgCount;
    }

    public final ThreadInfo getThreadInfo() {
        ThreadInfo threadInfo = new ThreadInfo(this.rootMsgId, this.rootMsgClientId, this.attachedConversationShortId, this.attachedConversationId, this.rootMsgType);
        threadInfo.setThreadOutDisplayMsgCount(this.threadOutDisPlayMsgCount);
        return threadInfo;
    }

    public final void setAttachedConversationShortId(Long l) {
        this.attachedConversationShortId = l;
    }

    public final void setRootMsgType(Integer num) {
        this.rootMsgType = num;
    }

    public final void setThreadOutDisPlayMsgCount(Integer num) {
        this.threadOutDisPlayMsgCount = num;
    }

    public final void setAttachedConversationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.attachedConversationId = str;
    }

    public final void setRootMsgClientId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rootMsgClientId = str;
    }

    public final void setRootMsgId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rootMsgId = str;
    }
}
