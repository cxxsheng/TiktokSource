package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.common;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureConfigProvider;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureProviderConfig;
import java.util.List;

/* loaded from: classes12.dex */
public final class CommonLogFeatureConfigProvider implements LogFeatureConfigProvider {
    public static CommonLogFeatureConfigProvider LIZ() {
        return new CommonLogFeatureConfigProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureConfigProvider
    public final List<LogFeatureProviderConfig> getConfigs() {
        CommonLogFeatureConfigData commonLogFeatureConfigData = CommonLogFeatureConfigAB.LIZ;
        return (List) CommonLogFeatureConfigAB.LIZIZ.getValue();
    }
}
