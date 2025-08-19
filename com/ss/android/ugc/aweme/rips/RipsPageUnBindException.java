package com.ss.android.ugc.aweme.rips;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RipsPageUnBindException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public RipsPageUnBindException(Object clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsUI 必须先绑定，请检查");
        sb.append(clazz);
        super(StringBuilderCache.release(sb));
    }
}
