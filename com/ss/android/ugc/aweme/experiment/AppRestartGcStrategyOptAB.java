package com.ss.android.ugc.aweme.experiment;

import X.C01RF;
import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("restart_app_gc_strategy_opt_ab")
/* loaded from: classes.dex */
public final class AppRestartGcStrategyOptAB {

    @Group(isDefault = true)
    public static final C01RF LIZ = new C01RF(UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AppRestartGcStrategyOptAB$config$2) new Function0<C01RF>() { // from class: com.ss.android.ugc.aweme.experiment.AppRestartGcStrategyOptAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01RF invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            C01RF c01rf = AppRestartGcStrategyOptAB.LIZ;
            C01RF c01rf2 = (C01RF) c385001UvLJ.LJII("restart_app_gc_strategy_opt_ab", "com/ss/android/ugc/aweme/experiment/AppRestartGcStrategyOptAB", C01RF.class, c01rf, "ExpGroup2");
            if (c01rf2 == null) {
                C01RF c01rf3 = AppRestartGcStrategyOptAB.LIZ;
                return c01rf;
            }
            return c01rf2;
        }
    });
}
