package com.ss.android.ugc.aweme.poi.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("post_sug_click_event_type")
/* loaded from: classes.dex */
public final class PoiPublishSugClickExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PoiPublishSugClickExperiment$lazyValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.poi.experiment.PoiPublishSugClickExperiment$lazyValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "post_sug_click_event_type", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ex.PoiPublishSugClickExperiment$lazyValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = PoiPublishSugClickExperiment.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
