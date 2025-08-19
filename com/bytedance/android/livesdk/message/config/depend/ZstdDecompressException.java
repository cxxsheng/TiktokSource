package com.bytedance.android.livesdk.message.config.depend;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class ZstdDecompressException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZstdDecompressException(String reason, Throwable th) {
        super(reason, th);
        Intrinsics.checkNotNullParameter(reason, "reason");
    }
}
