package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum AggregateType {
    kTime(1),
    kLocation(2),
    kTag(3);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static AggregateType swigToEnum(int i) {
        AggregateType[] aggregateTypeArr = (AggregateType[]) AggregateType.class.getEnumConstants();
        if (i < aggregateTypeArr.length && i >= 0) {
            AggregateType aggregateType = aggregateTypeArr[i];
            if (aggregateType.swigValue == i) {
                return aggregateType;
            }
        }
        for (AggregateType aggregateType2 : aggregateTypeArr) {
            if (aggregateType2.swigValue == i) {
                return aggregateType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(AggregateType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    AggregateType() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    AggregateType(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    AggregateType(AggregateType aggregateType) {
        int i = aggregateType.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
