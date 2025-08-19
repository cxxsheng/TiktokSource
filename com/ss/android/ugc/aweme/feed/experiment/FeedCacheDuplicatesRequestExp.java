package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@ABKey("feed_cache_duplicates_request_ab")
/* loaded from: classes17.dex */
public final class FeedCacheDuplicatesRequestExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));

    public static boolean LIZ(List list) {
        String aid;
        FeedCacheLoader.LIZ.getClass();
        String strLJFF = FeedCacheLoader.LJFF();
        if (strLJFF != null && strLJFF.length() > 0 && list != null && list.size() == 1) {
            Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull(list);
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, strLJFF)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
