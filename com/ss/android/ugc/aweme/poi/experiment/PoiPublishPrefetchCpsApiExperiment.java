package com.ss.android.ugc.aweme.poi.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("poi_publish_prefetch_cps_page")
/* loaded from: classes.dex */
public final class PoiPublishPrefetchCpsApiExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PoiPublishPrefetchCpsApiExperiment$lazyValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.poi.experiment.PoiPublishPrefetchCpsApiExperiment$lazyValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "poi_publish_prefetch_cps_page", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ex.PoiPublishPrefetchCpsApiExperiment$lazyValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = PoiPublishPrefetchCpsApiExperiment.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
