package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("fresco_init_opt")
/* loaded from: classes.dex */
public final class FrescoInitOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FrescoInitOpt$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.FrescoInitOpt$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FrescoInitOpt.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("fresco_init_opt", "com/ss/android/ugc/aweme/experiment/FrescoInitOpt", "default", false));
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
