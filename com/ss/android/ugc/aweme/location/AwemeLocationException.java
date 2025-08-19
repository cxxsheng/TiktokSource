package com.ss.android.ugc.aweme.location;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AwemeLocationException extends Exception {
    public final LocationException exceptionInfo;

    public final LocationException getExceptionInfo() {
        return this.exceptionInfo;
    }

    public AwemeLocationException(LocationException exceptionInfo) {
        Intrinsics.checkNotNullParameter(exceptionInfo, "exceptionInfo");
        this.exceptionInfo = exceptionInfo;
    }
}
