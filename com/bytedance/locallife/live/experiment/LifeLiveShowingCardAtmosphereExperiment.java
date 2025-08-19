package com.bytedance.locallife.live.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class LifeLiveShowingCardAtmosphereExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LifeLiveShowingCardAtmosphereExperiment$value$2) new Function0<Integer>() { // from class: com.bytedance.locallife.live.experiment.LifeLiveShowingCardAtmosphereExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int iIntValue = 0;
            try {
                Integer num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 0, "life_live_showing_card_atmosphere");
                if (num != null) {
                    iIntValue = num.intValue();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.LifeLiveShowingCardAtmosphereExperiment$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Integer.valueOf(iIntValue);
        }
    });
}
