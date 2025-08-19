package com.ss.android.ugc.aweme.shortvideo.aigc.exception;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AigcException extends Exception {
    public final int errorCode;
    public final String errorMsg;

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcException(int i, String errorMsg) {
        super(errorMsg);
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.errorCode = i;
        this.errorMsg = errorMsg;
    }
}
