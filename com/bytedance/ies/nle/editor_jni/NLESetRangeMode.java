package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum NLESetRangeMode {
    EDITOR_TIMERANGE_FLAG_BEFORE_SPEED(0),
    EDITOR_TIMERANGE_FLAG_AFTER_SPEED(1);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLESetRangeMode swigToEnum(int i) {
        NLESetRangeMode[] nLESetRangeModeArr = (NLESetRangeMode[]) NLESetRangeMode.class.getEnumConstants();
        if (i < nLESetRangeModeArr.length && i >= 0) {
            NLESetRangeMode nLESetRangeMode = nLESetRangeModeArr[i];
            if (nLESetRangeMode.swigValue == i) {
                return nLESetRangeMode;
            }
        }
        for (NLESetRangeMode nLESetRangeMode2 : nLESetRangeModeArr) {
            if (nLESetRangeMode2.swigValue == i) {
                return nLESetRangeMode2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLESetRangeMode.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLESetRangeMode() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLESetRangeMode(NLESetRangeMode nLESetRangeMode) {
        int i = nLESetRangeMode.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLESetRangeMode(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
