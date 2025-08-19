package com.ss.android.ugc.aweme.live.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("local_life_preload_order_page_v2")
/* loaded from: classes.dex */
public final class LiveLocalLifePreloadOrderPageExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LiveLocalLifePreloadOrderPageExperiment$lazyValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.live.experiment.LiveLocalLifePreloadOrderPageExperiment$lazyValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "local_life_preload_order_page_v2", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.LiveLocalLifePreloadOrderPageExperiment$lazyValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = LiveLocalLifePreloadOrderPageExperiment.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
