package com.ss.android.ugc.aweme.rips;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DuplicateLogicScopeException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public DuplicateLogicScopeException(RipsUI<?, ?> ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ui);
        sb.append(" share a duplicate RipsLogic scope with others");
        super(StringBuilderCache.release(sb));
    }
}
