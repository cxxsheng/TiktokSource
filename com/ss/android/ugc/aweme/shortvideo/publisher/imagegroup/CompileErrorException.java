package com.ss.android.ugc.aweme.shortvideo.publisher.imagegroup;

import X.C5706024f;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CompileErrorException extends RuntimeException {
    public static final C5706024f Companion = new Object() { // from class: X.024f
    };
    public final int errorCode;

    public final int getErrorCode() {
        return this.errorCode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompileErrorException(int i, String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.errorCode = i;
    }
}
