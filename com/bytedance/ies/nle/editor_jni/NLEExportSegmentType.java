package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum NLEExportSegmentType {
    NONE(-1),
    IMAGE_TEMPLATE(0),
    VIDEO_TEMPLATE(1);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEExportSegmentType swigToEnum(int i) {
        NLEExportSegmentType[] nLEExportSegmentTypeArr = (NLEExportSegmentType[]) NLEExportSegmentType.class.getEnumConstants();
        if (i < nLEExportSegmentTypeArr.length && i >= 0) {
            NLEExportSegmentType nLEExportSegmentType = nLEExportSegmentTypeArr[i];
            if (nLEExportSegmentType.swigValue == i) {
                return nLEExportSegmentType;
            }
        }
        for (NLEExportSegmentType nLEExportSegmentType2 : nLEExportSegmentTypeArr) {
            if (nLEExportSegmentType2.swigValue == i) {
                return nLEExportSegmentType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEExportSegmentType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEExportSegmentType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEExportSegmentType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEExportSegmentType(NLEExportSegmentType nLEExportSegmentType) {
        int i = nLEExportSegmentType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
