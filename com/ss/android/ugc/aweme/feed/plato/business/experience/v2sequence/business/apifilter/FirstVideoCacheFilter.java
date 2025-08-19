package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.apifilter;

import X.C8185031o;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.CustomFreeRideFilter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FirstVideoCacheFilter implements CustomFreeRideFilter {
    public final String LIZIZ = "first_video_cache";

    public static FirstVideoCacheFilter LIZIZ() {
        return new FirstVideoCacheFilter();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.CustomFreeRideFilter
    public final String getKey() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.CustomFreeRideFilter
    public final boolean LIZ(C8185031o context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FeedCacheLoader.LIZ.getClass();
        return FeedCacheLoader.LJI(true);
    }
}
