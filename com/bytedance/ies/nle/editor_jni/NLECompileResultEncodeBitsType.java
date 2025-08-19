package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum NLECompileResultEncodeBitsType {
    NLECompileResultEncodeBitsTypeNormal(0),
    NLECompileResultEncodeBitsType10Bit(1),
    NLECompileResultEncodeBitsType12Bit(2);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLECompileResultEncodeBitsType swigToEnum(int i) {
        NLECompileResultEncodeBitsType[] nLECompileResultEncodeBitsTypeArr = (NLECompileResultEncodeBitsType[]) NLECompileResultEncodeBitsType.class.getEnumConstants();
        if (i < nLECompileResultEncodeBitsTypeArr.length && i >= 0) {
            NLECompileResultEncodeBitsType nLECompileResultEncodeBitsType = nLECompileResultEncodeBitsTypeArr[i];
            if (nLECompileResultEncodeBitsType.swigValue == i) {
                return nLECompileResultEncodeBitsType;
            }
        }
        for (NLECompileResultEncodeBitsType nLECompileResultEncodeBitsType2 : nLECompileResultEncodeBitsTypeArr) {
            if (nLECompileResultEncodeBitsType2.swigValue == i) {
                return nLECompileResultEncodeBitsType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLECompileResultEncodeBitsType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLECompileResultEncodeBitsType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLECompileResultEncodeBitsType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLECompileResultEncodeBitsType(NLECompileResultEncodeBitsType nLECompileResultEncodeBitsType) {
        int i = nLECompileResultEncodeBitsType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
