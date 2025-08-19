package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum NLEShapeOutLineType {
    NONE(-1),
    SOLID_LINE(0),
    BROKEN_LINE(1),
    DOTTED_LINE(2);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEShapeOutLineType swigToEnum(int i) {
        NLEShapeOutLineType[] nLEShapeOutLineTypeArr = (NLEShapeOutLineType[]) NLEShapeOutLineType.class.getEnumConstants();
        if (i < nLEShapeOutLineTypeArr.length && i >= 0) {
            NLEShapeOutLineType nLEShapeOutLineType = nLEShapeOutLineTypeArr[i];
            if (nLEShapeOutLineType.swigValue == i) {
                return nLEShapeOutLineType;
            }
        }
        for (NLEShapeOutLineType nLEShapeOutLineType2 : nLEShapeOutLineTypeArr) {
            if (nLEShapeOutLineType2.swigValue == i) {
                return nLEShapeOutLineType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEShapeOutLineType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEShapeOutLineType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEShapeOutLineType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEShapeOutLineType(NLEShapeOutLineType nLEShapeOutLineType) {
        int i = nLEShapeOutLineType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
