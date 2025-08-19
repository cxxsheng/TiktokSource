package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum NLEBrushStickerUpdateMode {
    UPDATE_SYNC_MODE(0),
    UPDATE_ASYNC_MODE,
    UPDATE_ASYNC_HIGH_PRIORITY_MODE,
    UPDATE_DIRECT_MODE;

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEBrushStickerUpdateMode swigToEnum(int i) {
        NLEBrushStickerUpdateMode[] nLEBrushStickerUpdateModeArr = (NLEBrushStickerUpdateMode[]) NLEBrushStickerUpdateMode.class.getEnumConstants();
        if (i < nLEBrushStickerUpdateModeArr.length && i >= 0) {
            NLEBrushStickerUpdateMode nLEBrushStickerUpdateMode = nLEBrushStickerUpdateModeArr[i];
            if (nLEBrushStickerUpdateMode.swigValue == i) {
                return nLEBrushStickerUpdateMode;
            }
        }
        for (NLEBrushStickerUpdateMode nLEBrushStickerUpdateMode2 : nLEBrushStickerUpdateModeArr) {
            if (nLEBrushStickerUpdateMode2.swigValue == i) {
                return nLEBrushStickerUpdateMode2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEBrushStickerUpdateMode.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEBrushStickerUpdateMode() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEBrushStickerUpdateMode(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEBrushStickerUpdateMode(NLEBrushStickerUpdateMode nLEBrushStickerUpdateMode) {
        int i = nLEBrushStickerUpdateMode.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
