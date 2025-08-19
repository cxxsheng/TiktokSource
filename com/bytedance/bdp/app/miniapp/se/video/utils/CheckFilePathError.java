package com.bytedance.bdp.app.miniapp.se.video.utils;

import com.bytedance.bdp.appbase.chain.NotThrowException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CheckFilePathError extends NotThrowException {
    public final String errorMsg;
    public final ErrorType errorType;

    public enum ErrorType {
        FILE_PATH_EMPTY,
        FILE_PATH_ILLEGAL,
        FILE_NOT_READABLE,
        FILE_NOT_EXIST
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final ErrorType getErrorType() {
        return this.errorType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckFilePathError(ErrorType errorType, String errorMsg) {
        super(errorMsg);
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.errorType = errorType;
        this.errorMsg = errorMsg;
    }
}
