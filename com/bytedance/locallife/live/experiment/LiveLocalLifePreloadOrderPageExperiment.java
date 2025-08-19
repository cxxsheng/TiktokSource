package com.bytedance.locallife.live.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class LiveLocalLifePreloadOrderPageExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LiveLocalLifePreloadOrderPageExperiment$lazyValue$2) new Function0<Integer>() { // from class: com.bytedance.locallife.live.experiment.LiveLocalLifePreloadOrderPageExperiment$lazyValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int iIntValue = 0;
            try {
                Class cls = Integer.TYPE;
                Lazy lazy = LiveLocalLifePreloadOrderPageExperiment.LIZ;
                Integer num = (Integer) LiveLifeSaaSUtil.LJII(cls, 0, "local_life_preload_order_page_v2");
                if (num != null) {
                    iIntValue = num.intValue();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.LiveLocalLifePreloadOrderPageExperiment$lazyValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy2 = LiveLocalLifePreloadOrderPageExperiment.LIZ;
            }
            return Integer.valueOf(iIntValue);
        }
    });
}
