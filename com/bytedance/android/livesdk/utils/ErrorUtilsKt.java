package com.bytedance.android.livesdk.utils;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ErrorUtilsKt {
    public static final String errorMsg(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        String message = th.getMessage();
        if (message != null && message.length() != 0) {
            return th.getMessage();
        }
        return th.toString();
    }
}
