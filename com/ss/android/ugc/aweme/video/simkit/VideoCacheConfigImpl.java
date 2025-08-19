package com.ss.android.ugc.aweme.video.simkit;

import com.aweme.storage.FileCacheManagerServiceImpl;
import com.ss.android.ugc.playerkit.cache.DefaultVideoCacheConfig;

/* loaded from: classes36.dex */
public class VideoCacheConfigImpl extends DefaultVideoCacheConfig {
    @Override // com.ss.android.ugc.playerkit.cache.DefaultVideoCacheConfig, com.ss.android.ugc.playerkit.cache.IVideoCacheConfig
    public boolean isDeepCleanDowngrade() {
        return FileCacheManagerServiceImpl.LJIIJ().isDeepCleanDowngrade();
    }
}
