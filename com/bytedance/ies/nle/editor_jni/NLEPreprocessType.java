package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NLEPreprocessType {
    AutoFillFrame(0),
    FrozenTime(1),
    AIGC(2),
    Matting(3),
    GamePlay(4),
    MediaReverse(5);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEPreprocessType swigToEnum(int i) {
        NLEPreprocessType[] nLEPreprocessTypeArr = (NLEPreprocessType[]) NLEPreprocessType.class.getEnumConstants();
        if (i < nLEPreprocessTypeArr.length && i >= 0) {
            NLEPreprocessType nLEPreprocessType = nLEPreprocessTypeArr[i];
            if (nLEPreprocessType.swigValue == i) {
                return nLEPreprocessType;
            }
        }
        for (NLEPreprocessType nLEPreprocessType2 : nLEPreprocessTypeArr) {
            if (nLEPreprocessType2.swigValue == i) {
                return nLEPreprocessType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEPreprocessType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEPreprocessType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEPreprocessType(NLEPreprocessType nLEPreprocessType) {
        int i = nLEPreprocessType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEPreprocessType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
