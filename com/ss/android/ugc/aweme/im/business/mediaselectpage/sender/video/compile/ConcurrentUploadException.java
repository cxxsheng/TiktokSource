package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ConcurrentUploadException extends RuntimeException {
    public ConcurrentUploadException(String str) {
        super(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConcurrentUploadException(String from, Throwable th) {
        super(th);
        Intrinsics.checkNotNullParameter(from, "from");
    }
}
