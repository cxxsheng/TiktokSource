package com.ss.android.ugc.aweme.commerce.mall.homepage.bubble;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MallBubbleGlobalRecord {
    public String lastShowMsgId;
    public int lastShowMsgSubType;
    public long lastShowMsgTime;
    public int lastShowMsgType;
    public long lastTriggerSuccessTime;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.lastTriggerSuccessTime), this.lastShowMsgId, Integer.valueOf(this.lastShowMsgType), Integer.valueOf(this.lastShowMsgSubType), Long.valueOf(this.lastShowMsgTime)};
    }

    public final MallBubbleGlobalRecord copy(long j, String lastShowMsgId, int i, int i2, long j2) {
        Intrinsics.checkNotNullParameter(lastShowMsgId, "lastShowMsgId");
        return new MallBubbleGlobalRecord(j, lastShowMsgId, i, i2, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MallBubbleGlobalRecord) {
            return CheckNpe.checkEqual(((MallBubbleGlobalRecord) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MallBubbleGlobalRecord:%s,%s,%s,%s,%s", getObjects());
    }

    public final String getLastShowMsgId() {
        return this.lastShowMsgId;
    }

    public final int getLastShowMsgSubType() {
        return this.lastShowMsgSubType;
    }

    public final long getLastShowMsgTime() {
        return this.lastShowMsgTime;
    }

    public final int getLastShowMsgType() {
        return this.lastShowMsgType;
    }

    public final long getLastTriggerSuccessTime() {
        return this.lastTriggerSuccessTime;
    }

    public MallBubbleGlobalRecord() {
        this(0L, "", 0, 0, 0L);
    }

    public final void setLastShowMsgSubType(int i) {
        this.lastShowMsgSubType = i;
    }

    public final void setLastShowMsgTime(long j) {
        this.lastShowMsgTime = j;
    }

    public final void setLastShowMsgType(int i) {
        this.lastShowMsgType = i;
    }

    public final void setLastTriggerSuccessTime(long j) {
        this.lastTriggerSuccessTime = j;
    }

    public final void setLastShowMsgId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastShowMsgId = str;
    }

    public MallBubbleGlobalRecord(long j, String lastShowMsgId, int i, int i2, long j2) {
        Intrinsics.checkNotNullParameter(lastShowMsgId, "lastShowMsgId");
        this.lastTriggerSuccessTime = j;
        this.lastShowMsgId = lastShowMsgId;
        this.lastShowMsgType = i;
        this.lastShowMsgSubType = i2;
        this.lastShowMsgTime = j2;
    }
}
