package com.ss.android.ugc.aweme.rips;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class DIProviderException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public DIProviderException(Object clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("can't create ");
        sb.append(clazz);
        sb.append(" for container");
        super(StringBuilderCache.release(sb));
    }
}
