package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NLERotateDegree {
    ROTATE_NONE,
    ROTATE_90,
    ROTATE_180,
    ROTATE_270;

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLERotateDegree swigToEnum(int i) {
        NLERotateDegree[] nLERotateDegreeArr = (NLERotateDegree[]) NLERotateDegree.class.getEnumConstants();
        if (i < nLERotateDegreeArr.length && i >= 0) {
            NLERotateDegree nLERotateDegree = nLERotateDegreeArr[i];
            if (nLERotateDegree.swigValue == i) {
                return nLERotateDegree;
            }
        }
        for (NLERotateDegree nLERotateDegree2 : nLERotateDegreeArr) {
            if (nLERotateDegree2.swigValue == i) {
                return nLERotateDegree2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLERotateDegree.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLERotateDegree() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLERotateDegree(NLERotateDegree nLERotateDegree) {
        int i = nLERotateDegree.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLERotateDegree(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
