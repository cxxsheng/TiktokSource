package com.ss.android.ugc.aweme.performance.brightness;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class NumberConversionException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NumberConversionException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
