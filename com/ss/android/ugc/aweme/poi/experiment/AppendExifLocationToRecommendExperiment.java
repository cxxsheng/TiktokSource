package com.ss.android.ugc.aweme.poi.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("append_exif_location_to_recommend")
/* loaded from: classes.dex */
public final class AppendExifLocationToRecommendExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AppendExifLocationToRecommendExperiment$lazyValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.poi.experiment.AppendExifLocationToRecommendExperiment$lazyValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "append_exif_location_to_recommend", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ex.AppendExifLocationToRecommendExperiment$lazyValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = AppendExifLocationToRecommendExperiment.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
