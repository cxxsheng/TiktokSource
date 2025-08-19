package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum NLEAutoFillAlgType {
    UM(0),
    COVE(1),
    UMHighPerformance(2);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEAutoFillAlgType swigToEnum(int i) {
        NLEAutoFillAlgType[] nLEAutoFillAlgTypeArr = (NLEAutoFillAlgType[]) NLEAutoFillAlgType.class.getEnumConstants();
        if (i < nLEAutoFillAlgTypeArr.length && i >= 0) {
            NLEAutoFillAlgType nLEAutoFillAlgType = nLEAutoFillAlgTypeArr[i];
            if (nLEAutoFillAlgType.swigValue == i) {
                return nLEAutoFillAlgType;
            }
        }
        for (NLEAutoFillAlgType nLEAutoFillAlgType2 : nLEAutoFillAlgTypeArr) {
            if (nLEAutoFillAlgType2.swigValue == i) {
                return nLEAutoFillAlgType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEAutoFillAlgType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEAutoFillAlgType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEAutoFillAlgType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEAutoFillAlgType(NLEAutoFillAlgType nLEAutoFillAlgType) {
        int i = nLEAutoFillAlgType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
