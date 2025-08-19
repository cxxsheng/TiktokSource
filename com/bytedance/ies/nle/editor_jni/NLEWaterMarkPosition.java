package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes49.dex */
public enum NLEWaterMarkPosition {
    TL_BR,
    BR,
    BL,
    TR,
    TL;

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEWaterMarkPosition swigToEnum(int i) {
        NLEWaterMarkPosition[] nLEWaterMarkPositionArr = (NLEWaterMarkPosition[]) NLEWaterMarkPosition.class.getEnumConstants();
        if (i < nLEWaterMarkPositionArr.length && i >= 0) {
            NLEWaterMarkPosition nLEWaterMarkPosition = nLEWaterMarkPositionArr[i];
            if (nLEWaterMarkPosition.swigValue == i) {
                return nLEWaterMarkPosition;
            }
        }
        for (NLEWaterMarkPosition nLEWaterMarkPosition2 : nLEWaterMarkPositionArr) {
            if (nLEWaterMarkPosition2.swigValue == i) {
                return nLEWaterMarkPosition2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEWaterMarkPosition.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEWaterMarkPosition() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEWaterMarkPosition(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEWaterMarkPosition(NLEWaterMarkPosition nLEWaterMarkPosition) {
        int i = nLEWaterMarkPosition.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
