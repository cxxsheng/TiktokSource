package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public enum NLEHSLColorType {
    UNKNOWN(0),
    RED(1),
    ORANGE(2),
    YELLOW(3),
    GREEN(4),
    CYAN(5),
    BLUE(6),
    PURPLE(7),
    MAGENTA(8);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEHSLColorType swigToEnum(int i) {
        NLEHSLColorType[] nLEHSLColorTypeArr = (NLEHSLColorType[]) NLEHSLColorType.class.getEnumConstants();
        if (i < nLEHSLColorTypeArr.length && i >= 0) {
            NLEHSLColorType nLEHSLColorType = nLEHSLColorTypeArr[i];
            if (nLEHSLColorType.swigValue == i) {
                return nLEHSLColorType;
            }
        }
        for (NLEHSLColorType nLEHSLColorType2 : nLEHSLColorTypeArr) {
            if (nLEHSLColorType2.swigValue == i) {
                return nLEHSLColorType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEHSLColorType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEHSLColorType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEHSLColorType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEHSLColorType(NLEHSLColorType nLEHSLColorType) {
        int i = nLEHSLColorType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
