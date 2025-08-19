package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("dex2oat_fail_file_check_enable_ab")
/* loaded from: classes.dex */
public final class Dex2OatFailFileCheckEnableAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((Dex2OatFailFileCheckEnableAB$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.Dex2OatFailFileCheckEnableAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zLIZ = false;
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = Dex2OatFailFileCheckEnableAB.LIZ;
                zLIZ = c385001UvLJ.LIZ("dex2oat_fail_file_check_enable_ab", "com/ss/android/ugc/aweme/experiment/Dex2OatFailFileCheckEnableAB", "default", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.Dex2OatFailFileCheckEnableAB$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(zLIZ);
        }
    });
}
