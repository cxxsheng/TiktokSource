package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum NLESeekFlag {
    EDITOR_SEEK_FLAG_OnGoing(0),
    EDITOR_SEEK_FLAG_LastSeek(1),
    EDITOR_SEEK_FLAG_ToIFrame(2),
    EDITOR_SEEK_FLAG_LAST_UpdateIn(5),
    EDITOR_SEEK_FLAG_LAST_UpdateOut(9),
    EDITOR_SEEK_FLAG_LAST_UpdateInOut(17);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLESeekFlag swigToEnum(int i) {
        NLESeekFlag[] nLESeekFlagArr = (NLESeekFlag[]) NLESeekFlag.class.getEnumConstants();
        if (i < nLESeekFlagArr.length && i >= 0) {
            NLESeekFlag nLESeekFlag = nLESeekFlagArr[i];
            if (nLESeekFlag.swigValue == i) {
                return nLESeekFlag;
            }
        }
        for (NLESeekFlag nLESeekFlag2 : nLESeekFlagArr) {
            if (nLESeekFlag2.swigValue == i) {
                return nLESeekFlag2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLESeekFlag.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLESeekFlag() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLESeekFlag(NLESeekFlag nLESeekFlag) {
        int i = nLESeekFlag.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLESeekFlag(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
