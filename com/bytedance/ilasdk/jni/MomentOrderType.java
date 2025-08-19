package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum MomentOrderType {
    MomentOrderTypeDefault(0),
    MomentOrderTypeASC(1),
    MomentOrderTypeVIDA(2);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static MomentOrderType swigToEnum(int i) {
        MomentOrderType[] momentOrderTypeArr = (MomentOrderType[]) MomentOrderType.class.getEnumConstants();
        if (i < momentOrderTypeArr.length && i >= 0) {
            MomentOrderType momentOrderType = momentOrderTypeArr[i];
            if (momentOrderType.swigValue == i) {
                return momentOrderType;
            }
        }
        for (MomentOrderType momentOrderType2 : momentOrderTypeArr) {
            if (momentOrderType2.swigValue == i) {
                return momentOrderType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(MomentOrderType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    MomentOrderType() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    MomentOrderType(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    MomentOrderType(MomentOrderType momentOrderType) {
        int i = momentOrderType.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
