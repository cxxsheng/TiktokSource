package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_flush_history_session_ab")
/* loaded from: classes.dex */
public final class AppLogFlushHistoryAB {

    @Group(isDefault = true, value = "默认关闭")
    public static final AppLogFlushHistoryConfig LIZ = new AppLogFlushHistoryConfig(false, 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AppLogFlushHistoryAB$config$2) new Function0<AppLogFlushHistoryConfig>() { // from class: com.ss.android.ugc.aweme.experiment.AppLogFlushHistoryAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ AppLogFlushHistoryConfig invoke() {
            AppLogFlushHistoryConfig appLogFlushHistoryConfig = (AppLogFlushHistoryConfig) C385001Uv.LJ("ab_repo_cold_boot").LJII("applog_flush_history_session_ab", "com/ss/android/ugc/aweme/experiment/AppLogFlushHistoryAB", AppLogFlushHistoryConfig.class, AppLogFlushHistoryAB.LIZ, "ExpGroup2");
            if (appLogFlushHistoryConfig == null) {
                return new AppLogFlushHistoryConfig(false, 0, 0L);
            }
            return appLogFlushHistoryConfig;
        }
    });
}
