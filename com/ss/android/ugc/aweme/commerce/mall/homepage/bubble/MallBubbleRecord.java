package com.ss.android.ugc.aweme.commerce.mall.homepage.bubble;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MallBubbleRecord {
    public Map<String, Integer> dailyShowedTimes;
    public String lastShowMsgId;
    public long lastShowTimeStamp;
    public final int msgSubType;
    public final int msgType;
    public int todayShowCount;
    public int totalShowCount;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.msgType), Integer.valueOf(this.msgSubType), this.lastShowMsgId, Long.valueOf(this.lastShowTimeStamp), Integer.valueOf(this.todayShowCount), Integer.valueOf(this.totalShowCount), this.dailyShowedTimes};
    }

    public final MallBubbleRecord copy(int i, int i2, String lastShowMsgId, long j, int i3, int i4, Map<String, Integer> dailyShowedTimes) {
        Intrinsics.checkNotNullParameter(lastShowMsgId, "lastShowMsgId");
        Intrinsics.checkNotNullParameter(dailyShowedTimes, "dailyShowedTimes");
        return new MallBubbleRecord(i, i2, lastShowMsgId, j, i3, i4, dailyShowedTimes);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MallBubbleRecord) {
            return CheckNpe.checkEqual(((MallBubbleRecord) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MallBubbleRecord:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final Map<String, Integer> getDailyShowedTimes() {
        return this.dailyShowedTimes;
    }

    public final String getLastShowMsgId() {
        return this.lastShowMsgId;
    }

    public final long getLastShowTimeStamp() {
        return this.lastShowTimeStamp;
    }

    public final int getMsgSubType() {
        return this.msgSubType;
    }

    public final int getMsgType() {
        return this.msgType;
    }

    public final int getTodayShowCount() {
        return this.todayShowCount;
    }

    public final int getTotalShowCount() {
        return this.totalShowCount;
    }

    public final void setLastShowTimeStamp(long j) {
        this.lastShowTimeStamp = j;
    }

    public final void setTodayShowCount(int i) {
        this.todayShowCount = i;
    }

    public final void setTotalShowCount(int i) {
        this.totalShowCount = i;
    }

    public final void setDailyShowedTimes(Map<String, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.dailyShowedTimes = map;
    }

    public final void setLastShowMsgId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastShowMsgId = str;
    }

    public MallBubbleRecord(int i, int i2, String lastShowMsgId, long j, int i3, int i4, Map<String, Integer> dailyShowedTimes) {
        Intrinsics.checkNotNullParameter(lastShowMsgId, "lastShowMsgId");
        Intrinsics.checkNotNullParameter(dailyShowedTimes, "dailyShowedTimes");
        this.msgType = i;
        this.msgSubType = i2;
        this.lastShowMsgId = lastShowMsgId;
        this.lastShowTimeStamp = j;
        this.todayShowCount = i3;
        this.totalShowCount = i4;
        this.dailyShowedTimes = dailyShowedTimes;
    }
}
