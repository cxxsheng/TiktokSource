package com.ss.ugc.android.cachalot.core.exception;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class FlatDataException extends RuntimeException {
    public final int errorCode;

    public final int getErrorCode() {
        return this.errorCode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlatDataException(String msg, int i) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.errorCode = i;
    }
}
