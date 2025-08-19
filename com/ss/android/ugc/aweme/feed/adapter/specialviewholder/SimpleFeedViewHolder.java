package com.ss.android.ugc.aweme.feed.adapter.specialviewholder;

import X.C1318760kJT;
import X.C1654410t2q;
import X.InterfaceC1652670t02;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerModule;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerPresenter;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.quick.common.SimpleFeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.SimpleFeedRootModule;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public class SimpleFeedViewHolder extends VideoViewHolder {
    public AsyncQUIManager k4;

    public QIPresenter LJLJJLL() {
        return null;
    }

    public List<QUIModule> LJLJI() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public void LJLIL() throws JSONException {
        super.LJLIL();
        AsyncQUIManager asyncQUIManager = this.k4;
        if (asyncQUIManager != null) {
            asyncQUIManager.LJI(SimpleFeedRootModule.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public void bindView() {
        super.bindView();
        AsyncQUIManager asyncQUIManager = this.k4;
        if (asyncQUIManager != null) {
            asyncQUIManager.LIZ(SimpleFeedRootModule.class, this.H2);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public void LJJIZ() {
        SimpleFeedRootModuleConfig simpleFeedRootModuleConfig;
        View mQuickRoot = this.F;
        Intrinsics.checkNotNullExpressionValue(mQuickRoot, "mQuickRoot");
        VideoItemParams videoItemParams = getVideoItemParams();
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "getVideoItemParams(...)");
        LegacyParams mLegacyParams = this.mLegacyParams;
        Intrinsics.checkNotNullExpressionValue(mLegacyParams, "mLegacyParams");
        BaseFeedPageParams mBaseFeedPageParams = this.U;
        Intrinsics.checkNotNullExpressionValue(mBaseFeedPageParams, "mBaseFeedPageParams");
        VideoViewHolderProducerParams videoViewHolderProducerParams = this.H1;
        if (videoViewHolderProducerParams == null || (simpleFeedRootModuleConfig = videoViewHolderProducerParams.LJIILLIIL) == null) {
            simpleFeedRootModuleConfig = new SimpleFeedRootModuleConfig();
        }
        List<QUIModule> modules = LJLJI();
        Intrinsics.checkNotNullParameter(modules, "modules");
        ((ArrayList) simpleFeedRootModuleConfig.LJ).addAll(modules);
        simpleFeedRootModuleConfig.LJFF = LJLJJLL();
        FeedRootModuleConfig feedRootModuleConfigLJJJIL = LJJJIL();
        Intrinsics.checkNotNullExpressionValue(feedRootModuleConfigLJJJIL, "buildFeedRootModuleConfig(...)");
        SimpleFeedRootModule simpleFeedRootModule = new SimpleFeedRootModule(mQuickRoot, videoItemParams, mLegacyParams, mBaseFeedPageParams, simpleFeedRootModuleConfig, feedRootModuleConfigLJJJIL);
        if (this.k4 == null) {
            AsyncQUIManager asyncQUIManager = new AsyncQUIManager();
            Context mContext = this.I;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            C1654410t2q.LIZIZ(null, asyncQUIManager, simpleFeedRootModule, mContext);
            this.k4 = asyncQUIManager;
        }
        if (!AggregatedPlayerRefactorExperiment.LJFF()) {
            FeedPlayerModule feedPlayerModule = new FeedPlayerModule();
            FeedPlayerPresenter feedPlayerPresenter = feedPlayerModule.a;
            this.C1 = feedPlayerPresenter;
            FrameLayout playViewContainer = getPlayViewContainer();
            Intrinsics.checkNotNullExpressionValue(playViewContainer, "getPlayViewContainer(...)");
            feedPlayerPresenter.getClass();
            feedPlayerPresenter.a = playViewContainer;
            FeedPlayerPresenter feedPlayerPresenter2 = this.C1;
            VideoViewHolderProducerParams mParams = this.H1;
            Intrinsics.checkNotNullExpressionValue(mParams, "mParams");
            feedPlayerPresenter2.getClass();
            feedPlayerPresenter2.b = mParams;
            FeedPlayerPresenter feedPlayerPresenter3 = this.C1;
            feedPlayerPresenter3.getClass();
            feedPlayerPresenter3.d = this;
            this.C1.U();
            this.C1.T();
            BaseFeedPlayerView baseFeedPlayerView = feedPlayerModule.a.e;
            if (baseFeedPlayerView != null) {
                this.k = baseFeedPlayerView;
            }
            BaseFeedPlayerView baseFeedPlayerViewLJIL = LJIL();
            if (baseFeedPlayerViewLJIL != null) {
                C1318760kJT mDataCenter = this.a;
                Intrinsics.checkNotNullExpressionValue(mDataCenter, "mDataCenter");
                baseFeedPlayerViewLJIL.LJJIII(mDataCenter);
            }
        } else {
            FrameLayout playViewContainer2 = getPlayViewContainer();
            Intrinsics.checkNotNullExpressionValue(playViewContainer2, "getPlayViewContainer(...)");
            VideoItemParams mVideoItemParams = this.H2;
            Intrinsics.checkNotNullExpressionValue(mVideoItemParams, "mVideoItemParams");
            View mRootView = this.C;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            LJJIFFI(simpleFeedRootModule, playViewContainer2, mVideoItemParams, mRootView);
        }
        InterfaceC1652670t02 interfaceC1652670t02 = this.s;
        if (interfaceC1652670t02 != null) {
            interfaceC1652670t02.LJ(LJIL());
        }
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.al1("feed_internal_event", this, false);
            c1318760kJT.al1("to_profile", this, false);
            c1318760kJT.al1("dismiss_dou_pop", this, false);
            c1318760kJT.al1("update_diig_view", this, false);
            c1318760kJT.al1("video_comment_list", this, false);
            c1318760kJT.al1("video_share_click", this, false);
            c1318760kJT.al1("video_digg", this, false);
            c1318760kJT.al1("social_tag_show_or_hide", this, false);
            c1318760kJT.al1("show_poi_distance", this, false);
            c1318760kJT.al1("VIDEO_CANCEL_REPORT_SKIP_BEHAVIOR", this, false);
            c1318760kJT.al1("key_last_read_view_dismiss", this, false);
            c1318760kJT.al1("click_user_name", this, false);
            c1318760kJT.al1("desc_layout_expand", this, false);
            c1318760kJT.al1("click_user_name", this, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleFeedViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }
}
