package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.lancet.gson.sonic.SonicGsonOptService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("sonic_gson_opt_v1")
/* loaded from: classes21.dex */
public final class SonicGsonOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS325S0000000_27.get$arr$(794));

    @JvmStatic
    public static final void LIZIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeInt("sonic_gson_opt_key_v1", ABManager.getInstance().getIntValue(true, "sonic_gson_opt_v1", 31744, 0));
    }

    @JvmStatic
    public static final void LIZ(int i) {
        Lazy lazy = LIZ;
        if (((Number) lazy.getValue()).intValue() == 0) {
            SonicGsonOptService.createISonicGsonOptServicebyMonsterPlugin(false).setSonicGsonEnable(false);
        } else {
            if (((Number) lazy.getValue()).intValue() != i) {
                return;
            }
            SonicGsonOptService.createISonicGsonOptServicebyMonsterPlugin(false).setSonicGsonEnable(true);
        }
    }
}
