package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes11.dex */
public enum NLELivePhotoType {
    LIVE_UNKOWN,
    LIVE_IMAGE,
    LIVE_VIDEO;

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLELivePhotoType swigToEnum(int i) {
        NLELivePhotoType[] nLELivePhotoTypeArr = (NLELivePhotoType[]) NLELivePhotoType.class.getEnumConstants();
        if (i < nLELivePhotoTypeArr.length && i >= 0) {
            NLELivePhotoType nLELivePhotoType = nLELivePhotoTypeArr[i];
            if (nLELivePhotoType.swigValue == i) {
                return nLELivePhotoType;
            }
        }
        for (NLELivePhotoType nLELivePhotoType2 : nLELivePhotoTypeArr) {
            if (nLELivePhotoType2.swigValue == i) {
                return nLELivePhotoType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLELivePhotoType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLELivePhotoType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLELivePhotoType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLELivePhotoType(NLELivePhotoType nLELivePhotoType) {
        int i = nLELivePhotoType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
