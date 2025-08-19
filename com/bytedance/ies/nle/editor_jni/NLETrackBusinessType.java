package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NLETrackBusinessType {
    NONE(0),
    TEMPLATE(1);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLETrackBusinessType swigToEnum(int i) {
        NLETrackBusinessType[] nLETrackBusinessTypeArr = (NLETrackBusinessType[]) NLETrackBusinessType.class.getEnumConstants();
        if (i < nLETrackBusinessTypeArr.length && i >= 0) {
            NLETrackBusinessType nLETrackBusinessType = nLETrackBusinessTypeArr[i];
            if (nLETrackBusinessType.swigValue == i) {
                return nLETrackBusinessType;
            }
        }
        for (NLETrackBusinessType nLETrackBusinessType2 : nLETrackBusinessTypeArr) {
            if (nLETrackBusinessType2.swigValue == i) {
                return nLETrackBusinessType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLETrackBusinessType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLETrackBusinessType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLETrackBusinessType(NLETrackBusinessType nLETrackBusinessType) {
        int i = nLETrackBusinessType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLETrackBusinessType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
