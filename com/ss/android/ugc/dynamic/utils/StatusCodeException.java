package com.ss.android.ugc.dynamic.utils;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class StatusCodeException extends Exception {
    public final int code;

    public final int getCode() {
        return this.code;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusCodeException(int i, String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
    }
}
