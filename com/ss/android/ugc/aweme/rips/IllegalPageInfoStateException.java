package com.ss.android.ugc.aweme.rips;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class IllegalPageInfoStateException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public IllegalPageInfoStateException(Object clazz, String message) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Page Info状态异常 请检查");
        sb.append(clazz);
        sb.append(' ');
        sb.append(message);
        super(StringBuilderCache.release(sb));
    }
}
