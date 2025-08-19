package com.bytedance.ies.fluent.cache;

import X.C2180501AFh;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class CacheChangeException extends RuntimeException {
    public C2180501AFh<?> event;

    public C2180501AFh<?> getEvent() {
        return this.event;
    }

    public void setEvent(C2180501AFh<?> c2180501AFh) {
        this.event = c2180501AFh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheChangeException(Exception cause, C2180501AFh<?> c2180501AFh) {
        super(cause);
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.event = c2180501AFh;
    }
}
