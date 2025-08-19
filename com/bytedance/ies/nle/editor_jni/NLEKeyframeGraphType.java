package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum NLEKeyframeGraphType {
    LINEAR(0),
    BEZIER(1);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEKeyframeGraphType swigToEnum(int i) {
        NLEKeyframeGraphType[] nLEKeyframeGraphTypeArr = (NLEKeyframeGraphType[]) NLEKeyframeGraphType.class.getEnumConstants();
        if (i < nLEKeyframeGraphTypeArr.length && i >= 0) {
            NLEKeyframeGraphType nLEKeyframeGraphType = nLEKeyframeGraphTypeArr[i];
            if (nLEKeyframeGraphType.swigValue == i) {
                return nLEKeyframeGraphType;
            }
        }
        for (NLEKeyframeGraphType nLEKeyframeGraphType2 : nLEKeyframeGraphTypeArr) {
            if (nLEKeyframeGraphType2.swigValue == i) {
                return nLEKeyframeGraphType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEKeyframeGraphType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEKeyframeGraphType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEKeyframeGraphType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEKeyframeGraphType(NLEKeyframeGraphType nLEKeyframeGraphType) {
        int i = nLEKeyframeGraphType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
