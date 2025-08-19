package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NLEVEOperationResType {
    UNKNOWN(-1),
    VIDEO(0),
    AUDIO,
    FILTER_NORMAL,
    FILTER_COMPOSER,
    FILTER_AMAZING,
    EFFECT_NORMAL(5),
    EFFECT_COMPOSER,
    EFFECT_AMAZING,
    EFFECT_TIME,
    STICKER_INFO,
    STICKER_IMAGE(10),
    STICKER_TEXT,
    STICKER_SUBTITLE,
    STICKER_EMOJI,
    STICKER_LAYER_STICKER,
    TRANSITION,
    MASK(16);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEVEOperationResType swigToEnum(int i) {
        NLEVEOperationResType[] nLEVEOperationResTypeArr = (NLEVEOperationResType[]) NLEVEOperationResType.class.getEnumConstants();
        if (i < nLEVEOperationResTypeArr.length && i >= 0) {
            NLEVEOperationResType nLEVEOperationResType = nLEVEOperationResTypeArr[i];
            if (nLEVEOperationResType.swigValue == i) {
                return nLEVEOperationResType;
            }
        }
        for (NLEVEOperationResType nLEVEOperationResType2 : nLEVEOperationResTypeArr) {
            if (nLEVEOperationResType2.swigValue == i) {
                return nLEVEOperationResType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEVEOperationResType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEVEOperationResType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEVEOperationResType(NLEVEOperationResType nLEVEOperationResType) {
        int i = nLEVEOperationResType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEVEOperationResType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
