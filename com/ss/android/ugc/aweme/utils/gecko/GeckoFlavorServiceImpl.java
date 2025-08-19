package com.ss.android.ugc.aweme.utils.gecko;

import com.ss.android.ugc.aweme.utils.gecko.GeckoOnDemandExperiment;

/* loaded from: classes40.dex */
public final class GeckoFlavorServiceImpl implements IGeckoFlavorService {
    public static volatile GeckoFlavorServiceImpl LIZ;

    public static GeckoFlavorServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (GeckoFlavorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new GeckoFlavorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.utils.gecko.IGeckoFlavorService
    public final GeckoOnDemandExperiment.GeckoOnDemandExperimentsType getType() {
        return new GeckoOnDemandExperiment.GeckoOnDemandExperimentsType();
    }
}
