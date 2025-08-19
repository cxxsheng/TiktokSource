package com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ThreadAnchorData {
    public final long LIZ;
    public Message LIZIZ;
    public Conversation LIZJ;
    public volatile Long LIZLLL;
    public volatile Integer LJ;
    public Long LJFF;
    public boolean LJI;
    public int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThreadAnchorData)) {
            return false;
        }
        ThreadAnchorData threadAnchorData = (ThreadAnchorData) obj;
        return this.LIZ == threadAnchorData.LIZ && Intrinsics.areEqual(this.LIZIZ, threadAnchorData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, threadAnchorData.LIZJ) && Intrinsics.areEqual(this.LIZLLL, threadAnchorData.LIZLLL) && Intrinsics.areEqual(this.LJ, threadAnchorData.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        Message message = this.LIZIZ;
        return ((((((i + (message == null ? 0 : message.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL == null ? 0 : this.LIZLLL.hashCode())) * 31) + (this.LJ != null ? this.LJ.hashCode() : 0);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ThreadAnchorRootMsgStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ThreadAnchorRootMsgStatus[] $VALUES;
        public static final ThreadAnchorRootMsgStatus DELETE;
        public static final ThreadAnchorRootMsgStatus RECALLED;
        public final int value;

        public static EnumEntries<ThreadAnchorRootMsgStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ThreadAnchorRootMsgStatus[] values() {
            return (ThreadAnchorRootMsgStatus[]) $VALUES.clone();
        }

        static {
            ThreadAnchorRootMsgStatus threadAnchorRootMsgStatus = new ThreadAnchorRootMsgStatus("DELETE", 0, 1);
            DELETE = threadAnchorRootMsgStatus;
            ThreadAnchorRootMsgStatus threadAnchorRootMsgStatus2 = new ThreadAnchorRootMsgStatus("RECALLED", 1, 2);
            RECALLED = threadAnchorRootMsgStatus2;
            ThreadAnchorRootMsgStatus[] threadAnchorRootMsgStatusArr = {threadAnchorRootMsgStatus, threadAnchorRootMsgStatus2};
            $VALUES = threadAnchorRootMsgStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(threadAnchorRootMsgStatusArr);
        }

        public static ThreadAnchorRootMsgStatus valueOf(String str) {
            return (ThreadAnchorRootMsgStatus) Enum.valueOf(ThreadAnchorRootMsgStatus.class, str);
        }

        public ThreadAnchorRootMsgStatus(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final boolean LIZ() {
        Message message;
        Long l = this.LJFF;
        long lastMessageCreateTime = this.LIZJ.getLastMessageCreateTime();
        if ((l != null && l.longValue() == lastMessageCreateTime) || ((this.LJI && this.LIZIZ == null) || (((message = this.LIZIZ) != null && message.isDeleted()) || this.LIZJ.getThreadImportantUnreadBadgeCount() <= 0 || this.LJII == ThreadAnchorRootMsgStatus.DELETE.getValue()))) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadAnchorData(msgId=");
        sb.append(this.LIZ);
        sb.append(", unreadCount=");
        sb.append(this.LJ);
        sb.append(", unreadDemoteTime=");
        sb.append(this.LIZLLL);
        sb.append(", consumeTimeStamp=");
        sb.append(this.LJFF);
        sb.append(", rootMessageUnavailable=");
        sb.append(this.LJI);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(", messageStatus = ");
        sb.append(this.LJII);
        sb.append("threadInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_ANCHOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markRootMessageUnavailable msgId: ");
        sb.append(this.LIZ);
        sb.append(", reason = ");
        sb.append(reason);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.LJI = true;
    }

    public ThreadAnchorData(long j, Message message, Conversation threadInfo, Long l, Integer num) {
        Intrinsics.checkNotNullParameter(threadInfo, "threadInfo");
        this.LIZ = j;
        this.LIZIZ = message;
        this.LIZJ = threadInfo;
        this.LIZLLL = l;
        this.LJ = num;
    }
}
