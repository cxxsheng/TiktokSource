package com.ss.android.ugc.aweme.playlet.feed.recommend;

import X.C0LMC;
import X.C1351240l9r;
import X.C817500VvN;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager;
import com.ss.android.ugc.aweme.feed.adapter.ForwardFeedReversionVideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.playlet.lynx_payment.SeriesPaymentAnniexModule;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PlayletAnniexViewHolder extends ForwardFeedReversionVideoViewHolder {
    public Aweme n4;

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
        int i = this.H1.LIZIZ;
        String eventType = this.eventType;
        Intrinsics.checkNotNullExpressionValue(eventType, "eventType");
        FeedRootModuleConfig feedRootModuleConfig = new FeedRootModuleConfig(i, eventType, getViewHolderType(), null, 139008);
        feedRootModuleConfig.setShowCommentModule(false);
        feedRootModuleConfig.setShowDiggModule(false);
        feedRootModuleConfig.setShowFeedTitleModule(false);
        feedRootModuleConfig.setShowMusicCoverModule(false);
        feedRootModuleConfig.setShowShareModule(false);
        feedRootModuleConfig.setShowAvatarModule(false);
        feedRootModuleConfig.setShowAutoPlayModule(false);
        feedRootModuleConfig.setShowCocreatorModule(false);
        feedRootModuleConfig.setShowCollectModule(false);
        feedRootModuleConfig.setShowDislikeModule(false);
        feedRootModuleConfig.setShowVideoRedPackTagModule(false);
        feedRootModuleConfig.setShowVideoDescModule(false);
        feedRootModuleConfig.setShowPhotosLeftGenericModule(false);
        return feedRootModuleConfig;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIL(View view) {
        super.LJJIL(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletAnniexViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.ForwardFeedReversionVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        C1351240l9r c1351240l9r;
        C0LMC c0lmc;
        super.bind(aweme, i);
        if (this.N >= 1) {
            Fragment parentFragment = getVideoItemParams().feedItemFragment.getParentFragment();
            Aweme item = null;
            if ((parentFragment instanceof SeriesVideoPlayDetailPageFragment) && (c1351240l9r = (C1351240l9r) parentFragment) != null && (c0lmc = c1351240l9r.u) != null) {
                item = c0lmc.getItem(this.N - 1);
            }
            this.n4 = item;
        }
        AsyncQUIManager asyncQUIManager = this.f9781X;
        if (asyncQUIManager != null) {
            FrameLayout mRootView = this.C;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            SeriesPaymentAnniexModule seriesPaymentAnniexModule = new SeriesPaymentAnniexModule(mRootView, this.n4);
            Context mContext = this.I;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            asyncQUIManager.LIZ.init((QUIModule) seriesPaymentAnniexModule, mContext, false);
        }
        AsyncQUIManager asyncQUIManager2 = this.f9781X;
        if (asyncQUIManager2 != null) {
            asyncQUIManager2.LIZ(SeriesPaymentAnniexModule.class, this.H2);
        }
    }
}
