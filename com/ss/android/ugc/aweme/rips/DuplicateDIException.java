package com.ss.android.ugc.aweme.rips;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class DuplicateDIException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public DuplicateDIException(Object clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("duplicate already contain ");
        sb.append(clazz);
        super(StringBuilderCache.release(sb));
    }
}
