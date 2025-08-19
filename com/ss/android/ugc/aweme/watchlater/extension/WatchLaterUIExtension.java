package com.ss.android.ugc.aweme.watchlater.extension;

import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceExperiment;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.watchlater.ui.bottombar.WatchLaterBottomUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WatchLaterUIExtension extends DetailFeedUIExtension<FeedParam> {
    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        if (Intrinsics.areEqual(getFeedParam().getEventType(), "watch_later_recommend")) {
            return new DetailUIConfig();
        }
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        detailUIConfig.LIZ = Boolean.FALSE;
        if (FollowUpPlaybackSequenceExperiment.LIZIZ() && FollowUpPlaybackSequenceExperiment.LIZJ() != 1) {
            return detailUIConfig;
        }
        detailUIConfig.setEnableAutoPlay(Boolean.TRUE);
        return detailUIConfig;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule bottomUIModule(int i) {
        if (Intrinsics.areEqual(getFeedParam().getEventType(), "watch_later_recommend")) {
            return null;
        }
        return new WatchLaterBottomUIModule(i, getDetailFeedContext());
    }
}
