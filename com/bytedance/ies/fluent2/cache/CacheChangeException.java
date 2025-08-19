package com.bytedance.ies.fluent2.cache;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CacheChangeException extends RuntimeException {
    public ChangeEvent<?> event;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheChangeException(Exception cause, ChangeEvent<?> changeEvent) {
        super(cause);
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.event = changeEvent;
    }
}
