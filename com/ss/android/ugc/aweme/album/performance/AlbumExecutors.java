package com.ss.android.ugc.aweme.album.performance;

import com.GlobalProxyLancet;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AlbumExecutors {
    public static final int LIZ = Runtime.getRuntime().availableProcessors();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(94));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(95));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(174));

    @JvmStatic
    public static final ExecutorService LIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ExecutorService) value;
    }

    public static CoroutineContext LIZIZ() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus((CoroutineContext) LIZLLL.getValue());
    }
}
