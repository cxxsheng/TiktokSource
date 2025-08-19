package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("app_monitor_opt_v2")
/* loaded from: classes.dex */
public final class AppMonitorOptV2AB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AppMonitorOptV2AB$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.AppMonitorOptV2AB$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = AppMonitorOptV2AB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("app_monitor_opt_v2", "com/ss/android/ugc/aweme/experiment/AppMonitorOptV2AB", "default", true));
        }
    });
}
