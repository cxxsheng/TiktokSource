package com.ss.android.ugc.aweme.ab;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("alog_executor_opt")
/* loaded from: classes.dex */
public final class ALogExecutorOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ab.ALogExecutorOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int iLIZJ = 0;
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = ALogExecutorOpt.LIZ;
                iLIZJ = c385001UvLJ.LIZJ(0, "alog_executor_opt", "com/ss/android/ugc/aweme/ab/ALogExecutorOpt", "ExpGroup1");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.ALogExecutorOpt$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Integer.valueOf(iLIZJ);
        }
    });
}
