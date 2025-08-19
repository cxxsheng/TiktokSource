package com.ss.android.ugc.aweme.account.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("account_login_success_thread_opt_part2")
/* loaded from: classes13.dex */
public final class AccountLoginSuccessThreadPart2Experiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS317S0000000_19.get$arr$(285));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZIZ() {
        if (LIZ() > 0) {
            return true;
        }
        return false;
    }
}
