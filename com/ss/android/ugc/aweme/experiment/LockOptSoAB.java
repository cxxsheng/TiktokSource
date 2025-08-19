package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("lock_opt_so")
/* loaded from: classes13.dex */
public final class LockOptSoAB {
    public static boolean LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(492));

    @JvmStatic
    public static final void LIZ() {
        int intValue = ABManager.getInstance().getIntValue(true, "lock_opt_so", 31744, 0);
        if (intValue == ((Number) LIZIZ.getValue()).intValue()) {
            return;
        }
        Keva.getRepo("ab_repo_cold_boot").storeInt("abmock_lock_opt_so", intValue);
    }
}
