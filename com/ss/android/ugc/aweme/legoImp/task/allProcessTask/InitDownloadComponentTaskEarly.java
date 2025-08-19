package com.ss.android.ugc.aweme.legoImp.task.allProcessTask;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("init_download_component_task_early")
/* loaded from: classes.dex */
public final class InitDownloadComponentTaskEarly {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((InitDownloadComponentTaskEarly$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.legoImp.task.allProcessTask.InitDownloadComponentTaskEarly$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = InitDownloadComponentTaskEarly.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("init_download_component_task_early", "com/ss/android/ugc/aweme/legoImp/task/allProcessTask/InitDownloadComponentTaskEarly", "default", false));
        }
    });
}
