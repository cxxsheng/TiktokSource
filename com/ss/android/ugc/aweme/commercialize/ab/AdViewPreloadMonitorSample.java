package com.ss.android.ugc.aweme.commercialize.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.random.Random;

@ABKey("ad_view_preload_monitor_sample")
/* loaded from: classes20.dex */
public final class AdViewPreloadMonitorSample {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(48));
    public static int LIZIZ = -1;

    @JvmStatic
    public static final boolean LIZ() {
        int i;
        if (LIZIZ == -1) {
            if (Random.Default.nextFloat() < ((Number) LIZ.getValue()).floatValue()) {
                i = 1;
            } else {
                i = 0;
            }
            LIZIZ = i;
        }
        if (LIZIZ != 1) {
            return false;
        }
        return true;
    }
}
