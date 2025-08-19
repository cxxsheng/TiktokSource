package com.ss.android.ugc.campaign.coin.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("dy_video_info_cold_replay_opt")
/* loaded from: classes.dex */
public final class DyVideoInfoColdReplayOptExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DyVideoInfoColdReplayOptExp$abValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.campaign.coin.exp.DyVideoInfoColdReplayOptExp$abValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "dy_video_info_cold_replay_opt", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.exp1.DyVideoInfoColdReplayOptExp$abValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });
}
