package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.common.util.ToolUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;

@ABKey("launch_config_task_opt_3030")
/* loaded from: classes50.dex */
public final class LaunchConfigTaskOptExperiment3030 {
    public static volatile boolean LJFF;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LaunchConfigTaskOptExperiment3030$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.LaunchConfigTaskOptExperiment3030$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int iLIZJ = 0;
            if (ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = LaunchConfigTaskOptExperiment3030.LIZ;
                iLIZJ = c385001UvLJ.LIZJ(0, "launch_config_task_opt_3030", "com/ss/android/ugc/aweme/experiment/LaunchConfigTaskOptExperiment3030", "default");
            }
            return Integer.valueOf(iLIZJ);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(231));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(233));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(232));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(234));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(235));

    public static boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static int LIZIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZJ() {
        if (LIZ() && !LJFF && (LIZIZ() & 16) > 0) {
            return true;
        }
        return false;
    }
}
