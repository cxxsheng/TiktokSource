package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("anniex_monitor_refactor_switch")
/* loaded from: classes.dex */
public final class AnnieXMonitorRefactorExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.AnnieXMonitorRefactorExperiment$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "anniex_monitor_refactor_switch", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.AnnieXMonitorRefactorExperiment$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = AnnieXMonitorRefactorExperiment.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });

    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
