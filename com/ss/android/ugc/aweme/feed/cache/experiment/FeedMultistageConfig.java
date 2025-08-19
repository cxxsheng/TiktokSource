package com.ss.android.ugc.aweme.feed.cache.experiment;

import java.util.List;

/* loaded from: classes21.dex */
public final class FeedMultistageConfig {
    public final List<FeedCacheConfigItem> configs;

    public final List<FeedCacheConfigItem> getConfigs() {
        return this.configs;
    }

    public FeedMultistageConfig() {
        this(null);
    }

    public FeedMultistageConfig(List<FeedCacheConfigItem> list) {
        this.configs = list;
    }
}
