package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.common;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideConfigProvider;
import java.util.List;

/* loaded from: classes12.dex */
public final class CommonFreeRideConfigProvider implements FreeRideConfigProvider {
    public static CommonFreeRideConfigProvider LIZ() {
        return new CommonFreeRideConfigProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideConfigProvider
    public final List<FreeRideConfig> getConfigs() {
        CommonFreeRideConfigData commonFreeRideConfigData = CommonFreeRideConfigAB.LIZ;
        return (List) CommonFreeRideConfigAB.LIZIZ.getValue();
    }
}
