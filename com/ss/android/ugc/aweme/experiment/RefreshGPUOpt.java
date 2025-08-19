package com.ss.android.ugc.aweme.experiment;

import X.C2319031FjG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("l_refresh_gpu_opt_1")
/* loaded from: classes.dex */
public final class RefreshGPUOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.RefreshGPUOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i = 1;
            if (C2319031FjG.LJ()) {
                Lazy lazy = RefreshGPUOpt.LIZ;
            } else {
                int intValue = 0;
                try {
                    intValue = ABManager.getInstance().getIntValue(true, "l_refresh_gpu_opt_1", 31744, 0);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.RefreshGPUOpt$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Lazy lazy2 = RefreshGPUOpt.LIZ;
                }
                i = intValue;
            }
            return Integer.valueOf(i);
        }
    });
}
