package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("interceptor_feed_request_insert_light_location")
/* loaded from: classes21.dex */
public final class ColdBootLightLocateOptimizeOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(625));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(624));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(623));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(621));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(622));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(620));

    public static final int LIZ() {
        return ((Number) LJFF.getValue()).intValue();
    }

    public static void LIZIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeInt("request_insert_light_location", C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "interceptor_feed_request_insert_light_location", "com/ss/android/ugc/aweme/experiment/ColdBootLightLocateOptimizeOptAB", "default"));
    }
}
