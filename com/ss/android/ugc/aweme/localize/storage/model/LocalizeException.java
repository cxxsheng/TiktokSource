package com.ss.android.ugc.aweme.localize.storage.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LocalizeException extends Exception {
    public final int errorCode;

    public final int getErrorCode() {
        return this.errorCode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeException(String msg, int i) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.errorCode = i;
    }
}
