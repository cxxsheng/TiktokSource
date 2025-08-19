package com.ss.android.ugc.aweme.xbridge.experiment;

import X.C385001Uv;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("permission_load_opt")
/* loaded from: classes.dex */
public final class PermissionLoadOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PermissionLoadOptExperiment$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.xbridge.experiment.PermissionLoadOptExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zLIZ = false;
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = PermissionLoadOptExperiment.LIZ;
                zLIZ = c385001UvLJ.LIZ("permission_load_opt", "com/ss/android/ugc/aweme/xbridge/experiment/PermissionLoadOptExperiment", "default", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xb.ex.PermissionLoadOptExperiment$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                Lazy lazy2 = PermissionLoadOptExperiment.LIZ;
            }
            return Boolean.valueOf(zLIZ);
        }
    });
}
