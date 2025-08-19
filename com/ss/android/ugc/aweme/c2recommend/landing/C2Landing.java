package com.ss.android.ugc.aweme.c2recommend.landing;

import X.C1BLA;
import X.C1BSF;
import com.ss.android.ugc.aweme.experiment.C2RecFeedSingleFeedBackStrategy;
import com.ss.android.ugc.aweme.main.landing.boot.interceptor.LandingStrategyProvider;

/* loaded from: classes12.dex */
public final class C2Landing implements LandingStrategyProvider {
    public static C2Landing LIZIZ() {
        return new C2Landing();
    }

    @Override // com.ss.android.ugc.aweme.main.landing.boot.interceptor.LandingStrategyProvider
    public final Class<? extends C1BSF> LIZ() {
        if (((Boolean) C2RecFeedSingleFeedBackStrategy.LIZ.getValue()).booleanValue() || !((Boolean) C2LandingExp.LIZ.getValue()).booleanValue()) {
            return null;
        }
        return C1BLA.class;
    }
}
