package com.ss.android.ugc.aweme.im.service.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ChatEarlyPreloadParam implements Serializable {
    public int chatType;
    public IMUser imUser;
    public String sessionId;
    public long targetMsgOrderIndex;

    public final ChatEarlyPreloadParam copy(String str, int i, IMUser iMUser, long j) {
        return new ChatEarlyPreloadParam(str, i, iMUser, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatEarlyPreloadParam)) {
            return false;
        }
        ChatEarlyPreloadParam chatEarlyPreloadParam = (ChatEarlyPreloadParam) obj;
        return Intrinsics.areEqual(this.sessionId, chatEarlyPreloadParam.sessionId) && this.chatType == chatEarlyPreloadParam.chatType && Intrinsics.areEqual(this.imUser, chatEarlyPreloadParam.imUser) && this.targetMsgOrderIndex == chatEarlyPreloadParam.targetMsgOrderIndex;
    }

    public int hashCode() {
        String str = this.sessionId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.chatType) * 31;
        IMUser iMUser = this.imUser;
        int iHashCode2 = (iHashCode + (iMUser != null ? iMUser.hashCode() : 0)) * 31;
        long j = this.targetMsgOrderIndex;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatEarlyPreloadParam(sessionId=");
        sb.append(this.sessionId);
        sb.append(", chatType=");
        sb.append(this.chatType);
        sb.append(", imUser=");
        sb.append(this.imUser);
        sb.append(", targetMsgOrderIndex=");
        sb.append(this.targetMsgOrderIndex);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getChatType() {
        return this.chatType;
    }

    public final IMUser getImUser() {
        return this.imUser;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final long getTargetMsgOrderIndex() {
        return this.targetMsgOrderIndex;
    }

    public final void setChatType(int i) {
        this.chatType = i;
    }

    public final void setImUser(IMUser iMUser) {
        this.imUser = iMUser;
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    public final void setTargetMsgOrderIndex(long j) {
        this.targetMsgOrderIndex = j;
    }

    public ChatEarlyPreloadParam(String str, int i, IMUser iMUser, long j) {
        this.sessionId = str;
        this.chatType = i;
        this.imUser = iMUser;
        this.targetMsgOrderIndex = j;
    }
}
