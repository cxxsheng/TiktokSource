package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("download_sdk_multi_process_mode")
/* loaded from: classes.dex */
public final class DownloadMultiProcessModeOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DownloadMultiProcessModeOpt$opt$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.DownloadMultiProcessModeOpt$opt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int iLIZJ = 0;
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = DownloadMultiProcessModeOpt.LIZ;
                iLIZJ = c385001UvLJ.LIZJ(0, "download_sdk_multi_process_mode", "com/ss/android/ugc/aweme/experiment/DownloadMultiProcessModeOpt", "default");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.DownloadMultiProcessModeOpt$opt$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy2 = DownloadMultiProcessModeOpt.LIZ;
            }
            return Integer.valueOf(iLIZJ);
        }
    });
}
