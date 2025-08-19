package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab.FeedFreeRideConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab.FeedFreeRideConfigAB;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.migrate.FeedSequenceAB;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideConfigProvider;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes12.dex */
public final class FeedFreeRideConfigProvider implements FreeRideConfigProvider {
    public static FeedFreeRideConfigProvider LIZ() {
        return new FeedFreeRideConfigProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideConfigProvider
    public final List<FreeRideConfig> getConfigs() {
        Collection<FreeRideConfig> collectionValues;
        List<FreeRideConfig> list;
        if (!FeedSequenceAB.LIZ()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        Map<String, FreeRideConfig> configMap = ((FeedFreeRideConfig) FeedFreeRideConfigAB.LIZIZ.getValue()).getConfigMap();
        if (configMap == null || (collectionValues = configMap.values()) == null || (list = CollectionsKt___CollectionsKt.toList(collectionValues)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }
}
