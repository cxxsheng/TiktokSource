package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("hp_feed_tab_guide_debug_tool")
/* loaded from: classes.dex */
public final class FeedTabGuideDebugExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedTabGuideDebugExperiment$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp.FeedTabGuideDebugExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "hp_feed_tab_guide_debug_tool", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.mai1.fee177.exp1.FeedTabGuideDebugExperiment$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = FeedTabGuideDebugExperiment.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
