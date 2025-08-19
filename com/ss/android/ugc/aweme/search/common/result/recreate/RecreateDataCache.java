package com.ss.android.ugc.aweme.search.common.result.recreate;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public final class RecreateDataCache {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(680));

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    public static String LIZIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("_response");
        return StringBuilderCache.release(sb);
    }
}
