package com.ss.android.ugc.aweme.im.sdk.chat.arrive;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class DurationIllegalException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DurationIllegalException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
