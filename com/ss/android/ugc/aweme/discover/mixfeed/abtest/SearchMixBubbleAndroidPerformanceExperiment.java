package com.ss.android.ugc.aweme.discover.mixfeed.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_mix_bubble_android_performance")
/* loaded from: classes.dex */
public final class SearchMixBubbleAndroidPerformanceExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchMixBubbleAndroidPerformanceExperiment$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixBubbleAndroidPerformanceExperiment$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "search_mix_bubble_android_performance", 31744, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ab.SearchMixBubbleAndroidPerformanceExperiment$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
