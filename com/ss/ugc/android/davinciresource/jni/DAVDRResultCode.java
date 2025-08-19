package com.ss.ugc.android.davinciresource.jni;

import X.C420330GTk;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public enum DAVDRResultCode {
    DOWNLOAD_INVALID_PARAM_ERROR(-2000),
    DOWNLOAD_GET_INFO_ERROR(-2001),
    NETWORKER_CALL_ERROR(-2002),
    REQUEST_SERVER_ERROR(-2003),
    SERVER_STATUS_CODE_ERROR(-2004),
    JSON_DESERIALIZE_ERROR(-2005),
    PROCESS_RESPONSE_ERROR(-2006);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static DAVDRResultCode swigToEnum(int i) {
        DAVDRResultCode[] dAVDRResultCodeArr = (DAVDRResultCode[]) DAVDRResultCode.class.getEnumConstants();
        if (i < dAVDRResultCodeArr.length && i >= 0) {
            DAVDRResultCode dAVDRResultCode = dAVDRResultCodeArr[i];
            if (dAVDRResultCode.swigValue == i) {
                return dAVDRResultCode;
            }
        }
        for (DAVDRResultCode dAVDRResultCode2 : dAVDRResultCodeArr) {
            if (dAVDRResultCode2.swigValue == i) {
                return dAVDRResultCode2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(DAVDRResultCode.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    DAVDRResultCode() {
        int i = C420330GTk.LIZ;
        C420330GTk.LIZ = i + 1;
        this.swigValue = i;
    }

    DAVDRResultCode(int i) {
        this.swigValue = i;
        C420330GTk.LIZ = i + 1;
    }

    DAVDRResultCode(DAVDRResultCode dAVDRResultCode) {
        int i = dAVDRResultCode.swigValue;
        this.swigValue = i;
        C420330GTk.LIZ = i + 1;
    }
}
