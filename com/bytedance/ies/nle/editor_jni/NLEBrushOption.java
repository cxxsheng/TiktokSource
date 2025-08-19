package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public enum NLEBrushOption {
    BrushNone(0),
    BrushBegin(1),
    BrushEnd(2),
    BrushUndo(3),
    BrushRedo(4),
    BrushClear(5),
    BrushSetParam(6),
    BrushSetResource(7),
    BrushTouchDown(8),
    BrushTouchPan(9),
    BrushTouchUp(10),
    BrushSavePng(11),
    BrushToSnapshot(12),
    BrushMultiUndo(13);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEBrushOption swigToEnum(int i) {
        NLEBrushOption[] nLEBrushOptionArr = (NLEBrushOption[]) NLEBrushOption.class.getEnumConstants();
        if (i < nLEBrushOptionArr.length && i >= 0) {
            NLEBrushOption nLEBrushOption = nLEBrushOptionArr[i];
            if (nLEBrushOption.swigValue == i) {
                return nLEBrushOption;
            }
        }
        for (NLEBrushOption nLEBrushOption2 : nLEBrushOptionArr) {
            if (nLEBrushOption2.swigValue == i) {
                return nLEBrushOption2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEBrushOption.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEBrushOption() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEBrushOption(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEBrushOption(NLEBrushOption nLEBrushOption) {
        int i = nLEBrushOption.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
