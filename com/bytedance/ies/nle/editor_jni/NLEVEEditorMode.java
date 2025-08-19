package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum NLEVEEditorMode {
    PREVIEW_COMPILE(0),
    PREVIEW_ONLY(1),
    COMPILE_ONLY(2),
    SNAPSHOT(3);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEVEEditorMode swigToEnum(int i) {
        NLEVEEditorMode[] nLEVEEditorModeArr = (NLEVEEditorMode[]) NLEVEEditorMode.class.getEnumConstants();
        if (i < nLEVEEditorModeArr.length && i >= 0) {
            NLEVEEditorMode nLEVEEditorMode = nLEVEEditorModeArr[i];
            if (nLEVEEditorMode.swigValue == i) {
                return nLEVEEditorMode;
            }
        }
        for (NLEVEEditorMode nLEVEEditorMode2 : nLEVEEditorModeArr) {
            if (nLEVEEditorMode2.swigValue == i) {
                return nLEVEEditorMode2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEVEEditorMode.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEVEEditorMode() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEVEEditorMode(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEVEEditorMode(NLEVEEditorMode nLEVEEditorMode) {
        int i = nLEVEEditorMode.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
