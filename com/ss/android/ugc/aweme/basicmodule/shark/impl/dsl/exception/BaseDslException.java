package com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.exception;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class BaseDslException extends RuntimeException {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseDslException(Throwable t2) {
        this("", t2);
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDslException(String msg, Throwable th) {
        super(msg, th);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
