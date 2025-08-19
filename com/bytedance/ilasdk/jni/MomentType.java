package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum MomentType {
    MomentTypeDefault(0),
    MomentTypeTagVidaWeight(4),
    MomentTypeAddrStory(5),
    MomentTypeAddrStoryOneDay(6),
    MomentTypeAddrStoryDiffDay(7),
    MomentTypeAddrStoryTravel(8),
    MomentTypePastYearMemory(9);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static MomentType swigToEnum(int i) {
        MomentType[] momentTypeArr = (MomentType[]) MomentType.class.getEnumConstants();
        if (i < momentTypeArr.length && i >= 0) {
            MomentType momentType = momentTypeArr[i];
            if (momentType.swigValue == i) {
                return momentType;
            }
        }
        for (MomentType momentType2 : momentTypeArr) {
            if (momentType2.swigValue == i) {
                return momentType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(MomentType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    MomentType() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    MomentType(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    MomentType(MomentType momentType) {
        int i = momentType.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
