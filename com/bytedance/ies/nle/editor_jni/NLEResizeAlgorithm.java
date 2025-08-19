package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes11.dex */
public enum NLEResizeAlgorithm {
    RESIZE_ALGORITHM_BILINEAR(0),
    RESIZE_ALGORITHM_LANCZOS(215);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEResizeAlgorithm swigToEnum(int i) {
        NLEResizeAlgorithm[] nLEResizeAlgorithmArr = (NLEResizeAlgorithm[]) NLEResizeAlgorithm.class.getEnumConstants();
        if (i < nLEResizeAlgorithmArr.length && i >= 0) {
            NLEResizeAlgorithm nLEResizeAlgorithm = nLEResizeAlgorithmArr[i];
            if (nLEResizeAlgorithm.swigValue == i) {
                return nLEResizeAlgorithm;
            }
        }
        for (NLEResizeAlgorithm nLEResizeAlgorithm2 : nLEResizeAlgorithmArr) {
            if (nLEResizeAlgorithm2.swigValue == i) {
                return nLEResizeAlgorithm2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEResizeAlgorithm.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEResizeAlgorithm() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEResizeAlgorithm(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEResizeAlgorithm(NLEResizeAlgorithm nLEResizeAlgorithm) {
        int i = nLEResizeAlgorithm.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
