package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.keva.KevaPreloadHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("keva_disable_preload_ab")
/* loaded from: classes.dex */
public final class KevaDisablePreloadAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((KevaDisablePreloadAB$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.KevaDisablePreloadAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = KevaDisablePreloadAB.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(1, "keva_disable_preload_ab", "com/ss/android/ugc/aweme/experiment/KevaDisablePreloadAB", "default"));
        }
    });

    public static boolean LIZ() {
        if (KevaPreloadHolder.isRepoPreloadEnable() && ((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
