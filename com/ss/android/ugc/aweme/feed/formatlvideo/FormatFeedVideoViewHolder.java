package com.ss.android.ugc.aweme.feed.formatlvideo;

import O.O;
import X.C1318760kJT;
import X.C1690660tzJ;
import X.C2378209Dl;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerModule;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerPresenter;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class FormatFeedVideoViewHolder extends DynamicVideoViewHolder {
    public final VideoViewHolderProducerParams o4;
    public Aweme p4;
    public final String q4;
    public QUIManager r4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getOriginalAweme() {
        return this.p4;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJLIL() throws JSONException {
        super.LJLIL();
        QUIManager qUIManager = this.r4;
        if (qUIManager != null) {
            qUIManager.unbind(FormatUiModule.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, X.InterfaceC1972307hG
    public final View getCoverView() {
        FrameLayout frameLayout = this.C;
        if (frameLayout != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.cover);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderDataChanged() {
        C2378209Dl c2378209Dl = C2378209Dl.LIZ;
        Aweme aweme = this.mAweme;
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        c2378209Dl.onVideoCardShowEvent(aweme);
        super.onViewHolderDataChanged();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIJIL() {
        FeedPlayerModule innerPlayerModule;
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
            BaseFeedPlayerView baseFeedPlayerViewLJIL2 = LJIL();
            if (baseFeedPlayerViewLJIL2 != null) {
                this.s.LJ(baseFeedPlayerViewLJIL2);
            }
            this.a.al1("feed_internal_event", this, false);
            this.k4 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id.gqt);
            if (this.r4 == null) {
                QUIManager qUIManager = new QUIManager();
                FrameLayout mRootView = this.C;
                Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
                View mQuickRoot = this.F;
                Intrinsics.checkNotNullExpressionValue(mQuickRoot, "mQuickRoot");
                FormatUiModule formatUiModule = new FormatUiModule(mRootView, mQuickRoot, feedPlayerModule);
                Context mContext = this.I;
                Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
                qUIManager.init((QUIModule) formatUiModule, mContext, true);
                this.r4 = qUIManager;
                return;
            }
            return;
        }
        FrameLayout playViewContainer2 = getPlayViewContainer();
        Intrinsics.checkNotNullExpressionValue(playViewContainer2, "getPlayViewContainer(...)");
        VideoItemParams mVideoItemParams = this.H2;
        Intrinsics.checkNotNullExpressionValue(mVideoItemParams, "mVideoItemParams");
        FrameLayout mRootView2 = this.C;
        Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
        LJJIFFI(null, playViewContainer2, mVideoItemParams, mRootView2);
        this.s.LJ(LJIL());
        this.a.al1("feed_internal_event", this, false);
        this.k4 = LJLJI();
        if (this.r4 != null || (innerPlayerModule = getInnerPlayerModule()) == null) {
            return;
        }
        QUIManager qUIManager2 = new QUIManager();
        FrameLayout mRootView3 = this.C;
        Intrinsics.checkNotNullExpressionValue(mRootView3, "mRootView");
        View mQuickRoot2 = this.F;
        Intrinsics.checkNotNullExpressionValue(mQuickRoot2, "mQuickRoot");
        FormatUiModule formatUiModule2 = new FormatUiModule(mRootView3, mQuickRoot2, innerPlayerModule);
        Context mContext2 = this.I;
        Intrinsics.checkNotNullExpressionValue(mContext2, "mContext");
        qUIManager2.init((QUIModule) formatUiModule2, mContext2, true);
        this.r4 = qUIManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatFeedVideoViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.o4 = params;
        this.q4 = "FormatFeedVideoViewHolder";
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        super.handleResumeP(c1690660tzJ);
        try {
            this.o4.LIZLLL.feedPlayerContext().LJIIJ().setSpeed(1.0f);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.for21.for48", "hres3p", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(this.q4, O.C("change speed exception:", e.getMessage()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031 A[PHI: r5
      0x0031: PHI (r5v1 com.ss.android.ugc.aweme.feed.model.Aweme) = 
      (r5v0 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r5v0 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r5v5 com.ss.android.ugc.aweme.feed.model.Aweme)
     binds: [B:3:0x0009, B:13:0x0029, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033 A[PHI: r5
      0x0033: PHI (r5v3 com.ss.android.ugc.aweme.feed.model.Aweme) = (r5v1 com.ss.android.ugc.aweme.feed.model.Aweme), (r5v0 com.ss.android.ugc.aweme.feed.model.Aweme) binds: [B:16:0x0031, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            r4 = this;
            r4.p4 = r5
            java.lang.String r0 = r4.eventType
            boolean r0 = X.C09EF.LIZIZ(r0)
            r3 = 0
            if (r0 == 0) goto L31
            if (r5 == 0) goto L3d
            boolean r1 = r5.isForwardAweme()
            r0 = 1
            if (r1 != r0) goto L33
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r0 = r4.U
            r2 = 0
            if (r0 == 0) goto L4e
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJ()
            if (r0 == 0) goto L4e
            java.lang.String r1 = r0.getOperatorClzName()
        L23:
            java.lang.String r0 = "ExtDetailChatOperator"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L31
            if (r5 == 0) goto L4c
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r5.getForwardItem()
        L31:
            if (r5 == 0) goto L3d
        L33:
            com.ss.android.ugc.aweme.feed.model.VideoControl r0 = r5.getVideoControl()
            if (r0 == 0) goto L3d
            r0.showProgressBar = r3
            r0.draftProgressBar = r3
        L3d:
            super.bind(r5)
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r2 = r4.r4
            if (r2 == 0) goto L4b
            java.lang.Class<com.ss.android.ugc.aweme.feed.formatlvideo.FormatUiModule> r1 = com.ss.android.ugc.aweme.feed.formatlvideo.FormatUiModule.class
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r4.H2
            r2.bind(r1, r0)
        L4b:
            return
        L4c:
            r5 = r2
            goto L3d
        L4e:
            r1 = r2
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.formatlvideo.FormatFeedVideoViewHolder.bind(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        this.p4 = aweme;
        super.bind(aweme, i);
    }
}
