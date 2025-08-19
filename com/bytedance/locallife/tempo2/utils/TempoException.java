package com.bytedance.locallife.tempo2.utils;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempoException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
