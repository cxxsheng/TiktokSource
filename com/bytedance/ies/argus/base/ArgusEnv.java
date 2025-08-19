package com.bytedance.ies.argus.base;

import X.C1524750pfi;
import X.C967470bAs;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes26.dex */
public final class ArgusEnv {
    public static final Lazy<ArgusEnv> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(141));
    public C1524750pfi LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 165));
    public final CoroutineScope LIZJ = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());

    public final C967470bAs LIZ() {
        C1524750pfi c1524750pfi = this.LIZ;
        if (c1524750pfi != null) {
            return c1524750pfi.LIZJ;
        }
        return null;
    }
}
