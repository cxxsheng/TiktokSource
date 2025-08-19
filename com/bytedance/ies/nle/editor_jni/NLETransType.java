package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum NLETransType {
    NLETransTypeRecord(0),
    NLETransTypeCopy(1),
    NLETransTypeMuxer(2),
    NLETransTypeEncode(3),
    NLETransTypeReuseEncodedFile(4);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLETransType swigToEnum(int i) {
        NLETransType[] nLETransTypeArr = (NLETransType[]) NLETransType.class.getEnumConstants();
        if (i < nLETransTypeArr.length && i >= 0) {
            NLETransType nLETransType = nLETransTypeArr[i];
            if (nLETransType.swigValue == i) {
                return nLETransType;
            }
        }
        for (NLETransType nLETransType2 : nLETransTypeArr) {
            if (nLETransType2.swigValue == i) {
                return nLETransType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLETransType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLETransType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLETransType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLETransType(NLETransType nLETransType) {
        int i = nLETransType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
