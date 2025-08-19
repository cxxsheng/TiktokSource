package com.ss.android.ugc.aweme.trends.utils;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TrendsFeedTrackExtension extends C032S {
    public static volatile TrendsFeedTrackExtension LIZJ;
    public final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"trends_type", "trends_id", "trends_name"});
    public final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "video_play_finish", "play_time", "like", "follow", "share_video", "favourite_video", "post_comment"});

    public static TrendsFeedTrackExtension LJ() {
        if (LIZJ == null) {
            synchronized (TrendsFeedTrackExtension.class) {
                if (LIZJ == null) {
                    LIZJ = new TrendsFeedTrackExtension();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZIZ.contains(eventName);
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        FeedParam feedParamLJJ;
        HashMap<String, String> map;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (StringExtKt.isNotNullOrEmpty(aweme.duetOriginItemId)) {
            params.LIZJ(String.valueOf(aweme.getAid()), "duet_group_id", false, "default");
            params.LIZJ(String.valueOf(aweme.duetOriginItemId), "duet_original_group_id", false, "default");
        }
        C1068800doJ.LIZJ(params, "mv_id", AwemeUtilKt.LIZJ(aweme), "default");
        HashMap map2 = new HashMap();
        VideoItemParams videoItemParams = feedViewHolder.getVideoItemParams();
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null && (map = feedParamLJJ.logExtra) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (this.LIZ.contains(entry.getKey())) {
                    map2.put(entry.getKey(), entry.getValue());
                }
            }
        }
        C03B7.LJ(params, map2);
        if (!map2.containsKey("trends_type")) {
            params.LIZJ(TrendsDetailMobUtils.LJFF(aweme), "trends_type", false, "default");
        }
    }
}
