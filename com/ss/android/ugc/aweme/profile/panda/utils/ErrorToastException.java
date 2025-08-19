package com.ss.android.ugc.aweme.profile.panda.utils;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ErrorToastException extends RuntimeException {
    public final String toastText;

    public final String getToastText() {
        return this.toastText;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorToastException(String toastText) {
        super(toastText);
        Intrinsics.checkNotNullParameter(toastText, "toastText");
        this.toastText = toastText;
    }
}
