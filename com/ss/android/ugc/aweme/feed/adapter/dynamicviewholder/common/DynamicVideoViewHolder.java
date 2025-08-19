package com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common;

import X.C1318760kJT;
import X.C1690660tzJ;
import X.C934320aJP;
import X.InterfaceC1653530t1Q;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.aliencard.AlienCardViewHolder;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerModule;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCoverModule;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class DynamicVideoViewHolder extends VideoViewHolder implements InterfaceC1653530t1Q {
    public FrameLayout k4;
    public QUIManager l4;
    public QUIModule m4;
    public final Lazy n4;

    public boolean LJLJLJ() {
        return this instanceof AlienCardViewHolder;
    }

    public String getLoadType() {
        return "unknown";
    }

    public final C934320aJP LJLJJLL() {
        return (C934320aJP) this.n4.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public void LJLIL() {
        QUIManager qUIManager;
        super.LJLIL();
        QUIModule qUIModule = this.m4;
        if (qUIModule != null && (qUIManager = this.l4) != null) {
            qUIManager.unbind(qUIModule.getClass());
        }
    }

    public FrameLayout LJLJI() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id.gqt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderUnSelected() {
        String aid;
        super.onViewHolderUnSelected();
        MutableLiveData<String> mutableLiveData = LJLJJLL().d;
        Aweme aweme = this.mAweme;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        mutableLiveData.setValue(aid);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void unBind() {
        String aid;
        super.unBind();
        MutableLiveData<String> mutableLiveData = LJLJJLL().b;
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        mutableLiveData.setValue(aid);
        LJLJJLL().a.setValue(null);
        LJLJJLL().c.setValue("");
        LJLJJLL().d.setValue("");
        LJLJJLL().b.setValue("");
        LJLJJLL().e.setValue("");
        LJLJJLL().f.setValue(TuplesKt.to("", -1));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public void LJJIJIL() {
        FeedCoverModule innerCoverModule;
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
                this.s.LJ(baseFeedPlayerViewLJIL);
            }
            this.k4 = LJLJI();
            if (this.l4 == null) {
                View mQuickRoot = this.F;
                Intrinsics.checkNotNullExpressionValue(mQuickRoot, "mQuickRoot");
                QUIModule qUIModuleLJLJL = LJLJL(feedPlayerModule, new FeedCoverModule(mQuickRoot, R.id.if4));
                this.m4 = qUIModuleLJLJL;
                QUIManager qUIManager = new QUIManager();
                Context mContext = this.I;
                Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
                qUIManager.init(qUIModuleLJLJL, mContext, this.c, !LJLJLJ());
                this.l4 = qUIManager;
                return;
            }
            return;
        }
        FrameLayout playViewContainer2 = getPlayViewContainer();
        Intrinsics.checkNotNullExpressionValue(playViewContainer2, "getPlayViewContainer(...)");
        VideoItemParams mVideoItemParams = this.H2;
        Intrinsics.checkNotNullExpressionValue(mVideoItemParams, "mVideoItemParams");
        FrameLayout mRootView = this.C;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        QUIModule qUIModuleLJLJL2 = null;
        LJJIFFI(null, playViewContainer2, mVideoItemParams, mRootView);
        this.s.LJ(LJIL());
        this.k4 = LJLJI();
        if (this.l4 != null) {
            return;
        }
        FeedPlayerModule innerPlayerModule = getInnerPlayerModule();
        if (innerPlayerModule != null && (innerCoverModule = getInnerCoverModule()) != null) {
            qUIModuleLJLJL2 = LJLJL(innerPlayerModule, innerCoverModule);
        }
        this.m4 = qUIModuleLJLJL2;
        QUIManager qUIManager2 = new QUIManager();
        if (qUIModuleLJLJL2 != null) {
            Context mContext2 = this.I;
            Intrinsics.checkNotNullExpressionValue(mContext2, "mContext");
            qUIManager2.init(qUIModuleLJLJL2, mContext2, this.c, !LJLJLJ());
        }
        this.l4 = qUIManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicVideoViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.n4 = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(params, 665));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void handlePauseP(C1690660tzJ c1690660tzJ) {
        String aid;
        super.handlePauseP(c1690660tzJ);
        MutableLiveData<String> mutableLiveData = LJLJJLL().e;
        Aweme aweme = this.mAweme;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        mutableLiveData.setValue(aid);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderSelected(int i) {
        String aid;
        super.onViewHolderSelected(i);
        MutableLiveData<String> mutableLiveData = LJLJJLL().c;
        Aweme aweme = this.mAweme;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        mutableLiveData.setValue(aid);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void bind(Aweme aweme) {
        QUIManager qUIManager;
        super.bind(aweme);
        LJLJJLL().a.setValue(this.mAweme);
        QUIModule qUIModule = this.m4;
        if (qUIModule != null && (qUIManager = this.l4) != null) {
            qUIManager.bind(qUIModule.getClass(), this.H2);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void handleResumeP(C1690660tzJ c1690660tzJ) {
        String aid;
        int i;
        super.handleResumeP(c1690660tzJ);
        MutableLiveData<Pair<String, Integer>> mutableLiveData = LJLJJLL().f;
        Aweme aweme = this.mAweme;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        if (c1690660tzJ != null) {
            i = c1690660tzJ.LIZ;
        } else {
            i = -1;
        }
        mutableLiveData.setValue(TuplesKt.to(aid, Integer.valueOf(i)));
    }

    public QUIModule LJLJL(FeedPlayerModule playerModule, FeedCoverModule coverModule) {
        Intrinsics.checkNotNullParameter(playerModule, "playerModule");
        Intrinsics.checkNotNullParameter(coverModule, "coverModule");
        View mQuickRoot = this.F;
        Intrinsics.checkNotNullExpressionValue(mQuickRoot, "mQuickRoot");
        String eventType = this.eventType;
        Intrinsics.checkNotNullExpressionValue(eventType, "eventType");
        return new SimpleUIModule(mQuickRoot, eventType, playerModule, coverModule);
    }
}
