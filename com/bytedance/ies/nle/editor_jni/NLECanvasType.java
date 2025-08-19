package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NLECanvasType {
    COLOR(0),
    IMAGE(1),
    VIDEO_FRAME(2),
    GRADIENT_COLOR(3);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLECanvasType swigToEnum(int i) {
        NLECanvasType[] nLECanvasTypeArr = (NLECanvasType[]) NLECanvasType.class.getEnumConstants();
        if (i < nLECanvasTypeArr.length && i >= 0) {
            NLECanvasType nLECanvasType = nLECanvasTypeArr[i];
            if (nLECanvasType.swigValue == i) {
                return nLECanvasType;
            }
        }
        for (NLECanvasType nLECanvasType2 : nLECanvasTypeArr) {
            if (nLECanvasType2.swigValue == i) {
                return nLECanvasType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLECanvasType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLECanvasType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLECanvasType(NLECanvasType nLECanvasType) {
        int i = nLECanvasType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLECanvasType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
