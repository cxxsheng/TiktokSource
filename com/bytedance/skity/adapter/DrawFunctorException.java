package com.bytedance.skity.adapter;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DrawFunctorException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawFunctorException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
