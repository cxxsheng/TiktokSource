package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum NLECurveSpeedType {
    Normal(0),
    ActionBeam(1);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLECurveSpeedType swigToEnum(int i) {
        NLECurveSpeedType[] nLECurveSpeedTypeArr = (NLECurveSpeedType[]) NLECurveSpeedType.class.getEnumConstants();
        if (i < nLECurveSpeedTypeArr.length && i >= 0) {
            NLECurveSpeedType nLECurveSpeedType = nLECurveSpeedTypeArr[i];
            if (nLECurveSpeedType.swigValue == i) {
                return nLECurveSpeedType;
            }
        }
        for (NLECurveSpeedType nLECurveSpeedType2 : nLECurveSpeedTypeArr) {
            if (nLECurveSpeedType2.swigValue == i) {
                return nLECurveSpeedType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLECurveSpeedType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLECurveSpeedType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLECurveSpeedType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLECurveSpeedType(NLECurveSpeedType nLECurveSpeedType) {
        int i = nLECurveSpeedType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
