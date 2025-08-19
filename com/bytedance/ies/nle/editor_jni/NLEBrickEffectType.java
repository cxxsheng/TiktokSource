package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum NLEBrickEffectType {
    BrickAnimator,
    BrickBackground,
    BrickBlendShape,
    BrickMainBody,
    BrickMainLight;

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEBrickEffectType swigToEnum(int i) {
        NLEBrickEffectType[] nLEBrickEffectTypeArr = (NLEBrickEffectType[]) NLEBrickEffectType.class.getEnumConstants();
        if (i < nLEBrickEffectTypeArr.length && i >= 0) {
            NLEBrickEffectType nLEBrickEffectType = nLEBrickEffectTypeArr[i];
            if (nLEBrickEffectType.swigValue == i) {
                return nLEBrickEffectType;
            }
        }
        for (NLEBrickEffectType nLEBrickEffectType2 : nLEBrickEffectTypeArr) {
            if (nLEBrickEffectType2.swigValue == i) {
                return nLEBrickEffectType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEBrickEffectType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEBrickEffectType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEBrickEffectType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEBrickEffectType(NLEBrickEffectType nLEBrickEffectType) {
        int i = nLEBrickEffectType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
