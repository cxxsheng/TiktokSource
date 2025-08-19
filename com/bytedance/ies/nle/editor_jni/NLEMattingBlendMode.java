package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum NLEMattingBlendMode {
    NLEMattingBlendModeNormal(0),
    NLEMattingBlendModePreview(1),
    NLEMattingBlendModeNormalWithBackgroud(2);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEMattingBlendMode swigToEnum(int i) {
        NLEMattingBlendMode[] nLEMattingBlendModeArr = (NLEMattingBlendMode[]) NLEMattingBlendMode.class.getEnumConstants();
        if (i < nLEMattingBlendModeArr.length && i >= 0) {
            NLEMattingBlendMode nLEMattingBlendMode = nLEMattingBlendModeArr[i];
            if (nLEMattingBlendMode.swigValue == i) {
                return nLEMattingBlendMode;
            }
        }
        for (NLEMattingBlendMode nLEMattingBlendMode2 : nLEMattingBlendModeArr) {
            if (nLEMattingBlendMode2.swigValue == i) {
                return nLEMattingBlendMode2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEMattingBlendMode.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEMattingBlendMode() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEMattingBlendMode(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEMattingBlendMode(NLEMattingBlendMode nLEMattingBlendMode) {
        int i = nLEMattingBlendMode.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
