package com.bytedance.android.xferrari.network.utils;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XQNetException extends Exception {
    public XQNetException() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XQNetException(Throwable cause) {
        super(cause);
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XQNetException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XQNetException(String message, Throwable cause) {
        super(message, cause);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(cause, "cause");
    }
}
