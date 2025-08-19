package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab.FeedFreeRideApiConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab.FeedFreeRideApiConfigAB;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideApiConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideApiConfigProvider;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes12.dex */
public final class FeedFreeRideApiConfigProvider implements FreeRideApiConfigProvider {
    public static FeedFreeRideApiConfigProvider LIZ() {
        return new FeedFreeRideApiConfigProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideApiConfigProvider
    public final Map<String, FreeRideApiConfig> getConfigs() {
        FeedFreeRideApiConfig feedFreeRideApiConfig = FeedFreeRideApiConfigAB.LIZ;
        Map<String, FreeRideApiConfig> configMap = ((FeedFreeRideApiConfig) FeedFreeRideApiConfigAB.LIZIZ.getValue()).getConfigMap();
        if (configMap == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return configMap;
    }
}
