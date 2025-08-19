package com.ss.android.ugc.aweme.sidebar.api;

import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SideBarDataExecutor {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(590));

    public static void LIZ(Runnable subRunnable) {
        Intrinsics.checkNotNullParameter(subRunnable, "subRunnable");
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((Executor) value).execute(subRunnable);
    }
}
