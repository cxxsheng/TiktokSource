package com.bytedance.ies.android.loki_base.utils;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class YieldError extends Error {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YieldError(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
