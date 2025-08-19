package com.ss.android.ugc.aweme.playlet.feed.bottom;

import X.C817500VvN;
import com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager;
import com.ss.android.ugc.aweme.feed.adapter.ForwardFeedReversionVideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesInnerFirstFrameOptimizeExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PlayletVideoViewHolder extends ForwardFeedReversionVideoViewHolder {
    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final AsyncQUIManager LJJJJIZL() {
        return new C817500VvN();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onDestroyView() {
        AsyncQUIManager asyncQUIManager = this.f9781X;
        Intrinsics.checkNotNull(asyncQUIManager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.playlet.optimize.PlayletAsyncQUIManager");
        ((C817500VvN) asyncQUIManager).LJII();
        super.onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final FeedRootModuleConfig LJJJIL() {
        boolean z;
        FeedRootModuleConfig feedRootModuleConfigLJJJIL = super.LJJJIL();
        boolean z2 = true;
        if (SeriesInnerFirstFrameOptimizeExperiment.LIZ().LJII() && Intrinsics.areEqual(this.eventType, "playlet")) {
            z = true;
        } else {
            z = false;
        }
        feedRootModuleConfigLJJJIL.LJJIJL = z;
        if (!SeriesInnerFirstFrameOptimizeExperiment.LIZ().LJIIIIZZ() || !Intrinsics.areEqual(this.eventType, "playlet")) {
            z2 = false;
        }
        feedRootModuleConfigLJJJIL.LJJIJIL = z2;
        Intrinsics.checkNotNull(feedRootModuleConfigLJJJIL);
        return feedRootModuleConfigLJJJIL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletVideoViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.ForwardFeedReversionVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        super.bind(aweme, i);
        this.f9781X.LJI = i;
    }
}
