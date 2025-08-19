package com.ss.android.ugc.aweme.gateway.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("hp_cold_launch_check_landing_delay_time")
/* loaded from: classes.dex */
public final class HpColdLaunchCheckLandingDelayTime {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HpColdLaunchCheckLandingDelayTime$value$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.gateway.experiment.HpColdLaunchCheckLandingDelayTime$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            try {
                return Long.valueOf(ABManager.getInstance().getLongValue(true, "hp_cold_launch_check_landing_delay_time", 31744, 1000L));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.gateway.ex.HpColdLaunchCheckLandingDelayTime$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = HpColdLaunchCheckLandingDelayTime.LIZ;
                return 1000L;
            }
        }
    });
}
