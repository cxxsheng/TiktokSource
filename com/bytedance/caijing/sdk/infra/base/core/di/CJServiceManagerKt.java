package com.bytedance.caijing.sdk.infra.base.core.di;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CJServiceManagerKt {
    public static final <T extends ICJService> T getCJService(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return (T) CJServiceManager.INSTANCE.getService(cls);
    }

    public static final <T extends ICJService> T getOrNull(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return (T) CJServiceManager.INSTANCE.getServiceOrNull(cls);
    }
}
