package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public enum NLEHttpType {
    HTTP_GET(0),
    HTTP_POST(1);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEHttpType swigToEnum(int i) {
        NLEHttpType[] nLEHttpTypeArr = (NLEHttpType[]) NLEHttpType.class.getEnumConstants();
        if (i < nLEHttpTypeArr.length && i >= 0) {
            NLEHttpType nLEHttpType = nLEHttpTypeArr[i];
            if (nLEHttpType.swigValue == i) {
                return nLEHttpType;
            }
        }
        for (NLEHttpType nLEHttpType2 : nLEHttpTypeArr) {
            if (nLEHttpType2.swigValue == i) {
                return nLEHttpType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEHttpType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEHttpType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEHttpType(NLEHttpType nLEHttpType) {
        int i = nLEHttpType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEHttpType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
