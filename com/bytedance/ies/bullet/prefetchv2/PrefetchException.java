package com.bytedance.ies.bullet.prefetchv2;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PrefetchException extends Exception {
    public String module;

    public final String getModule() {
        return this.module;
    }

    public final void setModule(String str) {
        this.module = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrefetchException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
