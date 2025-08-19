package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NLESegmentMVResultInType {
    TYPE_IMAGE(0),
    TYPE_VIDEO(1),
    TYPE_JSON(2);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLESegmentMVResultInType swigToEnum(int i) {
        NLESegmentMVResultInType[] nLESegmentMVResultInTypeArr = (NLESegmentMVResultInType[]) NLESegmentMVResultInType.class.getEnumConstants();
        if (i < nLESegmentMVResultInTypeArr.length && i >= 0) {
            NLESegmentMVResultInType nLESegmentMVResultInType = nLESegmentMVResultInTypeArr[i];
            if (nLESegmentMVResultInType.swigValue == i) {
                return nLESegmentMVResultInType;
            }
        }
        for (NLESegmentMVResultInType nLESegmentMVResultInType2 : nLESegmentMVResultInTypeArr) {
            if (nLESegmentMVResultInType2.swigValue == i) {
                return nLESegmentMVResultInType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLESegmentMVResultInType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLESegmentMVResultInType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLESegmentMVResultInType(NLESegmentMVResultInType nLESegmentMVResultInType) {
        int i = nLESegmentMVResultInType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLESegmentMVResultInType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
