package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum NLESlotsAlginRelation {
    UNCONNECTED(0),
    SUBSET(1),
    SUPERSET(2),
    INTERSECTION(3);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLESlotsAlginRelation swigToEnum(int i) {
        NLESlotsAlginRelation[] nLESlotsAlginRelationArr = (NLESlotsAlginRelation[]) NLESlotsAlginRelation.class.getEnumConstants();
        if (i < nLESlotsAlginRelationArr.length && i >= 0) {
            NLESlotsAlginRelation nLESlotsAlginRelation = nLESlotsAlginRelationArr[i];
            if (nLESlotsAlginRelation.swigValue == i) {
                return nLESlotsAlginRelation;
            }
        }
        for (NLESlotsAlginRelation nLESlotsAlginRelation2 : nLESlotsAlginRelationArr) {
            if (nLESlotsAlginRelation2.swigValue == i) {
                return nLESlotsAlginRelation2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLESlotsAlginRelation.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLESlotsAlginRelation() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLESlotsAlginRelation(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLESlotsAlginRelation(NLESlotsAlginRelation nLESlotsAlginRelation) {
        int i = nLESlotsAlginRelation.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
