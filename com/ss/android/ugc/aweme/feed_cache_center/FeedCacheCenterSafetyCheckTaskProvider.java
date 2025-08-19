package com.ss.android.ugc.aweme.feed_cache_center;

import com.ss.android.ugc.aweme.discover.extensions.LegoTaskProvider;
import com.ss.android.ugc.aweme.lego.LegoTask;

/* loaded from: classes12.dex */
public final class FeedCacheCenterSafetyCheckTaskProvider implements LegoTaskProvider {
    public static volatile FeedCacheCenterSafetyCheckTaskProvider LIZIZ;

    public static FeedCacheCenterSafetyCheckTaskProvider LIZIZ() {
        if (LIZIZ == null) {
            synchronized (FeedCacheCenterSafetyCheckTaskProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedCacheCenterSafetyCheckTaskProvider();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.extensions.LegoTaskProvider
    public final LegoTask LIZ() {
        return new FeedCacheCenterSafetyCheckTask();
    }
}
