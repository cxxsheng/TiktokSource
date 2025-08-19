package com.ss.android.ugc.aweme.live_ad.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("hotsoonR_single_row_mob_click_delay_time")
/* loaded from: classes.dex */
public final class HotsoonRSingleRowDelayClickExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HotsoonRSingleRowDelayClickExperiment$enabled$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.live_ad.ab.HotsoonRSingleRowDelayClickExperiment$enabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 5;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "hotsoonR_single_row_mob_click_delay_time", 31744, 5);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.liv9.ab.HotsoonRSingleRowDelayClickExperiment$enabled$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });
}
