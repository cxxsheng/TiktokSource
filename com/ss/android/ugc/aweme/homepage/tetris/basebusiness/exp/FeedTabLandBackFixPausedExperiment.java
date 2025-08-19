package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("hp_feed_tab_land_back_fix_paused")
/* loaded from: classes.dex */
public final class FeedTabLandBackFixPausedExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedTabLandBackFixPausedExperiment$enabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.homepage.tetris.basebusiness.exp.FeedTabLandBackFixPausedExperiment$enabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "hp_feed_tab_land_back_fix_paused", 31744, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tet.bas8.exp1.FeedTabLandBackFixPausedExperiment$enabled$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = FeedTabLandBackFixPausedExperiment.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
