package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ad_bug_fix_switch")
/* loaded from: classes.dex */
public final class AdBugFixExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AdBugFixExperiment$enabled$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.experiment.AdBugFixExperiment$enabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "ad_bug_fix_switch", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.AdBugFixExperiment$enabled$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = AdBugFixExperiment.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
