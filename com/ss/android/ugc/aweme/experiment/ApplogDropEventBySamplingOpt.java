package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("ApplogDropEventBySamplingOpt")
/* loaded from: classes.dex */
public final class ApplogDropEventBySamplingOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<ApplogDropEventBySamplingConfig>() { // from class: com.ss.android.ugc.aweme.experiment.ApplogDropEventBySamplingOpt$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ApplogDropEventBySamplingConfig invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            ApplogDropEventBySamplingConfig applogDropEventBySamplingConfig = ApplogDropEventBySamplingOpt.LIZIZ;
            ApplogDropEventBySamplingConfig applogDropEventBySamplingConfig2 = (ApplogDropEventBySamplingConfig) c385001UvLJ.LJII("ApplogDropEventBySamplingOpt", "com/ss/android/ugc/aweme/experiment/ApplogDropEventBySamplingOpt", ApplogDropEventBySamplingConfig.class, applogDropEventBySamplingConfig, "ExpGroup2");
            if (applogDropEventBySamplingConfig2 != null) {
                return applogDropEventBySamplingConfig2;
            }
            return applogDropEventBySamplingConfig;
        }
    });

    @Group(isDefault = true, value = "默认")
    public static final ApplogDropEventBySamplingConfig LIZIZ = new ApplogDropEventBySamplingConfig();
}
