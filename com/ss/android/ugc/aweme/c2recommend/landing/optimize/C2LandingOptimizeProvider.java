package com.ss.android.ugc.aweme.c2recommend.landing.optimize;

import X.C1BLB;
import X.C1BSF;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB;
import com.ss.android.ugc.aweme.main.landing.boot.interceptor.LandingStrategyProvider;

/* loaded from: classes42.dex */
public final class C2LandingOptimizeProvider implements LandingStrategyProvider {
    public static C2LandingOptimizeProvider LIZIZ() {
        return new C2LandingOptimizeProvider();
    }

    @Override // com.ss.android.ugc.aweme.main.landing.boot.interceptor.LandingStrategyProvider
    public final Class<? extends C1BSF> LIZ() {
        if (NewUserFirstLaunchOptAB.LIZIZ()) {
            return null;
        }
        C2LandingOptimizeStrategy.LIZIZ();
        if (C2LandingOptimizeExp.LIZ()) {
            C2RecommendPreRenderAb.LIZ.getClass();
            if (((Boolean) C2RecommendPreRenderAb.LJII.getValue()).booleanValue() && C2LandingOptimizeStrategy.LIZJ().getBoolean("last_exit_in_c2", false) && C2LandingOptimizeStrategy.LIZJ().getBoolean("enter_effective_status", false) && ComplianceServiceProvider.businessService().isPersonalRecommendOn() && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                return C1BLB.class;
            }
        }
        return null;
    }
}
