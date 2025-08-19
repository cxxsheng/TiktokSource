package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public enum NLEAudioChanger {
    NONE(0),
    BOY(1),
    GIRL(2),
    LOLI(3),
    UNCLE(4),
    MONSTER(5);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static NLEAudioChanger swigToEnum(int i) {
        NLEAudioChanger[] nLEAudioChangerArr = (NLEAudioChanger[]) NLEAudioChanger.class.getEnumConstants();
        if (i < nLEAudioChangerArr.length && i >= 0) {
            NLEAudioChanger nLEAudioChanger = nLEAudioChangerArr[i];
            if (nLEAudioChanger.swigValue == i) {
                return nLEAudioChanger;
            }
        }
        for (NLEAudioChanger nLEAudioChanger2 : nLEAudioChangerArr) {
            if (nLEAudioChanger2.swigValue == i) {
                return nLEAudioChanger2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NLEAudioChanger.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NLEAudioChanger() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    NLEAudioChanger(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    NLEAudioChanger(NLEAudioChanger nLEAudioChanger) {
        int i = nLEAudioChanger.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
