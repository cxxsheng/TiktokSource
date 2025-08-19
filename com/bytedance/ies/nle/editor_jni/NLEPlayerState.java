package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public enum NLEPlayerState {
    ANY(0),
    IDLE(3),
    PREPARED(5),
    STARTED(6),
    PAUSED(7),
    SEEKING(8),
    STOPPED(9),
    COMPLETED(10),
    ENGINE_NOT_CRATED(11),
    DESTROYING(12);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEPlayerState swigToEnum(int i) {
        NLEPlayerState[] nLEPlayerStateArr = (NLEPlayerState[]) NLEPlayerState.class.getEnumConstants();
        if (i < nLEPlayerStateArr.length && i >= 0) {
            NLEPlayerState nLEPlayerState = nLEPlayerStateArr[i];
            if (nLEPlayerState.swigValue == i) {
                return nLEPlayerState;
            }
        }
        for (NLEPlayerState nLEPlayerState2 : nLEPlayerStateArr) {
            if (nLEPlayerState2.swigValue == i) {
                return nLEPlayerState2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEPlayerState.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEPlayerState() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEPlayerState(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEPlayerState(NLEPlayerState nLEPlayerState) {
        int i = nLEPlayerState.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
