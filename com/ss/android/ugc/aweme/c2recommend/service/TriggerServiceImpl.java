package com.ss.android.ugc.aweme.c2recommend.service;

import com.ss.android.ugc.aweme.ability.IC2RecommendTriggerService;
import com.ss.android.ugc.aweme.c2recommend.entrance.guide.C2RecommendTrigger;

/* loaded from: classes42.dex */
public final class TriggerServiceImpl implements IC2RecommendTriggerService {
    public static volatile TriggerServiceImpl LIZ;

    public static TriggerServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (TriggerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TriggerServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ability.IC2RecommendTriggerService
    public final C2RecommendTrigger LIZ() {
        return C2RecommendTrigger.LIZ;
    }
}
