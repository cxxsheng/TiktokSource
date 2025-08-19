package com.ss.android.ugc.aweme.poi.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("request_location_on_click_choose_location")
/* loaded from: classes.dex */
public final class RequestLocationOnClickChooseLocationExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((RequestLocationOnClickChooseLocationExperiment$lazyValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.poi.experiment.RequestLocationOnClickChooseLocationExperiment$lazyValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "request_location_on_click_choose_location", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ex.RequestLocationOnClickChooseLocationExperiment$lazyValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = RequestLocationOnClickChooseLocationExperiment.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
