package com.ss.android.ugc.aweme.shortvideo.infini;

import X.C0TV4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniUploadException extends Exception {
    public static final C0TV4 Companion = new Object() { // from class: X.0TV4
    };
    public final int errorCode;

    public final int getErrorCode() {
        return this.errorCode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniUploadException(int i, String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
        this.errorCode = i;
    }
}
