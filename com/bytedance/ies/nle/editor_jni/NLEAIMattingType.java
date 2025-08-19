package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public enum NLEAIMattingType {
    TYPE_OPEN(1),
    TYPE_AI(2),
    TYPE_CUSTOM(4),
    TYPE_HEAD(8),
    TYPE_INTERACTIVE(16),
    TYPE_TAG(32),
    MATTING_TYPE_PORTRAIT(64),
    MATTING_TYPE_FACE(128),
    MATTING_TYPE_SCRIPT_SALIENCY(256);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEAIMattingType swigToEnum(int i) {
        NLEAIMattingType[] nLEAIMattingTypeArr = (NLEAIMattingType[]) NLEAIMattingType.class.getEnumConstants();
        if (i < nLEAIMattingTypeArr.length && i >= 0) {
            NLEAIMattingType nLEAIMattingType = nLEAIMattingTypeArr[i];
            if (nLEAIMattingType.swigValue == i) {
                return nLEAIMattingType;
            }
        }
        for (NLEAIMattingType nLEAIMattingType2 : nLEAIMattingTypeArr) {
            if (nLEAIMattingType2.swigValue == i) {
                return nLEAIMattingType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEAIMattingType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEAIMattingType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEAIMattingType(NLEAIMattingType nLEAIMattingType) {
        int i = nLEAIMattingType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEAIMattingType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
