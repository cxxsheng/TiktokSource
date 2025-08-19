package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NLETrackType {
    NONE(0),
    AUDIO(1),
    VIDEO(2),
    STICKER(3),
    EFFECT(4),
    FILTER(5),
    IMAGE(6),
    MV(7),
    EFFECT_STICKER(8),
    IMAGE_TEMPLATE_EFFECT(9),
    VIRTUAL(10),
    LAYER_STICKER;

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLETrackType swigToEnum(int i) {
        NLETrackType[] nLETrackTypeArr = (NLETrackType[]) NLETrackType.class.getEnumConstants();
        if (i < nLETrackTypeArr.length && i >= 0) {
            NLETrackType nLETrackType = nLETrackTypeArr[i];
            if (nLETrackType.swigValue == i) {
                return nLETrackType;
            }
        }
        for (NLETrackType nLETrackType2 : nLETrackTypeArr) {
            if (nLETrackType2.swigValue == i) {
                return nLETrackType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLETrackType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLETrackType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLETrackType(NLETrackType nLETrackType) {
        int i = nLETrackType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLETrackType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
