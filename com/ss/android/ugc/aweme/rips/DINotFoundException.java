package com.ss.android.ugc.aweme.rips;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class DINotFoundException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public DINotFoundException(Object clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("can't find ");
        sb.append(clazz);
        sb.append(" in container");
        super(StringBuilderCache.release(sb));
    }
}
