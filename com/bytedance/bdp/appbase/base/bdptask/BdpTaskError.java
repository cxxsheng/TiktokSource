package com.bytedance.bdp.appbase.base.bdptask;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class BdpTaskError extends Error {
    public final Throwable origin;
    public final String trace;

    @Override // java.lang.Throwable
    public String toString() {
        String s = this.origin.getClass().getName();
        String localizedMessage = getLocalizedMessage();
        if (localizedMessage != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(s);
            sb.append(": ");
            sb.append(localizedMessage);
            return StringBuilderCache.release(sb);
        }
        Intrinsics.checkNotNullExpressionValue(s, "s");
        return s;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BdpTaskError(String trace, Throwable origin) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(origin, "origin");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(origin.getMessage());
        sb.append(trace);
        super(StringBuilderCache.release(sb), origin.getCause());
        this.trace = trace;
        this.origin = origin;
        setStackTrace(origin.getStackTrace());
    }
}
