package com.ss.android.ugc.aweme.feed.foldfeed;

import X.C032S;
import X.C03B7;
import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FamiliarFoldFeedMobTrackExtension extends C032S {
    public static volatile FamiliarFoldFeedMobTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "video_play_finish", "play_time", "like", "post_comment"});

    public static FamiliarFoldFeedMobTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (FamiliarFoldFeedMobTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FamiliarFoldFeedMobTrackExtension();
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
        if (true == SettingsManager.getInstance().getBooleanValue("familiar_feed_fold_feed_enable", false)) {
            VideoItemParams videoItemParams = feedViewHolder.getVideoItemParams();
            if (videoItemParams != null) {
                feedParamLJJ = videoItemParams.LJJ();
            } else {
                feedParamLJJ = null;
            }
            if ((feedParamLJJ instanceof FamiliarFoldFeedParam) && TextUtils.equals("homepage_familiar", str)) {
                params.LIZJ(1, "is_homepage_familiar_folder", false, "default");
            }
        }
    }
}
