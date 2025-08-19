package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("enable_cold_boot_get_light_location")
/* loaded from: classes21.dex */
public final class ColdBootLightLocateOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(617));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(616));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(618));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(619));

    public static final int LIZ() {
        return ((Number) LIZLLL.getValue()).intValue();
    }

    public static void LIZIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeInt("cold_boot_get_light_location", C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "enable_cold_boot_get_light_location", "com/ss/android/ugc/aweme/experiment/ColdBootLightLocateOptAB", "default"));
    }
}
