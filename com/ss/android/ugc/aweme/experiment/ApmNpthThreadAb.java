package com.ss.android.ugc.aweme.experiment;

import X.C2319031FjG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("work_thread_apm_npth")
/* loaded from: classes.dex */
public final class ApmNpthThreadAb {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.ApmNpthThreadAb$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i;
            if (C2319031FjG.LJ()) {
                i = 1;
            } else {
                i = 0;
                try {
                    i = Keva.getRepo("ab_repo_cold_boot").getInt("work_thread_apm_npth_key", 0);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.ApmNpthThreadAb$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            return Integer.valueOf(i);
        }
    });
}
