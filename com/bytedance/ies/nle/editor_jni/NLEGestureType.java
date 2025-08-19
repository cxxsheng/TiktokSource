package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes16.dex */
public enum NLEGestureType {
    Unknown,
    Tap,
    Pan,
    Rotate,
    Scale,
    LongPress;

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEGestureType swigToEnum(int i) {
        NLEGestureType[] nLEGestureTypeArr = (NLEGestureType[]) NLEGestureType.class.getEnumConstants();
        if (i < nLEGestureTypeArr.length && i >= 0) {
            NLEGestureType nLEGestureType = nLEGestureTypeArr[i];
            if (nLEGestureType.swigValue == i) {
                return nLEGestureType;
            }
        }
        for (NLEGestureType nLEGestureType2 : nLEGestureTypeArr) {
            if (nLEGestureType2.swigValue == i) {
                return nLEGestureType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEGestureType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEGestureType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEGestureType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEGestureType(NLEGestureType nLEGestureType) {
        int i = nLEGestureType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
