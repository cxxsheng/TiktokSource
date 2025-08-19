package com.ss.android.ugc.aweme.rips;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class IllegalPageInfoException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public IllegalPageInfoException(Object clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Page Info信息匹配异常 请检查");
        sb.append(clazz);
        super(StringBuilderCache.release(sb));
    }
}
