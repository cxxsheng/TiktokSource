package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum NLEMediaTransType {
    NONE(0),
    PATH(1),
    ZOOM(2);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEMediaTransType swigToEnum(int i) {
        NLEMediaTransType[] nLEMediaTransTypeArr = (NLEMediaTransType[]) NLEMediaTransType.class.getEnumConstants();
        if (i < nLEMediaTransTypeArr.length && i >= 0) {
            NLEMediaTransType nLEMediaTransType = nLEMediaTransTypeArr[i];
            if (nLEMediaTransType.swigValue == i) {
                return nLEMediaTransType;
            }
        }
        for (NLEMediaTransType nLEMediaTransType2 : nLEMediaTransTypeArr) {
            if (nLEMediaTransType2.swigValue == i) {
                return nLEMediaTransType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEMediaTransType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEMediaTransType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEMediaTransType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEMediaTransType(NLEMediaTransType nLEMediaTransType) {
        int i = nLEMediaTransType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
