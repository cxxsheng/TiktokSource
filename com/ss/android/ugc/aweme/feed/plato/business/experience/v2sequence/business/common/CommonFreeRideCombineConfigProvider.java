package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.common;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideCombineConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideCombineConfigProvider;
import java.util.Map;

/* loaded from: classes12.dex */
public final class CommonFreeRideCombineConfigProvider implements FreeRideCombineConfigProvider {
    public static CommonFreeRideCombineConfigProvider LIZ() {
        return new CommonFreeRideCombineConfigProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideCombineConfigProvider
    public final Map<String, FreeRideCombineConfig> getConfigs() {
        CommonFreeRideCombineConfigData commonFreeRideCombineConfigData = CommonFreeRideCombineConfigAB.LIZ;
        return ((CommonFreeRideCombineConfigData) CommonFreeRideCombineConfigAB.LIZIZ.getValue()).getConfigMap();
    }
}
