package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum NLEGradientMode {
    NONE(-1),
    CHARACTER(0),
    ALL(1);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEGradientMode swigToEnum(int i) {
        NLEGradientMode[] nLEGradientModeArr = (NLEGradientMode[]) NLEGradientMode.class.getEnumConstants();
        if (i < nLEGradientModeArr.length && i >= 0) {
            NLEGradientMode nLEGradientMode = nLEGradientModeArr[i];
            if (nLEGradientMode.swigValue == i) {
                return nLEGradientMode;
            }
        }
        for (NLEGradientMode nLEGradientMode2 : nLEGradientModeArr) {
            if (nLEGradientMode2.swigValue == i) {
                return nLEGradientMode2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEGradientMode.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEGradientMode() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEGradientMode(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEGradientMode(NLEGradientMode nLEGradientMode) {
        int i = nLEGradientMode.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
