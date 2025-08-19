package com.ss.android.ugc.aweme.im.business.chat.feature.input.panel;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MsgReportEvent {
    public final String conversationId;
    public final String enterFrom;
    public final String enterType;
    public final List<Long> msgId;

    private Object[] getObjects() {
        return new Object[]{this.msgId, this.conversationId, this.enterFrom, this.enterType};
    }

    public final MsgReportEvent copy(List<Long> msgId, String conversationId, String enterFrom, String enterType) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        return new MsgReportEvent(msgId, conversationId, enterFrom, enterType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MsgReportEvent) {
            return CheckNpe.checkEqual(((MsgReportEvent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MsgReportEvent:%s,%s,%s,%s", getObjects());
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterType() {
        return this.enterType;
    }

    public final List<Long> getMsgId() {
        return this.msgId;
    }

    public MsgReportEvent(List<Long> msgId, String conversationId, String enterFrom, String enterType) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        this.msgId = msgId;
        this.conversationId = conversationId;
        this.enterFrom = enterFrom;
        this.enterType = enterType;
    }
}
