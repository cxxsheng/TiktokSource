package com.ss.android.ugc.aweme.live.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("local_life_dsl_card_preload")
/* loaded from: classes.dex */
public final class LiveLocalLifeDslCardPreloadExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LiveLocalLifeDslCardPreloadExperiment$lazyValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.live.experiment.LiveLocalLifeDslCardPreloadExperiment$lazyValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "local_life_dsl_card_preload", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.LiveLocalLifeDslCardPreloadExperiment$lazyValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = LiveLocalLifeDslCardPreloadExperiment.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
