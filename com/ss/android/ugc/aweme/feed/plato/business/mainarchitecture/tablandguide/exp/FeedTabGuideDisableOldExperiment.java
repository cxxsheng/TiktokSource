package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("hp_disable_old_tab_jump_guide")
/* loaded from: classes.dex */
public final class FeedTabGuideDisableOldExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedTabGuideDisableOldExperiment$enabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabGuideDisableOldExperiment$enabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "hp_disable_old_tab_jump_guide", 31744, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.mai1.tab4.exp1.FeedTabGuideDisableOldExperiment$enabled$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = FeedTabGuideDisableOldExperiment.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
