package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("enable_scalpel_bff_fluency")
/* loaded from: classes.dex */
public final class ScalpelBFFluencyProbeExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.ScalpelBFFluencyProbeExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(Keva.getRepo("ab_repo_cold_boot").getBoolean("key_enable_scalpel_bff_fluency", false));
        }
    });

    @JvmStatic
    public static final void LIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("key_enable_scalpel_bff_fluency", ABManager.getInstance().getBooleanValue(true, "enable_scalpel_bff_fluency", 31744, false));
    }
}
