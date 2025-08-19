package com.bytedance.sdk.account.service.manager;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public final class ServiceNotFoundException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public ServiceNotFoundException(Class<?> cls) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot find implementation for service ");
        sb.append(cls.getName());
        super(StringBuilderCache.release(sb));
    }
}
