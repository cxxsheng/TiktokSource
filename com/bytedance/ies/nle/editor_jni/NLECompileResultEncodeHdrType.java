package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum NLECompileResultEncodeHdrType {
    NLECompileResultEncodeHdrTypeNormal(0),
    NLECompileResultEncodeHdrTypeHLG(1),
    NLECompileResultEncodeHdrTypePQ(2);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLECompileResultEncodeHdrType swigToEnum(int i) {
        NLECompileResultEncodeHdrType[] nLECompileResultEncodeHdrTypeArr = (NLECompileResultEncodeHdrType[]) NLECompileResultEncodeHdrType.class.getEnumConstants();
        if (i < nLECompileResultEncodeHdrTypeArr.length && i >= 0) {
            NLECompileResultEncodeHdrType nLECompileResultEncodeHdrType = nLECompileResultEncodeHdrTypeArr[i];
            if (nLECompileResultEncodeHdrType.swigValue == i) {
                return nLECompileResultEncodeHdrType;
            }
        }
        for (NLECompileResultEncodeHdrType nLECompileResultEncodeHdrType2 : nLECompileResultEncodeHdrTypeArr) {
            if (nLECompileResultEncodeHdrType2.swigValue == i) {
                return nLECompileResultEncodeHdrType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLECompileResultEncodeHdrType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLECompileResultEncodeHdrType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLECompileResultEncodeHdrType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLECompileResultEncodeHdrType(NLECompileResultEncodeHdrType nLECompileResultEncodeHdrType) {
        int i = nLECompileResultEncodeHdrType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
