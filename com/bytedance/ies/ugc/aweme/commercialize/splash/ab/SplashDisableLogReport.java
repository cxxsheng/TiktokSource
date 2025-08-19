package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("splash_disable_log_report")
/* loaded from: classes21.dex */
public final class SplashDisableLogReport {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(88));

    public static boolean LIZ() {
        if ((((Number) LIZ.getValue()).intValue() & 2) > 0) {
            return true;
        }
        return false;
    }
}
