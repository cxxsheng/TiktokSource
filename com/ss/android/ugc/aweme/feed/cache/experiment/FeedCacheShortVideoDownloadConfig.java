package com.ss.android.ugc.aweme.feed.cache.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

@ABKey("feed_cache_short_video_duration_config")
/* loaded from: classes21.dex */
public final class FeedCacheShortVideoDownloadConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(819));

    public static boolean LIZ(Aweme aweme) {
        Video video;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Lazy lazy = LIZ;
        if (((Number) lazy.getValue()).intValue() == -1 || (video = aweme.getVideo()) == null || video.getDuration() >= ((Number) lazy.getValue()).intValue()) {
            return false;
        }
        return true;
    }
}
