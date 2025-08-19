package com.ss.android.ugc.aweme.experiment;

import X.C01RK;
import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("restart_app_opt_ab")
/* loaded from: classes.dex */
public final class AppRestartOptAB {

    @Group(isDefault = true)
    public static final C01RK LIZ = new C01RK(-1, -1, -1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AppRestartOptAB$config$2) new Function0<C01RK>() { // from class: com.ss.android.ugc.aweme.experiment.AppRestartOptAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01RK invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            C01RK c01rk = AppRestartOptAB.LIZ;
            C01RK c01rk2 = (C01RK) c385001UvLJ.LJII("restart_app_opt_ab", "com/ss/android/ugc/aweme/experiment/AppRestartOptAB", C01RK.class, c01rk, "ExpGroup2");
            if (c01rk2 == null) {
                C01RK c01rk3 = AppRestartOptAB.LIZ;
                return c01rk;
            }
            return c01rk2;
        }
    });
}
