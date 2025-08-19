package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.common;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.process.ProcessedFeatureConfigProvider;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.process.ProcessedFeatureProviderConfig;
import java.util.List;

/* loaded from: classes12.dex */
public final class CommonProcessFeatureConfigProvider implements ProcessedFeatureConfigProvider {
    public static CommonProcessFeatureConfigProvider LIZ() {
        return new CommonProcessFeatureConfigProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.process.ProcessedFeatureConfigProvider
    public final List<ProcessedFeatureProviderConfig> getConfigs() {
        CommonProcessConfig commonProcessConfig = ProcessedFeatureConfigAB.LIZ;
        return (List) ProcessedFeatureConfigAB.LIZIZ.getValue();
    }
}
