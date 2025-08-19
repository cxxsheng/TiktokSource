package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NLEAudioTrackType {
    NONE(0),
    BGM(1),
    BGM_TEMPLATE(2);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEAudioTrackType swigToEnum(int i) {
        NLEAudioTrackType[] nLEAudioTrackTypeArr = (NLEAudioTrackType[]) NLEAudioTrackType.class.getEnumConstants();
        if (i < nLEAudioTrackTypeArr.length && i >= 0) {
            NLEAudioTrackType nLEAudioTrackType = nLEAudioTrackTypeArr[i];
            if (nLEAudioTrackType.swigValue == i) {
                return nLEAudioTrackType;
            }
        }
        for (NLEAudioTrackType nLEAudioTrackType2 : nLEAudioTrackTypeArr) {
            if (nLEAudioTrackType2.swigValue == i) {
                return nLEAudioTrackType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEAudioTrackType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEAudioTrackType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEAudioTrackType(NLEAudioTrackType nLEAudioTrackType) {
        int i = nLEAudioTrackType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEAudioTrackType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
