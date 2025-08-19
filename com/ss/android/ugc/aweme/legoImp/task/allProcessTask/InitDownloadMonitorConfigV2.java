package com.ss.android.ugc.aweme.legoImp.task.allProcessTask;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("init_download_monitor_config_v2")
/* loaded from: classes.dex */
public final class InitDownloadMonitorConfigV2 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((InitDownloadMonitorConfigV2$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.legoImp.task.allProcessTask.InitDownloadMonitorConfigV2$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = InitDownloadMonitorConfigV2.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("init_download_monitor_config_v2", "com/ss/android/ugc/aweme/legoImp/task/allProcessTask/InitDownloadMonitorConfigV2", "default", false));
        }
    });
}
