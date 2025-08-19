package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum NLELokiResourceType {
    EFFECT_ID,
    PANEL_RESOURCE_ID;

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLELokiResourceType swigToEnum(int i) {
        NLELokiResourceType[] nLELokiResourceTypeArr = (NLELokiResourceType[]) NLELokiResourceType.class.getEnumConstants();
        if (i < nLELokiResourceTypeArr.length && i >= 0) {
            NLELokiResourceType nLELokiResourceType = nLELokiResourceTypeArr[i];
            if (nLELokiResourceType.swigValue == i) {
                return nLELokiResourceType;
            }
        }
        for (NLELokiResourceType nLELokiResourceType2 : nLELokiResourceTypeArr) {
            if (nLELokiResourceType2.swigValue == i) {
                return nLELokiResourceType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLELokiResourceType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLELokiResourceType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLELokiResourceType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLELokiResourceType(NLELokiResourceType nLELokiResourceType) {
        int i = nLELokiResourceType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
