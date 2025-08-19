package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;

@ABKey("ShoppingMallOptExperiment")
/* loaded from: classes7.dex */
public final class ShoppingMallOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS311S0000000_14.get$arr$(598));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() != -1) {
            long j = Keva.getRepo("ab_repo_cold_boot").getLong("key_last_enter_shopping_time", 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (((int) j) == 0 || jCurrentTimeMillis - j > ((Number) r5.getValue()).intValue() * 24 * 60 * 60 * 1000) {
                return false;
            }
            return true;
        }
        return true;
    }
}
