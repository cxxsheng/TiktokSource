package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum TimeClusterType {
    kRecentDays(0),
    kYearsAgo(1),
    kSeason(2),
    kXXXXYearsXMonth(3),
    kFestival(4),
    kWeekend(5),
    kYeasAgoToday(6);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static TimeClusterType swigToEnum(int i) {
        TimeClusterType[] timeClusterTypeArr = (TimeClusterType[]) TimeClusterType.class.getEnumConstants();
        if (i < timeClusterTypeArr.length && i >= 0) {
            TimeClusterType timeClusterType = timeClusterTypeArr[i];
            if (timeClusterType.swigValue == i) {
                return timeClusterType;
            }
        }
        for (TimeClusterType timeClusterType2 : timeClusterTypeArr) {
            if (timeClusterType2.swigValue == i) {
                return timeClusterType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(TimeClusterType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    TimeClusterType() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    TimeClusterType(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    TimeClusterType(TimeClusterType timeClusterType) {
        int i = timeClusterType.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
