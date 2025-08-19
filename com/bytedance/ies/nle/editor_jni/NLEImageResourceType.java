package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes11.dex */
public enum NLEImageResourceType {
    kResourceTypeFile(0),
    kResourceTypeLoki(1),
    kResourceTypeYiKai(2),
    kResourceTypePlay(3),
    kResourceTypeFont(4),
    kResourceTypeImageGraffiti(5),
    kResourceTypePlaceholder(6),
    kResourceTypeEmbedded(7),
    kResourceTypeCutout(8),
    kResourceTypeAlgorithm(9);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEImageResourceType swigToEnum(int i) {
        NLEImageResourceType[] nLEImageResourceTypeArr = (NLEImageResourceType[]) NLEImageResourceType.class.getEnumConstants();
        if (i < nLEImageResourceTypeArr.length && i >= 0) {
            NLEImageResourceType nLEImageResourceType = nLEImageResourceTypeArr[i];
            if (nLEImageResourceType.swigValue == i) {
                return nLEImageResourceType;
            }
        }
        for (NLEImageResourceType nLEImageResourceType2 : nLEImageResourceTypeArr) {
            if (nLEImageResourceType2.swigValue == i) {
                return nLEImageResourceType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEImageResourceType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEImageResourceType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEImageResourceType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEImageResourceType(NLEImageResourceType nLEImageResourceType) {
        int i = nLEImageResourceType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
