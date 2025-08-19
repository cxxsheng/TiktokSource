package com.bytedance.creationkit.jni;

import X.C423100Gbh;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum NPMusicBeatsErrorCode {
    DelegateIsNull(-1),
    TargetModelIsNotIdentity(-2),
    GetAlgorithmApiIsNull(-3),
    CopyModelFailed(-4),
    MainTrackIsNull(-5),
    MusicTaskIsNull(-6),
    ErrorIsNull(-7),
    ResultIsNullOrTypeIsNotMusic(-8),
    BeatsPathIsNullAndMusicPathIsEmpty(-9),
    InitSmartAlgorithmFailed(-10),
    GenRandomSolveFailed(-11),
    GetAllVideoRangeDataIsNull(-12),
    IndexIsInvalid(-13),
    TaskCanceled(-14);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static NPMusicBeatsErrorCode swigToEnum(int i) {
        NPMusicBeatsErrorCode[] nPMusicBeatsErrorCodeArr = (NPMusicBeatsErrorCode[]) NPMusicBeatsErrorCode.class.getEnumConstants();
        if (i < nPMusicBeatsErrorCodeArr.length && i >= 0) {
            NPMusicBeatsErrorCode nPMusicBeatsErrorCode = nPMusicBeatsErrorCodeArr[i];
            if (nPMusicBeatsErrorCode.swigValue == i) {
                return nPMusicBeatsErrorCode;
            }
        }
        for (NPMusicBeatsErrorCode nPMusicBeatsErrorCode2 : nPMusicBeatsErrorCodeArr) {
            if (nPMusicBeatsErrorCode2.swigValue == i) {
                return nPMusicBeatsErrorCode2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NPMusicBeatsErrorCode.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NPMusicBeatsErrorCode() {
        int i = C423100Gbh.LIZ;
        C423100Gbh.LIZ = i + 1;
        this.swigValue = i;
    }

    NPMusicBeatsErrorCode(int i) {
        this.swigValue = i;
        C423100Gbh.LIZ = i + 1;
    }

    NPMusicBeatsErrorCode(NPMusicBeatsErrorCode nPMusicBeatsErrorCode) {
        int i = nPMusicBeatsErrorCode.swigValue;
        this.swigValue = i;
        C423100Gbh.LIZ = i + 1;
    }
}
