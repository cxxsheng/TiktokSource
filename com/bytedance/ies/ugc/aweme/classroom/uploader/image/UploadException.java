package com.bytedance.ies.ugc.aweme.classroom.uploader.image;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class UploadException extends Exception {
    public final Integer errorCode;

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public UploadException() {
        this(null, "", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadException(Integer num, String message, Throwable th) {
        super(message, th);
        Intrinsics.checkNotNullParameter(message, "message");
        this.errorCode = num;
    }
}
