package com.bytedance.wave.core;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class WaveInternalException extends RuntimeException {
    public final String code;
    public final String msg;

    /* renamed from: t, reason: collision with root package name */
    public final Throwable f8147t;

    public final String getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final Throwable getT() {
        return this.f8147t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaveInternalException(String msg, String code, Throwable th) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(code, "code");
        this.msg = msg;
        this.code = code;
        this.f8147t = th;
    }
}
