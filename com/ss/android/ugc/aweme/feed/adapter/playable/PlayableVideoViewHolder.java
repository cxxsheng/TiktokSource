package com.ss.android.ugc.aweme.feed.adapter.playable;

import X.AbstractC1653620t1Z;
import X.AnonymousClass0189;
import X.C09EF;
import X.C1025120cfr;
import X.C1318760kJT;
import X.C14HE;
import X.C1653020t0b;
import X.C1654020t2D;
import X.C1654600t39;
import X.C1690660tzJ;
import X.C2032007qt;
import X.C21558619In;
import X.C793360UxX;
import X.C920003bv;
import X.InterfaceC1556770qVM;
import X.InterfaceC21559619Ix;
import X.InterfaceC685402fB;
import Y.AObjectS170S0100000_33;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.VideoMuteStruct;
import com.ss.android.ugc.aweme.feed.model.playable.FeedPlayableModel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCoverModule;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.playable.feed.service.IPlayableService;
import com.ss.android.ugc.aweme.playable.feed.service.PlayableServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class PlayableVideoViewHolder extends VideoViewHolder {
    public static final /* synthetic */ int v4 = 0;
    public FrameLayout k4;
    public QUIManager l4;
    public QUIManager m4;
    public QUIModule n4;
    public final Lazy o4;
    public boolean p4;
    public String q4;
    public Aweme r4;
    public final AObjectS170S0100000_33 s4;
    public final AObjectS170S0100000_33 t4;
    public final AObjectS170S0100000_33 u4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getOriginalAweme() {
        return this.r4;
    }

    public final C1654020t2D LJLJJLL() {
        return (C1654020t2D) this.o4.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        super.onViewHolderUnSelected();
        LJLJJLL().d.setValue(Boolean.FALSE);
        Aweme aweme = this.H2.getAweme();
        if (aweme != null) {
            aweme.setVideoMuteStatus(null);
        }
    }

    public final boolean LJLJLJ() {
        AwemeRawAd awemeRawAdLIZIZ;
        FeedPlayableModel feedPlayable;
        Integer prerender;
        Aweme aweme = this.H2.getAweme();
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (feedPlayable = awemeRawAdLIZIZ.getFeedPlayable()) == null || (prerender = feedPlayable.getPrerender()) == null || prerender.intValue() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJLIL() throws JSONException {
        String aid;
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        QLiveData<String> qLiveData3;
        QUIManager qUIManager;
        super.LJLIL();
        IPlayableService iPlayableServiceLJIIIIZZ = PlayableServiceImpl.LJIIIIZZ();
        Aweme aweme = this.H2.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        iPlayableServiceLJIIIIZZ.LJFF(aid);
        QUIManager qUIManager2 = this.m4;
        if (qUIManager2 != null) {
            qUIManager2.unbind(FeedPlayableBasicModule.class);
        }
        QUIModule qUIModule = this.n4;
        if (qUIModule != null && (qUIManager = this.l4) != null) {
            qUIManager.unbind(qUIModule.getClass());
        }
        FrameLayout frameLayout = this.k4;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        this.p4 = false;
        FeedItemFragmentVM feedItemFragmentVM = this.H0;
        if (feedItemFragmentVM != null && (qLiveData3 = feedItemFragmentVM.O4) != null) {
            qLiveData3.removeObserver(this.s4);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.H0;
        if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.p) != null) {
            qLiveData2.removeObserver(this.t4);
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.H0;
        if (feedItemFragmentVM3 != null && (qLiveData = feedItemFragmentVM3.k) != null) {
            qLiveData.removeObserver(this.u4);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIJIL() {
        FrameLayout frameLayout = null;
        if (!AggregatedPlayerRefactorExperiment.LJFF()) {
            C1654600t39 c1654600t39 = C1654600t39.LIZ;
            FrameLayout frameLayoutLJJJLZIJ = LJJJLZIJ();
            Intrinsics.checkNotNullExpressionValue(frameLayoutLJJJLZIJ, "getVideoContainer(...)");
            VideoViewHolderProducerParams mParams = this.H1;
            Intrinsics.checkNotNullExpressionValue(mParams, "mParams");
            C1653020t0b videoSurfaceLifecycleListener = this.o3;
            Intrinsics.checkNotNullExpressionValue(videoSurfaceLifecycleListener, "videoSurfaceLifecycleListener");
            c1654600t39.getClass();
            BaseFeedPlayerView baseFeedPlayerViewLIZ = C1654600t39.LIZ(frameLayoutLJJJLZIJ, this, mParams, videoSurfaceLifecycleListener);
            Intrinsics.checkNotNullParameter(baseFeedPlayerViewLIZ, "<set-?>");
            this.k = baseFeedPlayerViewLIZ;
            BaseFeedPlayerView baseFeedPlayerViewLJIL = LJIL();
            if (baseFeedPlayerViewLJIL != null) {
                baseFeedPlayerViewLJIL.LIZ(this.o3);
                C1318760kJT mDataCenter = this.a;
                Intrinsics.checkNotNullExpressionValue(mDataCenter, "mDataCenter");
                baseFeedPlayerViewLJIL.LJJIII(mDataCenter);
            }
        } else {
            FrameLayout playViewContainer = getPlayViewContainer();
            Intrinsics.checkNotNullExpressionValue(playViewContainer, "getPlayViewContainer(...)");
            VideoItemParams mVideoItemParams = this.H2;
            Intrinsics.checkNotNullExpressionValue(mVideoItemParams, "mVideoItemParams");
            FrameLayout mRootView = this.C;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            LJJIFFI(null, playViewContainer, mVideoItemParams, mRootView);
            LJIL().LIZ(this.o3);
        }
        if (InterfaceC685402fB.LIZ > 0 && AnonymousClass0189.LIZ) {
            LJIL().LIZ(this.V2);
        }
        this.s.LJ(LJIL());
        if (this.m4 == null) {
            this.m4 = new QUIManager();
        }
        QUIManager qUIManager = this.m4;
        if (qUIManager != null) {
            View mQuickRoot = this.F;
            Intrinsics.checkNotNullExpressionValue(mQuickRoot, "mQuickRoot");
            LegacyParams mLegacyParams = this.mLegacyParams;
            Intrinsics.checkNotNullExpressionValue(mLegacyParams, "mLegacyParams");
            FeedCoverModule innerCoverModule = getInnerCoverModule();
            if (innerCoverModule == null) {
                View mQuickRoot2 = this.F;
                Intrinsics.checkNotNullExpressionValue(mQuickRoot2, "mQuickRoot");
                innerCoverModule = new FeedCoverModule(mQuickRoot2, R.id.if4);
            }
            FeedPlayableBasicModule feedPlayableBasicModule = new FeedPlayableBasicModule(mQuickRoot, mLegacyParams, innerCoverModule);
            Context mContext = this.I;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            qUIManager.init((QUIModule) feedPlayableBasicModule, mContext, true);
        }
        FrameLayout frameLayout2 = this.C;
        if (frameLayout2 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, R.id.tj4);
        }
        this.k4 = frameLayout;
    }

    /* JADX WARN: Type inference failed for: r13v0, types: [X.0tpM] */
    /* JADX WARN: Type inference failed for: r14v0, types: [X.0t1b] */
    public final void LJLJI() {
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        QLiveData<String> qLiveData3;
        QUIManager qUIManager;
        String aid;
        boolean z;
        View viewRootView;
        FrameLayout frameLayout = this.k4;
        AwemeRawAd awemeRawAdLIZIZ = null;
        if (frameLayout != null) {
            if (frameLayout.getChildCount() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
            QUIManager qUIManager2 = this.l4;
            if (qUIManager2 != null) {
                viewRootView = qUIManager2.rootView();
            } else {
                viewRootView = null;
            }
            frameLayout.addView(viewRootView);
        }
        QUIModule qUIModule = this.n4;
        if (qUIModule != null && (qUIManager = this.l4) != null) {
            Class<?> cls = qUIModule.getClass();
            VideoItemParams videoItemParams = this.H2;
            C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
            String str = this.q4;
            Aweme aweme = videoItemParams.getAweme();
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            Aweme aweme2 = this.H2.getAweme();
            Aweme aweme3 = this.H2.getAweme();
            if (aweme3 != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3);
            }
            ?? r13 = new InterfaceC21559619Ix() { // from class: X.0tpM
                @Override // X.InterfaceC21559619Ix
                public final void LJIIIZ() {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                }

                @Override // X.InterfaceC21559619Ix
                public final long getWatchedDuration() {
                    return ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getWatchedDuration();
                }

                @Override // X.InterfaceC21559619Ix
                public final void resumePlay() {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                }

                @Override // X.InterfaceC21559619Ix
                public final void seek() {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).seek(0.0f);
                }

                @Override // X.InterfaceC21559619Ix
                public final void LIZ() {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJLJLJ();
                    Aweme aweme4 = this.LIZ.H2.getAweme();
                    if (aweme4 != null) {
                        aweme4.setVideoMuteStatus(null);
                    }
                }

                @Override // X.InterfaceC21559619Ix
                public final void LJFF() {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJFF();
                    Aweme aweme4 = this.LIZ.H2.getAweme();
                    if (aweme4 != null) {
                        aweme4.setVideoMuteStatus(new VideoMuteStruct());
                        VideoMuteStruct videoMuteStatus = aweme4.getVideoMuteStatus();
                        if (videoMuteStatus != null) {
                            videoMuteStatus.setMute(true);
                        }
                    }
                }
            };
            ?? r14 = new InterfaceC1556770qVM() { // from class: X.0t1b
                @Override // X.InterfaceC1556770qVM
                public final boolean LIZ() {
                    if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || C10W6.LJIIIZ()) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC1556770qVM
                public final void LIZIZ(int i) {
                    EventBusWrapper.post(new C1351460lAD(true, this.LIZ.H2.LJI(), i));
                }
            };
            int i = C14HE.LJIIL;
            boolean z2 = C920003bv.LIZ.LJIIIIZZ;
            if (C14HE.LJIIJJI() == 0) {
                z = true;
            } else {
                z = false;
            }
            qUIManager.bind(cls, new C21558619In(c1025120cfr, str, aid, aweme2, awemeRawAdLIZIZ, 0L, r13, r14, z2, z, InteractivePlayableVideoViewHolder.v4, new ALambdaS959S0100000_22(this, 32), new ALambdaS864S0100000_33(this, 277)));
        }
        FeedItemFragmentVM feedItemFragmentVM = this.H0;
        if (feedItemFragmentVM != null && (qLiveData3 = feedItemFragmentVM.O4) != null) {
            C1025120cfr mFeedItemFragment = this.c;
            Intrinsics.checkNotNullExpressionValue(mFeedItemFragment, "mFeedItemFragment");
            qLiveData3.observe(mFeedItemFragment, this.s4);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.H0;
        if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.p) != null) {
            C1025120cfr mFeedItemFragment2 = this.c;
            Intrinsics.checkNotNullExpressionValue(mFeedItemFragment2, "mFeedItemFragment");
            qLiveData2.observe(mFeedItemFragment2, this.t4);
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.H0;
        if (feedItemFragmentVM3 != null && (qLiveData = feedItemFragmentVM3.k) != null) {
            C1025120cfr mFeedItemFragment3 = this.c;
            Intrinsics.checkNotNullExpressionValue(mFeedItemFragment3, "mFeedItemFragment");
            qLiveData.observe(mFeedItemFragment3, this.u4);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        final Integer numValueOf;
        super.handlePauseP(c1690660tzJ);
        QArchLiveData<AbstractC1653620t1Z> qArchLiveData = LJLJJLL().e;
        if (c1690660tzJ != null) {
            numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
        } else {
            numValueOf = null;
        }
        qArchLiveData.setValue(new AbstractC1653620t1Z(numValueOf) { // from class: X.0t1Y
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        final Integer numValueOf;
        super.handleResumeP(c1690660tzJ);
        QArchLiveData<AbstractC1653620t1Z> qArchLiveData = LJLJJLL().e;
        if (c1690660tzJ != null) {
            numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
        } else {
            numValueOf = null;
        }
        qArchLiveData.setValue(new AbstractC1653620t1Z(numValueOf) { // from class: X.0t1a
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayableVideoViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.o4 = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 276));
        this.s4 = new AObjectS170S0100000_33(this, 155);
        this.t4 = new AObjectS170S0100000_33(this, 156);
        this.u4 = new AObjectS170S0100000_33(this, 157);
    }

    @JvmStatic
    public static final boolean LJLJL(Aweme aweme) {
        User author;
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null) {
            author = aweme.getAuthor();
        } else {
            author = null;
        }
        if (!C2032007qt.LIZ(aweme) || ((author != null && !author.isAdFake()) || (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.pricingType == 2))) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        super.onViewHolderSelected(i);
        if (!LJLJLJ()) {
            LJLJI();
        }
        LJLJJLL().d.setValue(Boolean.TRUE);
        Aweme aweme = this.H2.getAweme();
        if (aweme != null) {
            aweme.setVideoMuteStatus(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        QUIManager qUIManager;
        String operatorClzName;
        String aid;
        this.r4 = aweme;
        boolean z = false;
        String aid2 = null;
        if (C09EF.LIZIZ(this.eventType) && aweme != null && aweme.isForwardAweme()) {
            FeedParam feedParamLJ = this.U.LJ();
            if (feedParamLJ != null) {
                operatorClzName = feedParamLJ.getOperatorClzName();
            } else {
                operatorClzName = null;
            }
            if (Intrinsics.areEqual(operatorClzName, "ExtDetailChatOperator")) {
                z = true;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                this.q4 = aid;
                if (aweme != null) {
                    aweme = aweme.getForwardItem();
                } else {
                    aweme = null;
                }
            }
        }
        super.bind(aweme);
        if (this.p4) {
            return;
        }
        this.p4 = true;
        QUIManager qUIManager2 = this.m4;
        if (qUIManager2 != null) {
            qUIManager2.bind(FeedPlayableBasicModule.class, this.H2);
        }
        IPlayableService iPlayableServiceLJIIIIZZ = PlayableServiceImpl.LJIIIIZZ();
        Aweme aweme2 = this.H2.getAweme();
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        C793360UxX c793360UxXLJII = iPlayableServiceLJIIIIZZ.LJII(aid2);
        if (c793360UxXLJII != null && !z) {
            this.l4 = c793360UxXLJII.LIZ;
            this.n4 = c793360UxXLJII.LIZIZ;
        } else {
            if (this.l4 == null) {
                this.l4 = new QUIManager();
            }
            if (this.n4 == null) {
                this.n4 = PlayableServiceImpl.LJIIIIZZ().LIZLLL();
            }
            QUIModule qUIModule = this.n4;
            if (qUIModule != null && (qUIManager = this.l4) != null) {
                Context mContext = this.I;
                Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
                qUIManager.init(qUIModule, mContext, true);
            }
        }
        if (LJLJLJ()) {
            LJLJI();
        }
    }
}
