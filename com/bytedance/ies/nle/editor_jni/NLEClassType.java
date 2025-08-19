package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NLEClassType {
    NONE(0),
    VIDEO(2),
    AUDIO(3),
    IMAGE(4),
    TRANSITION(5),
    EFFECT(6),
    FILTER(7),
    INFO_STICKER(8),
    IMAGE_STICKER(9),
    TEXT_STICKER(10),
    SUBTITLE_STICKER(11),
    EMOJI_STICKER(12),
    TIME_EFFECT(13),
    TEXT_TEMPLATE(14),
    VIDEO_ANIMATION(15),
    MASK(16),
    CHROMA(17),
    MV(18);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEClassType swigToEnum(int i) {
        NLEClassType[] nLEClassTypeArr = (NLEClassType[]) NLEClassType.class.getEnumConstants();
        if (i < nLEClassTypeArr.length && i >= 0) {
            NLEClassType nLEClassType = nLEClassTypeArr[i];
            if (nLEClassType.swigValue == i) {
                return nLEClassType;
            }
        }
        for (NLEClassType nLEClassType2 : nLEClassTypeArr) {
            if (nLEClassType2.swigValue == i) {
                return nLEClassType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEClassType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEClassType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEClassType(NLEClassType nLEClassType) {
        int i = nLEClassType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEClassType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
