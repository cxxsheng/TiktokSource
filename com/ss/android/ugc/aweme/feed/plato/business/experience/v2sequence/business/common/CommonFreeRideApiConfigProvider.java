package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.common;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideApiConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideApiConfigProvider;
import java.util.Map;

/* loaded from: classes12.dex */
public final class CommonFreeRideApiConfigProvider implements FreeRideApiConfigProvider {
    public static CommonFreeRideApiConfigProvider LIZ() {
        return new CommonFreeRideApiConfigProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideApiConfigProvider
    public final Map<String, FreeRideApiConfig> getConfigs() {
        CommonFreeRideApiConfigData commonFreeRideApiConfigData = CommonFreeRideApiConfigAB.LIZ;
        return ((CommonFreeRideApiConfigData) CommonFreeRideApiConfigAB.LIZIZ.getValue()).getConfigMap();
    }
}
