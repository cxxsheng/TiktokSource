package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NLEResTag {
    NORMAL(0),
    AMAZING(1);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEResTag swigToEnum(int i) {
        NLEResTag[] nLEResTagArr = (NLEResTag[]) NLEResTag.class.getEnumConstants();
        if (i < nLEResTagArr.length && i >= 0) {
            NLEResTag nLEResTag = nLEResTagArr[i];
            if (nLEResTag.swigValue == i) {
                return nLEResTag;
            }
        }
        for (NLEResTag nLEResTag2 : nLEResTagArr) {
            if (nLEResTag2.swigValue == i) {
                return nLEResTag2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEResTag.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEResTag() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEResTag(NLEResTag nLEResTag) {
        int i = nLEResTag.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEResTag(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
