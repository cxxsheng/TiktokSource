package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum NLEShapeType {
    NONE(-1),
    CONTOUR_RECT(0),
    CONTOUR_ELLIPSE(1),
    CONTOUR_STAR(2),
    CONTOUR_POLYGON(3),
    CUSTOM_CONTOUR_POLYGON(4),
    LINE(5),
    ARROW(6);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEShapeType swigToEnum(int i) {
        NLEShapeType[] nLEShapeTypeArr = (NLEShapeType[]) NLEShapeType.class.getEnumConstants();
        if (i < nLEShapeTypeArr.length && i >= 0) {
            NLEShapeType nLEShapeType = nLEShapeTypeArr[i];
            if (nLEShapeType.swigValue == i) {
                return nLEShapeType;
            }
        }
        for (NLEShapeType nLEShapeType2 : nLEShapeTypeArr) {
            if (nLEShapeType2.swigValue == i) {
                return nLEShapeType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEShapeType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEShapeType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEShapeType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEShapeType(NLEShapeType nLEShapeType) {
        int i = nLEShapeType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
