package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("turbo_init_with_jato_opt_ab")
/* loaded from: classes.dex */
public final class TurboInitWithJatoOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TurboInitWithJatoOptAB$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.TurboInitWithJatoOptAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zLIZ = false;
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = TurboInitWithJatoOptAB.LIZ;
                zLIZ = c385001UvLJ.LIZ("turbo_init_with_jato_opt_ab", "com/ss/android/ugc/aweme/experiment/TurboInitWithJatoOptAB", "default", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.TurboInitWithJatoOptAB$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(zLIZ);
        }
    });
}
