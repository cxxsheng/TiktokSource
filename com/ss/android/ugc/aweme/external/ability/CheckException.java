package com.ss.android.ugc.aweme.external.ability;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CheckException extends Exception {
    public final InternalCheckErrResult errType;

    public final InternalCheckErrResult getErrType() {
        return this.errType;
    }

    public CheckException(InternalCheckErrResult errType) {
        Intrinsics.checkNotNullParameter(errType, "errType");
        this.errType = errType;
    }
}
