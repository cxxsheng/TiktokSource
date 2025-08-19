package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.common.util.ToolUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("launch_config_task_opt_3270")
/* loaded from: classes.dex */
public final class LaunchConfigTaskOptExperiment3270 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LaunchConfigTaskOptExperiment3270$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.LaunchConfigTaskOptExperiment3270$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int iLIZJ = 0;
            if (ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = LaunchConfigTaskOptExperiment3270.LIZ;
                iLIZJ = c385001UvLJ.LIZJ(0, "launch_config_task_opt_3270", "com/ss/android/ugc/aweme/experiment/LaunchConfigTaskOptExperiment3270", "default");
            }
            return Integer.valueOf(iLIZJ);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((LaunchConfigTaskOptExperiment3270$optRegisterOpenSdkTt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.LaunchConfigTaskOptExperiment3270$optRegisterOpenSdkTt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Lazy lazy = LaunchConfigTaskOptExperiment3270.LIZ;
            boolean z = true;
            if ((((Number) LaunchConfigTaskOptExperiment3270.LIZ.getValue()).intValue() & 1) <= 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
