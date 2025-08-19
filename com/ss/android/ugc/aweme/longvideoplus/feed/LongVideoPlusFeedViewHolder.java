package com.ss.android.ugc.aweme.longvideoplus.feed;

import X.AnonymousClass1454;
import X.C09EF;
import X.C1025120cfr;
import X.C1653130t0m;
import X.C1654430t2s;
import X.C1690960tzn;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.longvideoplus.abtest.LongVideoSuperResolutionExp;
import com.ss.android.ugc.aweme.longvideoplus.service.FeedEnterPageBackContinueService;
import com.ss.android.ugc.aweme.video.preload.experiment.VideoCoverPreloadExp;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class LongVideoPlusFeedViewHolder extends VideoViewHolder {
    public Aweme k4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 42;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getOriginalAweme() {
        return this.k4;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        super.onViewHolderUnSelected();
        FeedEnterPageBackContinueService.LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIJLIJ() {
        if (!C1690960tzn.LIZ.LIZIZ()) {
            super.LJJIJLIJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final FeedRootModuleConfig LJJJIL() {
        FeedRootModuleConfig feedRootModuleConfigLJJJIL = super.LJJJIL();
        feedRootModuleConfigLJJJIL.LJJIIZI = true;
        feedRootModuleConfigLJJJIL.setShowMusicCoverModule(false);
        if (C1690960tzn.LIZ.LIZIZ()) {
            feedRootModuleConfigLJJJIL.setShowFeedTitleModule(false);
            feedRootModuleConfigLJJJIL.setShowVideoDescModule(false);
        }
        Intrinsics.checkNotNull(feedRootModuleConfigLJJJIL);
        return feedRootModuleConfigLJJJIL;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJLJ() {
        String eventType;
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        super.LJJLJ();
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        VideoItemParams videoItemParams2 = getVideoItemParams();
        Aweme aweme = null;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams3 = getVideoItemParams();
        if (videoItemParams3 != null) {
            aweme = videoItemParams3.getAweme();
        }
        if (anonymousClass1454.LJIIJJI(aweme, eventType) && (videoItemParams = getVideoItemParams()) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            ((FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class)).d7.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final C1653130t0m getPreparePlayConfig() {
        if (!((Boolean) LongVideoSuperResolutionExp.LIZ.getValue()).booleanValue()) {
            return IFeedViewHolder.CC.$default$getPreparePlayConfig(this);
        }
        VideoCoverPreloadExp.LIZ.getClass();
        return new C1653130t0m(true, ((C1654430t2s) VideoCoverPreloadExp.LIZJ.getValue()).LIZ(), 12);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() throws JSONException {
        String aid;
        super.unBind();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdsLVideo aid:");
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        Log.d(StringBuilderCache.release(sb), "LongVideoPlusFeedViewHolder unBind");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoPlusFeedViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        String operatorClzName;
        FeedParam feedParamLJ;
        this.k4 = aweme;
        if (C09EF.LIZIZ(this.eventType) && aweme != null && aweme.isForwardAweme()) {
            BaseFeedPageParams baseFeedPageParams = this.U;
            if (baseFeedPageParams != null && (feedParamLJ = baseFeedPageParams.LJ()) != null) {
                operatorClzName = feedParamLJ.getOperatorClzName();
            } else {
                operatorClzName = null;
            }
            if (Intrinsics.areEqual(operatorClzName, "ExtDetailChatOperator")) {
                if (aweme != null) {
                    aweme = aweme.getForwardItem();
                } else {
                    aweme = null;
                }
            }
        }
        super.bind(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        String aid;
        super.onViewHolderSelected(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdsLVideo aid:");
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        Log.d(StringBuilderCache.release(sb), "LongVideoPlusFeedViewHolder onViewHolderSelected");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        this.k4 = aweme;
        super.bind(aweme, i);
    }
}
