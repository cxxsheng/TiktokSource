package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NLENewEffectSegmentType {
    EFFECT_SEGMENT(1),
    TEXT_TEMPLATE_SEGMENT(2),
    INFO_STICKER_SEGMENT(3),
    PREFAB_STICKER_SEGMENT(4),
    VIDEO_ANIMATION_SEGMENT(5),
    STICKER_SEGMENT(6),
    COMPOSER_SEGMENT(7),
    SCRIPT_TEMPLATE(8),
    BRUSH(9);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLENewEffectSegmentType swigToEnum(int i) {
        NLENewEffectSegmentType[] nLENewEffectSegmentTypeArr = (NLENewEffectSegmentType[]) NLENewEffectSegmentType.class.getEnumConstants();
        if (i < nLENewEffectSegmentTypeArr.length && i >= 0) {
            NLENewEffectSegmentType nLENewEffectSegmentType = nLENewEffectSegmentTypeArr[i];
            if (nLENewEffectSegmentType.swigValue == i) {
                return nLENewEffectSegmentType;
            }
        }
        for (NLENewEffectSegmentType nLENewEffectSegmentType2 : nLENewEffectSegmentTypeArr) {
            if (nLENewEffectSegmentType2.swigValue == i) {
                return nLENewEffectSegmentType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLENewEffectSegmentType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLENewEffectSegmentType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLENewEffectSegmentType(NLENewEffectSegmentType nLENewEffectSegmentType) {
        int i = nLENewEffectSegmentType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLENewEffectSegmentType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
