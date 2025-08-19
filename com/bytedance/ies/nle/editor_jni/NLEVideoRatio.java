package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum NLEVideoRatio {
    VIDEO_OUT_RATIO_1_1,
    VIDEO_OUT_RATIO_4_3,
    VIDEO_OUT_RATIO_3_4,
    VIDEO_OUT_RATIO_16_9,
    VIDEO_OUT_RATIO_9_16,
    VIDEO_OUT_RATIO_ORIGINAL;

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEVideoRatio swigToEnum(int i) {
        NLEVideoRatio[] nLEVideoRatioArr = (NLEVideoRatio[]) NLEVideoRatio.class.getEnumConstants();
        if (i < nLEVideoRatioArr.length && i >= 0) {
            NLEVideoRatio nLEVideoRatio = nLEVideoRatioArr[i];
            if (nLEVideoRatio.swigValue == i) {
                return nLEVideoRatio;
            }
        }
        for (NLEVideoRatio nLEVideoRatio2 : nLEVideoRatioArr) {
            if (nLEVideoRatio2.swigValue == i) {
                return nLEVideoRatio2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEVideoRatio.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEVideoRatio() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEVideoRatio(NLEVideoRatio nLEVideoRatio) {
        int i = nLEVideoRatio.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEVideoRatio(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
