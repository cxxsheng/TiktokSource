package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NLETrackDurationType {
    NLEDurationType_Unknown(-1),
    NLEDurationType_Fixed(0),
    NLEDurationType_FollowMax(1),
    NLEDurationType_FollowMin(2);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLETrackDurationType swigToEnum(int i) {
        NLETrackDurationType[] nLETrackDurationTypeArr = (NLETrackDurationType[]) NLETrackDurationType.class.getEnumConstants();
        if (i < nLETrackDurationTypeArr.length && i >= 0) {
            NLETrackDurationType nLETrackDurationType = nLETrackDurationTypeArr[i];
            if (nLETrackDurationType.swigValue == i) {
                return nLETrackDurationType;
            }
        }
        for (NLETrackDurationType nLETrackDurationType2 : nLETrackDurationTypeArr) {
            if (nLETrackDurationType2.swigValue == i) {
                return nLETrackDurationType2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLETrackDurationType.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLETrackDurationType() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLETrackDurationType(NLETrackDurationType nLETrackDurationType) {
        int i = nLETrackDurationType.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLETrackDurationType(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
