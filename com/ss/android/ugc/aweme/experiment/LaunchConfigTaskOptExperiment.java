package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.common.util.ToolUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;

@ABKey("launch_config_task_opt")
/* loaded from: classes50.dex */
public final class LaunchConfigTaskOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LaunchConfigTaskOptExperiment$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.LaunchConfigTaskOptExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int iLIZJ = 0;
            if (ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = LaunchConfigTaskOptExperiment.LIZ;
                iLIZJ = c385001UvLJ.LIZJ(0, "launch_config_task_opt", "com/ss/android/ugc/aweme/experiment/LaunchConfigTaskOptExperiment", "default");
            }
            return Integer.valueOf(iLIZJ);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(218));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(223));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(225));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(219));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(229));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(220));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(226));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(227));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(228));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(230));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(222));
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(224));
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(221));

    public static boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static int LIZIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
