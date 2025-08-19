package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum NLEEventTraceType {
    DURATION(0),
    TIMESTAMP(1),
    CUSTOM_INT(2),
    CUSTOM_DOUBLE(3),
    CUSTOM_STRING(4);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEEventTraceType swigToEnum(int i) {
        NLEEventTraceType[] nLEEventTraceTypeArr = (NLEEventTraceType[]) NLEEventTraceType.class.getEnumConstants();
        if (i < nLEEventTraceTypeArr.length && i >= 0) {
            NLEEventTraceType nLEEventTraceType = nLEEventTraceTypeArr[i];
            if (nLEEventTraceType.swigValue == i) {
                return nLEEventTraceType;
            }
        }
        for (NLEEventTraceType nLEEventTraceType2 : nLEEventTraceTypeArr) {
            if (nLEEventTraceType2.swigValue == i) {
                return nLEEventTraceType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEEventTraceType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEEventTraceType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEEventTraceType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEEventTraceType(NLEEventTraceType nLEEventTraceType) {
        int i = nLEEventTraceType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
