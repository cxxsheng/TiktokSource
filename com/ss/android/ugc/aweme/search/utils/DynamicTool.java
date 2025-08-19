package com.ss.android.ugc.aweme.search.utils;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class DynamicTool {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(461));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(551));

    public static final boolean LIZIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    @JvmStatic
    public static final boolean LIZ() {
        return Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
    }

    @JvmStatic
    public static final void LIZJ(Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (LIZ()) {
            action.run();
        } else {
            ((Handler) LIZ.getValue()).post(action);
        }
    }
}
