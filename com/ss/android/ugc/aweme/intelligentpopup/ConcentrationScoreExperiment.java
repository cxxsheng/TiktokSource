package com.ss.android.ugc.aweme.intelligentpopup;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("concentration_score_ab")
/* loaded from: classes.dex */
public final class ConcentrationScoreExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ConcentrationScoreExperiment$value$2) new Function0<Float>() { // from class: com.ss.android.ugc.aweme.intelligentpopup.ConcentrationScoreExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Float invoke() {
            float floatValue = 0.8f;
            try {
                floatValue = ABManager.getInstance().getFloatValue(true, "concentration_score_ab", 31744, 0.8f);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int138.ConcentrationScoreExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = ConcentrationScoreExperiment.LIZ;
            }
            return Float.valueOf(floatValue);
        }
    });
}
