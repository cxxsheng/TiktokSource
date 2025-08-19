package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("profile_on_measure_opt")
/* loaded from: classes.dex */
public final class ProfileOnMeasureOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ProfileOnMeasureOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.ProfileOnMeasureOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "profile_on_measure_opt", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.ProfileOnMeasureOpt$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = ProfileOnMeasureOpt.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
