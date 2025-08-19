package io.github.alexzhirkevich.compottie;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class CompottieException extends Exception {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompottieException(String msg, Throwable th) {
        super(msg, th);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
