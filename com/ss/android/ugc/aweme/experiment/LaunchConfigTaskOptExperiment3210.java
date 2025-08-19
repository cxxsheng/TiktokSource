package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.common.util.ToolUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;

@ABKey("launch_config_task_opt_3210")
/* loaded from: classes50.dex */
public final class LaunchConfigTaskOptExperiment3210 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LaunchConfigTaskOptExperiment3210$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.LaunchConfigTaskOptExperiment3210$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int iLIZJ = 0;
            if (ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = LaunchConfigTaskOptExperiment3210.LIZ;
                iLIZJ = c385001UvLJ.LIZJ(0, "launch_config_task_opt_3210", "com/ss/android/ugc/aweme/experiment/LaunchConfigTaskOptExperiment3210", "default");
            }
            return Integer.valueOf(iLIZJ);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(247));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(248));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(251));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(245));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(252));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(246));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(249));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(250));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
