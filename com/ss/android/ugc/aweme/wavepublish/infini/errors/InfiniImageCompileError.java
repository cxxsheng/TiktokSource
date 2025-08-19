package com.ss.android.ugc.aweme.wavepublish.infini.errors;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniImageCompileError extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniImageCompileError(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniImageCompileError(String message, Throwable cause) {
        super(message, cause);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(cause, "cause");
    }
}
