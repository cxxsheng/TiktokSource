package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NLESegmentMVResolution {
    RES_720P(0),
    RES_1080P(1),
    RES_CUSTOM(2);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLESegmentMVResolution swigToEnum(int i) {
        NLESegmentMVResolution[] nLESegmentMVResolutionArr = (NLESegmentMVResolution[]) NLESegmentMVResolution.class.getEnumConstants();
        if (i < nLESegmentMVResolutionArr.length && i >= 0) {
            NLESegmentMVResolution nLESegmentMVResolution = nLESegmentMVResolutionArr[i];
            if (nLESegmentMVResolution.swigValue == i) {
                return nLESegmentMVResolution;
            }
        }
        for (NLESegmentMVResolution nLESegmentMVResolution2 : nLESegmentMVResolutionArr) {
            if (nLESegmentMVResolution2.swigValue == i) {
                return nLESegmentMVResolution2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLESegmentMVResolution.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLESegmentMVResolution() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLESegmentMVResolution(NLESegmentMVResolution nLESegmentMVResolution) {
        int i = nLESegmentMVResolution.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLESegmentMVResolution(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
