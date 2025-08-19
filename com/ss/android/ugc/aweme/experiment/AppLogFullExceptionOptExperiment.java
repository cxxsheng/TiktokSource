package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("applog_full_exception_opt")
/* loaded from: classes.dex */
public final class AppLogFullExceptionOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.AppLogFullExceptionOptExperiment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = AppLogFullExceptionOptExperiment.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("applog_full_exception_opt", "com/ss/android/ugc/aweme/experiment/AppLogFullExceptionOptExperiment", "default", false));
        }
    });
}
