package com.ss.android.ugc.aweme.rips;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ScopeNameConflictException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public ScopeNameConflictException(RipsUI<?, ?> ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ui);
        sb.append(" share a duplicate scope name with others");
        super(StringBuilderCache.release(sb));
    }
}
