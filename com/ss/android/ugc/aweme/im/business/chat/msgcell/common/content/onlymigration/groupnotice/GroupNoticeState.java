package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupnotice;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupNoticeState extends C05I4 {
    public final GroupNoticeContent content;
    public final Message message;
    public final SessionInfo sessionInfo;

    public final GroupNoticeState copy(GroupNoticeContent groupNoticeContent, Message message, SessionInfo sessionInfo) {
        return new GroupNoticeState(groupNoticeContent, message, sessionInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupNoticeState)) {
            return false;
        }
        GroupNoticeState groupNoticeState = (GroupNoticeState) obj;
        return Intrinsics.areEqual(this.content, groupNoticeState.content) && Intrinsics.areEqual(this.message, groupNoticeState.message) && Intrinsics.areEqual(this.sessionInfo, groupNoticeState.sessionInfo);
    }

    public int hashCode() {
        GroupNoticeContent groupNoticeContent = this.content;
        int iHashCode = (groupNoticeContent == null ? 0 : groupNoticeContent.hashCode()) * 31;
        Message message = this.message;
        int iHashCode2 = (iHashCode + (message == null ? 0 : message.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        return iHashCode2 + (sessionInfo != null ? sessionInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupNoticeState(content=");
        sb.append(this.content);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GroupNoticeContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public GroupNoticeState() {
        this(null, null, null);
    }

    public GroupNoticeState(GroupNoticeContent groupNoticeContent, Message message, SessionInfo sessionInfo) {
        this.content = groupNoticeContent;
        this.message = message;
        this.sessionInfo = sessionInfo;
    }
}
