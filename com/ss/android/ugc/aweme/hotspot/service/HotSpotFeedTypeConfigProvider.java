package com.ss.android.ugc.aweme.hotspot.service;

import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfigProvider;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class HotSpotFeedTypeConfigProvider implements FeedTypeConfigProvider {
    public static volatile HotSpotFeedTypeConfigProvider LIZ;

    public static HotSpotFeedTypeConfigProvider LIZ() {
        if (LIZ == null) {
            synchronized (HotSpotFeedTypeConfigProvider.class) {
                if (LIZ == null) {
                    LIZ = new HotSpotFeedTypeConfigProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfigProvider
    public final List<FeedTypeConfig> getConfigs() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
