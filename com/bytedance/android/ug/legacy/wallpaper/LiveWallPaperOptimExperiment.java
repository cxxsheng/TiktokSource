package com.bytedance.android.ug.legacy.wallpaper;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("live_wall_paper_optim")
/* loaded from: classes.dex */
public final class LiveWallPaperOptimExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LiveWallPaperOptimExperiment$enable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ug.legacy.wallpaper.LiveWallPaperOptimExperiment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "live_wall_paper_optim", 31744, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.wal1.LiveWallPaperOptimExperiment$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
