package com.ss.android.ugc.aweme.feed.cache.mob;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheAddMob;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedCacheInfoTraceExtension extends C032S {
    public static volatile FeedCacheInfoTraceExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "video_play_finish", "play_time", "click_comment_button", "enter_personal_detail", "like", "share_video", "favourite_video", "follow", "like_cancel", "enter_music_detail", "dislike"});

    public static FeedCacheInfoTraceExtension LJ() {
        if (LIZIZ == null) {
            synchronized (FeedCacheInfoTraceExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedCacheInfoTraceExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (!FeedCacheAddMob.LIZ()) {
            return false;
        }
        return this.LIZ.contains(eventName);
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        String str2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (!FeedCacheAddMob.LIZ()) {
            return;
        }
        FeedCacheLoader feedCacheLoader = FeedCacheLoader.LIZ;
        String aid = aweme.getAid();
        feedCacheLoader.getClass();
        if (FeedCacheLoader.LJIIJJI(aid)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        C1068800doJ.LIZ(params, "is_from_feed_cache", str2, InterfaceC1992507kW.LIZ);
    }
}
