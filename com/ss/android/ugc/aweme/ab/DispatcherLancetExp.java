package com.ss.android.ugc.aweme.ab;

import X.C776800USl;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("coroutine_default_thread_pool")
/* loaded from: classes13.dex */
public final class DispatcherLancetExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(171));

    @Group("默认方案")
    public static final C776800USl LIZIZ = new C776800USl(false, 64);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(169));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(170));

    public static boolean LIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static void LIZIZ() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(172));
        Lazy lazy2 = LIZ;
        ((Keva) lazy2.getValue()).storeBoolean("coroutine_default_thread_pool_enable", ((C776800USl) lazy.getValue()).LIZ());
        ((Keva) lazy2.getValue()).storeInt("coroutine_default_thread_pool_io_max_size", ((C776800USl) lazy.getValue()).LIZIZ());
    }
}
