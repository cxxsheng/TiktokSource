package com.ss.ugc.android.cachalot.core.renderpipeline;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RenderException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RenderException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
