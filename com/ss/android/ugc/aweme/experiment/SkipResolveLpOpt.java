package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("skip_resolve_lp_opt")
/* loaded from: classes.dex */
public final class SkipResolveLpOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SkipResolveLpOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.SkipResolveLpOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "skip_resolve_lp_opt", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.SkipResolveLpOpt$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = SkipResolveLpOpt.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
