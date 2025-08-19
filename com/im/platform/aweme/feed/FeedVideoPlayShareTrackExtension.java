package com.im.platform.aweme.feed;

import X.C032S;
import X.C03B7;
import X.C16EO;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedVideoPlayShareTrackExtension extends C032S {
    public static volatile FeedVideoPlayShareTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "video_play_finish", "play_time"});

    public static FeedVideoPlayShareTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (FeedVideoPlayShareTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedVideoPlayShareTrackExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        FeedParam feedParamLJJ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        VideoItemParams videoItemParams = feedViewHolder.getVideoItemParams();
        if (videoItemParams != null) {
            feedParamLJJ = videoItemParams.LJJ();
        } else {
            feedParamLJJ = null;
        }
        String strLJIILJJIL = C16EO.LJIILJJIL(aweme, feedParamLJJ);
        if (!TextUtils.isEmpty(strLJIILJJIL)) {
            params.LIZJ(strLJIILJJIL, "share_id", false, "default");
        }
    }
}
