package com.bytedance.android.xr.utils;

import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrDebugUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(177));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static void LIZIZ(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        if (!LIZ()) {
        } else {
            throw throwable;
        }
    }
}
