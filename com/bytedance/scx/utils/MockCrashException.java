package com.bytedance.scx.utils;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class MockCrashException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MockCrashException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
