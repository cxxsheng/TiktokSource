package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("applog_cache_config_opt")
/* loaded from: classes.dex */
public final class AppLogEventCacheOptConfigExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<ApplogCacheConfig>() { // from class: com.ss.android.ugc.aweme.experiment.AppLogEventCacheOptConfigExperiment$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ApplogCacheConfig invoke() {
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = AppLogEventCacheOptConfigExperiment.LIZ;
                String strLJFF = c385001UvLJ.LJFF("applog_cache_config_opt", "com/ss/android/ugc/aweme/experiment/AppLogEventCacheOptConfigExperiment", "", "default");
                if (strLJFF != null && strLJFF.length() > 0) {
                    return (ApplogCacheConfig) GsonUtil.getGson().fromJson(strLJFF, ApplogCacheConfig.class);
                }
                return new ApplogCacheConfig();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.AppLogEventCacheOptConfigExperiment$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return new ApplogCacheConfig();
            }
        }
    });
}
