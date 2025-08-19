package com.ss.android.ugc.aweme.specact.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("dy_separate_activity_settings_exp")
/* loaded from: classes.dex */
public final class SeparateActivitySettingsExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SeparateActivitySettingsExperiment$open$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.specact.experiment.SeparateActivitySettingsExperiment$open$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "dy_separate_activity_settings_exp", 31744, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.ex.SeparateActivitySettingsExperiment$open$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
