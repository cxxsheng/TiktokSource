package com.bytedance.creationkit.jni;

import X.C420310GTi;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum NPGamePlayErrorCode {
    WriteFileFailed(1),
    ResourceTypeUnmatched(2),
    MaterialNotExist,
    InValidConfig,
    AddTaskFailed,
    NetworkFailed(5000),
    InValidRequest,
    EmptyContent,
    JsonParesFailed,
    EmptySpeedConfig(10000),
    DynamicLightWaveError;

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static NPGamePlayErrorCode swigToEnum(int i) {
        NPGamePlayErrorCode[] nPGamePlayErrorCodeArr = (NPGamePlayErrorCode[]) NPGamePlayErrorCode.class.getEnumConstants();
        if (i < nPGamePlayErrorCodeArr.length && i >= 0) {
            NPGamePlayErrorCode nPGamePlayErrorCode = nPGamePlayErrorCodeArr[i];
            if (nPGamePlayErrorCode.swigValue == i) {
                return nPGamePlayErrorCode;
            }
        }
        for (NPGamePlayErrorCode nPGamePlayErrorCode2 : nPGamePlayErrorCodeArr) {
            if (nPGamePlayErrorCode2.swigValue == i) {
                return nPGamePlayErrorCode2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(NPGamePlayErrorCode.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    NPGamePlayErrorCode() {
        int i = C420310GTi.LIZ;
        C420310GTi.LIZ = i + 1;
        this.swigValue = i;
    }

    NPGamePlayErrorCode(int i) {
        this.swigValue = i;
        C420310GTi.LIZ = i + 1;
    }

    NPGamePlayErrorCode(NPGamePlayErrorCode nPGamePlayErrorCode) {
        int i = nPGamePlayErrorCode.swigValue;
        this.swigValue = i;
        C420310GTi.LIZ = i + 1;
    }
}
