package com.bytedance.vmsdk.worker;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes13.dex */
public interface IWorkerExceptionDelegate {
    void onError(int i, String str);

    public enum ErrorCode {
        VMSDK_ERROR_CODE_UNKNOW(-1),
        VMSDK_ERROR_CODE_SUCCESS(0),
        VMSDK_ERROR_CODE_JNI(100),
        VMSDK_ERROR_CODE_JS(CameraPositionSearchWaitTime.DEFAULT),
        VMSDK_ERROR_CODE_SCRIPT_EMPTY(300);

        public int mValue;

        public static ErrorCode toErrorCode(int i) {
            for (ErrorCode errorCode : values()) {
                if (i == errorCode.mValue) {
                    return errorCode;
                }
            }
            return VMSDK_ERROR_CODE_UNKNOW;
        }

        ErrorCode(int i) {
            this.mValue = i;
        }
    }
}
