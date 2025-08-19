package com.bytedance.minigame.merge.appbase.base.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TraceCompatUtil {
    public static final TraceCompatUtil INSTANCE = new TraceCompatUtil();

    public final void beginSection() {
    }

    public final void endSection() {
    }

    private final String getTagName() {
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "currentThread().stackTrace");
        StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt___ArraysKt.getOrNull(stackTrace, 2);
        if (stackTraceElement != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(stackTraceElement.getClassName());
            sb.append('-');
            sb.append(stackTraceElement.getMethodName());
            return StringBuilderCache.release(sb);
        }
        return "TraceCompatUtil_trace";
    }

    public final void beginSection(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }
}
