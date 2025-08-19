package com.ss.android.ugc.aweme.im.service.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ThreadInfo implements Serializable {
    public final String rootConversationId;
    public final Long rootConversationShortId;
    public final String rootMsgClientId;
    public final String rootMsgId;
    public final Integer rootMsgType;
    public Integer threadOutDisplayMsgCount;

    public final ThreadInfo copy(String rootMsgId, String rootMsgClientId, Long l, String rootConversationId, Integer num) {
        Intrinsics.checkNotNullParameter(rootMsgId, "rootMsgId");
        Intrinsics.checkNotNullParameter(rootMsgClientId, "rootMsgClientId");
        Intrinsics.checkNotNullParameter(rootConversationId, "rootConversationId");
        return new ThreadInfo(rootMsgId, rootMsgClientId, l, rootConversationId, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThreadInfo)) {
            return false;
        }
        ThreadInfo threadInfo = (ThreadInfo) obj;
        return Intrinsics.areEqual(this.rootMsgId, threadInfo.rootMsgId) && Intrinsics.areEqual(this.rootMsgClientId, threadInfo.rootMsgClientId) && Intrinsics.areEqual(this.rootConversationShortId, threadInfo.rootConversationShortId) && Intrinsics.areEqual(this.rootConversationId, threadInfo.rootConversationId) && Intrinsics.areEqual(this.rootMsgType, threadInfo.rootMsgType);
    }

    public int hashCode() {
        int iHashCode = ((this.rootMsgId.hashCode() * 31) + this.rootMsgClientId.hashCode()) * 31;
        Long l = this.rootConversationShortId;
        int iHashCode2 = (((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + this.rootConversationId.hashCode()) * 31;
        Integer num = this.rootMsgType;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String getRootConversationId() {
        return this.rootConversationId;
    }

    public final Long getRootConversationShortId() {
        return this.rootConversationShortId;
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

    public final Integer getThreadOutDisplayMsgCount() {
        return this.threadOutDisplayMsgCount;
    }

    public final boolean isValid() {
        if (IMExtensionsKt.isNonNullOrEmpty(this.rootMsgId) && IMExtensionsKt.isNonNullOrEmpty(this.rootMsgClientId) && IMExtensionsKt.isNonNullOrEmpty(this.rootConversationId) && this.rootConversationShortId != null) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[\nrootMsgId: ");
        sb.append(this.rootMsgId);
        sb.append("\n rootMsgClientId: ");
        sb.append(this.rootMsgClientId);
        sb.append("\n rootConversationShortId: ");
        sb.append(this.rootConversationShortId);
        sb.append("\n rootConversationId: ");
        sb.append(this.rootConversationId);
        sb.append("\n ]");
        return StringBuilderCache.release(sb);
    }

    public final void setThreadOutDisplayMsgCount(Integer num) {
        this.threadOutDisplayMsgCount = num;
    }

    public ThreadInfo(String rootMsgId, String rootMsgClientId, Long l, String rootConversationId, Integer num) {
        Intrinsics.checkNotNullParameter(rootMsgId, "rootMsgId");
        Intrinsics.checkNotNullParameter(rootMsgClientId, "rootMsgClientId");
        Intrinsics.checkNotNullParameter(rootConversationId, "rootConversationId");
        this.rootMsgId = rootMsgId;
        this.rootMsgClientId = rootMsgClientId;
        this.rootConversationShortId = l;
        this.rootConversationId = rootConversationId;
        this.rootMsgType = num;
    }
}
