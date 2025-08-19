package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes11.dex */
public enum NLEPlayerPreviewMode {
    STRETCH(0),
    FIT(1),
    FILL(2);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEPlayerPreviewMode swigToEnum(int i) {
        NLEPlayerPreviewMode[] nLEPlayerPreviewModeArr = (NLEPlayerPreviewMode[]) NLEPlayerPreviewMode.class.getEnumConstants();
        if (i < nLEPlayerPreviewModeArr.length && i >= 0) {
            NLEPlayerPreviewMode nLEPlayerPreviewMode = nLEPlayerPreviewModeArr[i];
            if (nLEPlayerPreviewMode.swigValue == i) {
                return nLEPlayerPreviewMode;
            }
        }
        for (NLEPlayerPreviewMode nLEPlayerPreviewMode2 : nLEPlayerPreviewModeArr) {
            if (nLEPlayerPreviewMode2.swigValue == i) {
                return nLEPlayerPreviewMode2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEPlayerPreviewMode.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEPlayerPreviewMode() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEPlayerPreviewMode(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEPlayerPreviewMode(NLEPlayerPreviewMode nLEPlayerPreviewMode) {
        int i = nLEPlayerPreviewMode.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
