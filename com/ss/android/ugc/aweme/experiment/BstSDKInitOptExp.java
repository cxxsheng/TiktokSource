package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("init_bst_sdk_opt")
/* loaded from: classes.dex */
public final class BstSDKInitOptExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BstSDKInitOptExp$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.BstSDKInitOptExp$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = BstSDKInitOptExp.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "init_bst_sdk_opt", "com/ss/android/ugc/aweme/experiment/BstSDKInitOptExp", "ExpGroup2"));
        }
    });

    @JvmStatic
    public static final boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
