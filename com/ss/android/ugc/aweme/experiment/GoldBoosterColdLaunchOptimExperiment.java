package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("gold_booster_cold_launch_optim")
/* loaded from: classes.dex */
public final class GoldBoosterColdLaunchOptimExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((GoldBoosterColdLaunchOptimExperiment$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.GoldBoosterColdLaunchOptimExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "gold_booster_cold_launch_optim", 31744, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.GoldBoosterColdLaunchOptimExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
