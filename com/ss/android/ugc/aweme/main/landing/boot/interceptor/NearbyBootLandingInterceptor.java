package com.ss.android.ugc.aweme.main.landing.boot.interceptor;

import X.C1BSI;
import X.C1DEZ;
import com.ss.android.ugc.aweme.main.landing.LandingStrategyType;
import com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NearbyBootLandingInterceptor implements C1BSI {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(371));

    @Override // X.C1BSI
    public final LandingStrategyType LJII() {
        return LandingStrategyType.NearbyBootLandingInterceptor;
    }

    @Override // X.C1BSI
    public final String LIZ(IBootLandingService landingService, C1DEZ c1dez) {
        Intrinsics.checkNotNullParameter(landingService, "landingService");
        if (((Boolean) this.LIZ.getValue()).booleanValue()) {
            return "NEARBY";
        }
        return null;
    }
}
