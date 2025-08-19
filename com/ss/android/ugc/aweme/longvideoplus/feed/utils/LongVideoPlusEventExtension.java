package com.ss.android.ugc.aweme.longvideoplus.feed.utils;

import X.C032S;
import X.C03B7;
import X.C1025120cfr;
import X.C2377209Db;
import X.C840603Ab;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LongVideoPlusEventExtension extends C032S {
    public static volatile LongVideoPlusEventExtension LIZLLL;
    public final String LIZ = "is_highlight_info";
    public final String LIZIZ = "is_cover_info";
    public final Set<String> LIZJ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "video_play_finish", "play_time"});

    public static LongVideoPlusEventExtension LJ() {
        if (LIZLLL == null) {
            synchronized (LongVideoPlusEventExtension.class) {
                if (LIZLLL == null) {
                    LIZLLL = new LongVideoPlusEventExtension();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZJ.contains(eventName);
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        C1025120cfr c1025120cfr;
        C2377209Db c2377209DbLIZ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        VideoItemParams videoItemParams = feedViewHolder.getVideoItemParams();
        if (videoItemParams == null || (c1025120cfr = videoItemParams.feedItemFragment) == null || (c2377209DbLIZ = C840603Ab.LIZ(c1025120cfr)) == null) {
            return;
        }
        params.LIZJ(Integer.valueOf(c2377209DbLIZ.d ? 1 : 0), this.LIZ, false, "default");
        params.LIZJ(Integer.valueOf(c2377209DbLIZ.e ? 1 : 0), this.LIZIZ, false, "default");
    }
}
