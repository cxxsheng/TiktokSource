package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum NLEImageResourceSpace {
    kResourceSpaceRetouch(0),
    kResourceSpaceD(1),
    kResourceSpaceT(2);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEImageResourceSpace swigToEnum(int i) {
        NLEImageResourceSpace[] nLEImageResourceSpaceArr = (NLEImageResourceSpace[]) NLEImageResourceSpace.class.getEnumConstants();
        if (i < nLEImageResourceSpaceArr.length && i >= 0) {
            NLEImageResourceSpace nLEImageResourceSpace = nLEImageResourceSpaceArr[i];
            if (nLEImageResourceSpace.swigValue == i) {
                return nLEImageResourceSpace;
            }
        }
        for (NLEImageResourceSpace nLEImageResourceSpace2 : nLEImageResourceSpaceArr) {
            if (nLEImageResourceSpace2.swigValue == i) {
                return nLEImageResourceSpace2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEImageResourceSpace.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEImageResourceSpace() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEImageResourceSpace(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEImageResourceSpace(NLEImageResourceSpace nLEImageResourceSpace) {
        int i = nLEImageResourceSpace.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
