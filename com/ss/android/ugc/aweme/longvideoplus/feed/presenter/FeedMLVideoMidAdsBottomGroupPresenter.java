package com.ss.android.ugc.aweme.longvideoplus.feed.presenter;

import X.AnonymousClass1450;
import X.AnonymousClass1454;
import X.AnonymousClass1457;
import X.C1025120cfr;
import X.C1684140ton;
import X.C1684320tp5;
import X.C1684440tpH;
import X.C1690660tzJ;
import X.C1694320u5D;
import X.C1979607iR;
import X.C818150VwQ;
import X.InterfaceC1659530tB6;
import X.InterfaceC1666630tMY;
import X.InterfaceC1684460tpJ;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.common.live_data.NextLiveData;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.uimodule.DanmakuVerticalEntrance;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.uimodule.FeedDanmakuModule;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import kotlin.jvm.internal.ALambdaS1018S0100000_33;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedMLVideoMidAdsBottomGroupPresenter extends C818150VwQ implements FeedPlayContextObserver {
    public final View a;
    public VideoItemParams b;
    public FeedItemFragmentVM c;
    public C1694320u5D d;
    public AObserverS263S0100000_33 e;
    public AObserverS263S0100000_33 f;
    public AObserverS263S0100000_33 g;
    public AObserverS263S0100000_33 h;
    public AnonymousClass1450 i;
    public InterfaceC1684460tpJ j;
    public AnonymousClass1457 k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C1684440tpH f11129m;
    public AObserverS263S0100000_33 n;
    public C1684320tp5 o;
    public boolean p;
    public boolean q;
    public View r;
    public Aweme s;

    /* renamed from: t, reason: collision with root package name */
    public View f11130t;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
    public final long getFeedPlayerContextFlags() {
        return FeedPlayContextObserver.E0 | FeedPlayContextObserver.D0 | FeedPlayContextObserver.d1;
    }

    public final void U() {
        C1694320u5D c1694320u5D;
        NextLiveData<Integer> nextLiveData;
        if (IPadCommonServiceDelegate.INSTANCE.isPad() && (c1694320u5D = this.d) != null && (nextLiveData = c1694320u5D.b) != null) {
            nextLiveData.setValue(0);
        }
    }

    public final void T() {
        if (this.l) {
            this.l = false;
            if (this.p) {
                getQContext().getUiManager().setVisibility(DanmakuVerticalEntrance.class, 0);
                this.p = false;
            }
            if (this.q) {
                getQContext().getUiManager().setVisibility(FeedDanmakuModule.class, 0);
                this.q = false;
            }
        }
    }

    public final void W() {
        BaseFeedPlayerView baseFeedPlayerView;
        VideoSurfaceHolder videoSurfaceHolderLJ;
        AnonymousClass1450 anonymousClass1450;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        String aid;
        AnonymousClass1450 anonymousClass14502 = this.i;
        if (anonymousClass14502 != null) {
            IFeedPlayerView feedPlayerView = null;
            if (anonymousClass14502.LJIIIIZZ == null) {
                VideoItemParams videoItemParams = this.b;
                if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null) {
                    Aweme aweme = videoItemParams.getAweme();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    IFeedViewHolder viewHolderByAwemeId = interfaceC1659530tB6.getViewHolderByAwemeId(aid);
                    if (viewHolderByAwemeId != null) {
                        feedPlayerView = viewHolderByAwemeId.getFeedPlayerView();
                    }
                }
                if ((feedPlayerView instanceof BaseFeedPlayerView) && (baseFeedPlayerView = (BaseFeedPlayerView) feedPlayerView) != null && (videoSurfaceHolderLJ = baseFeedPlayerView.LJ()) != null && (anonymousClass1450 = this.i) != null) {
                    anonymousClass1450.LJIIIIZZ = videoSurfaceHolderLJ;
                }
            }
        }
    }

    public final void V() {
        Aweme aweme;
        Aweme aweme2;
        View view;
        View view2;
        Aweme aweme3;
        VideoItemParams videoItemParams = this.b;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || (aweme2 = this.s) == null || (view = this.f11130t) == null || (view2 = this.r) == null) {
            return;
        }
        VideoItemParams videoItemParams2 = this.b;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (videoItemParams2 != null) {
            aweme3 = videoItemParams2.getAweme();
        } else {
            aweme3 = null;
        }
        if (!C1684140ton.LIZ(aweme3)) {
            return;
        }
        ALog.i("FeedMLVideoMidAdsBottomGroupPresenter", "resizeVideo");
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        Context context = getQContext().context();
        View view3 = this.a;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.p4__res_0x7f0a6af9);
        }
        anonymousClass1454.LJIIIZ(context, aweme, view2, aweme2, view, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, false, "FeedMLVideoMidAdsBottomGroupPresenter");
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        VerticalViewPager verticalViewPagerLJFF;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedViewPagerContext feedViewPagerContext;
        AnonymousClass1457 anonymousClass1457;
        MutableLiveData<Boolean> mutableLiveData;
        AnonymousClass1457 anonymousClass14572;
        MutableLiveData<Boolean> mutableLiveData2;
        FeedItemFragmentVM feedItemFragmentVM;
        MutableLiveData<Boolean> mutableLiveData3;
        FeedItemFragmentVM feedItemFragmentVM2;
        QLiveData<C1690660tzJ> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM3;
        QLiveData<C1690660tzJ> qLiveData2;
        FeedItemFragmentVM feedItemFragmentVM4;
        QLiveData<Boolean> qLiveData3;
        super.unBindSafe();
        VideoItemParams videoItemParams = this.b;
        if (videoItemParams != null && videoItemParams.getAweme() != null) {
            ALog.i("FeedMLVideoMidAdsBottomGroupPresenter", "unBindSafe");
            AObserverS263S0100000_33 aObserverS263S0100000_33 = this.e;
            if (aObserverS263S0100000_33 != null && (feedItemFragmentVM4 = this.c) != null && (qLiveData3 = feedItemFragmentVM4.b) != null) {
                qLiveData3.removeObserver(aObserverS263S0100000_33);
            }
            AObserverS263S0100000_33 aObserverS263S0100000_332 = this.f;
            if (aObserverS263S0100000_332 != null && (feedItemFragmentVM3 = this.c) != null && (qLiveData2 = feedItemFragmentVM3.K4) != null) {
                qLiveData2.removeObserver(aObserverS263S0100000_332);
            }
            AObserverS263S0100000_33 aObserverS263S0100000_333 = this.g;
            if (aObserverS263S0100000_333 != null && (feedItemFragmentVM2 = this.c) != null && (qLiveData = feedItemFragmentVM2.L4) != null) {
                qLiveData.removeObserver(aObserverS263S0100000_333);
            }
            AObserverS263S0100000_33 aObserverS263S0100000_334 = this.h;
            if (aObserverS263S0100000_334 != null && (feedItemFragmentVM = this.c) != null && (mutableLiveData3 = feedItemFragmentVM.d7) != null) {
                mutableLiveData3.removeObserver(aObserverS263S0100000_334);
            }
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = null;
            this.c = null;
            C1684440tpH c1684440tpH = this.f11129m;
            if (c1684440tpH != null && (anonymousClass14572 = this.k) != null && (mutableLiveData2 = anonymousClass14572.a) != null) {
                mutableLiveData2.removeObserver(c1684440tpH);
            }
            AObserverS263S0100000_33 aObserverS263S0100000_335 = this.n;
            if (aObserverS263S0100000_335 != null && (anonymousClass1457 = this.k) != null && (mutableLiveData = anonymousClass1457.e) != null) {
                mutableLiveData.removeObserver(aObserverS263S0100000_335);
            }
            this.f11129m = null;
            this.n = null;
            this.k = null;
            InterfaceC1684460tpJ interfaceC1684460tpJ = this.j;
            if (interfaceC1684460tpJ != null) {
                interfaceC1684460tpJ.onUnbind();
            }
            this.j = null;
            this.i = null;
            VideoItemParams videoItemParams2 = this.b;
            if (videoItemParams2 != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null && (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) != null) {
                verticalViewPagerLJFF = feedViewPagerContext.LJFF();
            } else {
                verticalViewPagerLJFF = null;
            }
            if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
                C1684320tp5 c1684320tp5 = this.o;
                if (c1684320tp5 != null) {
                    verticalViewPagerLJFF.LJJIJIL(c1684320tp5);
                }
                this.o = null;
            }
            T();
            U();
            this.b = null;
            this.s = null;
            this.f11130t = null;
            this.r = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void LI(FeedPausePlayParam feedPausePlayParam) {
        FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
        FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Na(FeedResumePlayParam feedResumePlayParam) {
        FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
        FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void eN(FeedPlayingParam feedPlayingParam) {
        FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
        FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
        FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
        FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
        FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
        FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
        FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void wm(FeedResumeParam feedResumeParam) {
        FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void yF(boolean z) {
        FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
    }

    public FeedMLVideoMidAdsBottomGroupPresenter(View view) {
        this.a = view;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void I1(FeedTryPreRenderParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void In(FeedPlayReadyParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Ks(FeedSeekStartParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void OG(FeedPlayReadyParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void PJ(FeedSeekEndParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void SL(FeedSubtitleInfoParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void a4(FeedPlayStopParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void yD(FeedResumePlayParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void qe(FeedPlayPrepareParam param) {
        String aid;
        InterfaceC1684460tpJ interfaceC1684460tpJ;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, param);
        if (AwemeRawAdExtensions.LJIIZILJ(param.getId())) {
            String id = param.getId();
            VideoItemParams videoItemParams = this.b;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(id, aid) && (interfaceC1684460tpJ = this.j) != null) {
                interfaceC1684460tpJ.LIZIZ();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [X.0tp5] */
    /* JADX WARN: Type inference failed for: r0v45, types: [X.0tpH] */
    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        VideoItemParams videoItemParams;
        FeedItemFragmentVM feedItemFragmentVM;
        AnonymousClass1457 anonymousClass1457;
        C1694320u5D c1694320u5D;
        C1025120cfr c1025120cfr;
        String eventType;
        ISimPlayer iSimPlayerLJIIJJI;
        IFeedPlayerView feedPlayerView;
        VideoSurfaceHolder videoSurfaceHolderLJ;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedViewPagerContext feedViewPagerContext;
        BaseFeedPlayerView baseFeedPlayerView;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        IFeedViewHolder viewHolderByAwemeId;
        InterfaceC1659530tB6 interfaceC1659530tB63;
        FeedPlayerContext feedPlayerContext;
        AnonymousClass1457 anonymousClass14572;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        C1025120cfr c1025120cfr2;
        FeedItemFragmentVM feedItemFragmentVM2;
        MutableLiveData<Boolean> mutableLiveData3;
        FeedItemFragmentVM feedItemFragmentVM3;
        QLiveData<C1690660tzJ> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM4;
        QLiveData<C1690660tzJ> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        C1025120cfr c1025120cfr3;
        super.onBindSafe(qModel);
        VerticalViewPager verticalViewPagerLJFF = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            this.b = videoItemParams;
            Aweme aweme = videoItemParams.getAweme();
            if (aweme == null) {
                return;
            }
            ALog.i("FeedMLVideoMidAdsBottomGroupPresenter", "onSyncBind");
            VideoItemParams videoItemParams2 = this.b;
            if (videoItemParams2 != null && (c1025120cfr3 = videoItemParams2.feedItemFragment) != null) {
                feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr3);
            } else {
                feedItemFragmentVM = null;
            }
            this.c = feedItemFragmentVM;
            if (this.e == null) {
                this.e = new AObserverS263S0100000_33(this, 134);
            }
            AObserverS263S0100000_33 aObserverS263S0100000_33 = this.e;
            if (aObserverS263S0100000_33 != null && feedItemFragmentVM != null && (qLiveData3 = feedItemFragmentVM.b) != null) {
                qLiveData3.observe(getQContext().lifecycleOwner(), aObserverS263S0100000_33);
            }
            if (this.f == null) {
                this.f = new AObserverS263S0100000_33(this, 135);
            }
            AObserverS263S0100000_33 aObserverS263S0100000_332 = this.f;
            if (aObserverS263S0100000_332 != null && (feedItemFragmentVM4 = this.c) != null && (qLiveData2 = feedItemFragmentVM4.K4) != null) {
                qLiveData2.observe(getQContext().lifecycleOwner(), aObserverS263S0100000_332);
            }
            if (this.g == null) {
                this.g = new AObserverS263S0100000_33(this, 136);
            }
            AObserverS263S0100000_33 aObserverS263S0100000_333 = this.g;
            if (aObserverS263S0100000_333 != null && (feedItemFragmentVM3 = this.c) != null && (qLiveData = feedItemFragmentVM3.L4) != null) {
                qLiveData.observe(getQContext().lifecycleOwner(), aObserverS263S0100000_333);
            }
            if (this.h == null) {
                this.h = new AObserverS263S0100000_33(this, 137);
            }
            AObserverS263S0100000_33 aObserverS263S0100000_334 = this.h;
            if (aObserverS263S0100000_334 != null && (feedItemFragmentVM2 = this.c) != null && (mutableLiveData3 = feedItemFragmentVM2.d7) != null) {
                mutableLiveData3.observe(getQContext().lifecycleOwner(), aObserverS263S0100000_334);
            }
            VideoItemParams videoItemParams3 = this.b;
            if (videoItemParams3 != null && (c1025120cfr2 = videoItemParams3.feedItemFragment) != null) {
                anonymousClass1457 = (AnonymousClass1457) ViewModelProviders.of(c1025120cfr2).get(AnonymousClass1457.class);
            } else {
                anonymousClass1457 = null;
            }
            this.k = anonymousClass1457;
            if (this.f11129m == null) {
                this.f11129m = new Observer<Boolean>() { // from class: X.0tpH
                    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
                    @Override // androidx.lifecycle.Observer
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onChanged(java.lang.Boolean r7) {
                        /*
                            r6 = this;
                            java.lang.Boolean r7 = (java.lang.Boolean) r7
                            boolean r0 = r7.booleanValue()
                            if (r0 == 0) goto L90
                            com.ss.android.ugc.aweme.longvideoplus.feed.presenter.FeedMLVideoMidAdsBottomGroupPresenter r4 = r6.a
                            boolean r0 = r4.l
                            r2 = 8
                            if (r0 != 0) goto L5f
                            r3 = 1
                            r4.l = r3
                            com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService r5 = com.ss.android.ugc.aweme.feed.danmaku.DanmakuService.LIZ()
                            java.lang.String r1 = "getService(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)
                            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r4.videoItemParams
                            r0.getClass()
                            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r4.b
                            if (r0 == 0) goto L8e
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
                        L29:
                            boolean r5 = r5.v0(r0)
                            if (r5 == 0) goto L5f
                            com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService r0 = com.ss.android.ugc.aweme.feed.danmaku.DanmakuService.LIZ()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                            boolean r0 = r0.O()
                            if (r0 == 0) goto L50
                            int r1 = android.os.Build.VERSION.SDK_INT
                            r0 = 24
                            if (r1 < r0) goto L7c
                            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                            android.app.Activity r0 = r0.getCurrentActivity()
                            if (r0 == 0) goto L7c
                            boolean r0 = r0.isInMultiWindowMode()
                            if (r0 != r3) goto L7c
                        L50:
                            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r4.getQContext()
                            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r1 = r0.getUiManager()
                            java.lang.Class<com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.uimodule.FeedDanmakuModule> r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.uimodule.FeedDanmakuModule.class
                            r1.setVisibility(r0, r2)
                            r4.q = r3
                        L5f:
                            com.ss.android.ugc.aweme.longvideoplus.feed.presenter.FeedMLVideoMidAdsBottomGroupPresenter r1 = r6.a
                            r1.getClass()
                            com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate r0 = com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate.INSTANCE
                            boolean r0 = r0.isPad()
                            if (r0 == 0) goto L7b
                            X.0u5D r0 = r1.d
                            if (r0 == 0) goto L7b
                            com.bytedance.dux.common.live_data.NextLiveData<java.lang.Integer> r1 = r0.b
                            if (r1 == 0) goto L7b
                            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                            r1.setValue(r0)
                        L7b:
                            return
                        L7c:
                            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r4.getQContext()
                            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r1 = r0.getUiManager()
                            java.lang.Class<com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.uimodule.DanmakuVerticalEntrance> r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.uimodule.DanmakuVerticalEntrance.class
                            r1.setVisibility(r0, r2)
                            r4.p = r3
                            if (r5 == 0) goto L5f
                            goto L50
                        L8e:
                            r0 = 0
                            goto L29
                        L90:
                            com.ss.android.ugc.aweme.longvideoplus.feed.presenter.FeedMLVideoMidAdsBottomGroupPresenter r0 = r6.a
                            r0.T()
                            com.ss.android.ugc.aweme.longvideoplus.feed.presenter.FeedMLVideoMidAdsBottomGroupPresenter r0 = r6.a
                            r0.U()
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1684440tpH.onChanged(java.lang.Object):void");
                    }
                };
            }
            C1684440tpH c1684440tpH = this.f11129m;
            if (c1684440tpH != null && anonymousClass1457 != null && (mutableLiveData2 = anonymousClass1457.a) != null) {
                mutableLiveData2.observe(getQContext().lifecycleOwner(), c1684440tpH);
            }
            if (this.n == null) {
                this.n = new AObserverS263S0100000_33(this, 138);
            }
            AObserverS263S0100000_33 aObserverS263S0100000_335 = this.n;
            if (aObserverS263S0100000_335 != null && (anonymousClass14572 = this.k) != null && (mutableLiveData = anonymousClass14572.e) != null) {
                mutableLiveData.observe(getQContext().lifecycleOwner(), aObserverS263S0100000_335);
            }
            FragmentActivity fragmentActivityActivity = getQContext().activity();
            if (fragmentActivityActivity != null) {
                c1694320u5D = (C1694320u5D) ViewModelProviders.of(fragmentActivityActivity).get(C1694320u5D.class);
            } else {
                c1694320u5D = null;
            }
            this.d = c1694320u5D;
            VideoItemParams videoItemParams4 = this.videoItemParams;
            if (videoItemParams4 != null) {
                videoItemParams4.longPressAwemeProvider = new InterfaceC1666630tMY() { // from class: X.0tp6
                    @Override // X.InterfaceC1666630tMY
                    public final Aweme LIZ() {
                        String eventType2;
                        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
                        FragmentActivity fragmentActivityActivity2 = this.LIZ.getQContext().activity();
                        VideoItemParams videoItemParams5 = this.LIZ.b;
                        Aweme aweme2 = null;
                        if (videoItemParams5 != null) {
                            eventType2 = videoItemParams5.getEventType();
                        } else {
                            eventType2 = null;
                        }
                        VideoItemParams videoItemParams6 = this.LIZ.b;
                        if (videoItemParams6 != null) {
                            aweme2 = videoItemParams6.getAweme();
                        }
                        return anonymousClass1454.LJIIJ(fragmentActivityActivity2, aweme2, eventType2);
                    }
                };
            }
            VideoItemParams videoItemParams5 = this.b;
            if (videoItemParams5 != null) {
                c1025120cfr = videoItemParams5.feedItemFragment;
            } else {
                c1025120cfr = null;
            }
            FragmentActivity fragmentActivityActivity2 = getQContext().activity();
            VideoItemParams videoItemParams6 = this.b;
            if (videoItemParams6 == null || (eventType = videoItemParams6.getEventType()) == null) {
                eventType = "";
            }
            VideoItemParams videoItemParams7 = this.b;
            if (videoItemParams7 != null && (interfaceC1659530tB63 = videoItemParams7.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB63.feedPlayerContext()) != null) {
                iSimPlayerLJIIJJI = feedPlayerContext.LJIIJJI();
            } else {
                iSimPlayerLJIIJJI = null;
            }
            VideoItemParams videoItemParams8 = this.b;
            if (videoItemParams8 != null && (interfaceC1659530tB62 = videoItemParams8.mFeedContext) != null && (viewHolderByAwemeId = interfaceC1659530tB62.getViewHolderByAwemeId(aweme.getAid())) != null) {
                feedPlayerView = viewHolderByAwemeId.getFeedPlayerView();
            } else {
                feedPlayerView = null;
            }
            if ((feedPlayerView instanceof BaseFeedPlayerView) && (baseFeedPlayerView = (BaseFeedPlayerView) feedPlayerView) != null) {
                videoSurfaceHolderLJ = baseFeedPlayerView.LJ();
            } else {
                videoSurfaceHolderLJ = null;
            }
            AnonymousClass1450 anonymousClass1450 = new AnonymousClass1450(aweme, c1025120cfr, fragmentActivityActivity2, "", eventType, false, R.id.p4__res_0x7f0a6af9, iSimPlayerLJIIJJI, videoSurfaceHolderLJ, new ALambdaS1018S0100000_33(this, 4), new ALambdaS970S0100000_33(this, 49));
            this.i = anonymousClass1450;
            this.j = AnonymousClass1454.LIZIZ.LIZLLL(anonymousClass1450, false);
            VideoItemParams videoItemParams9 = this.b;
            if (videoItemParams9 != null && (interfaceC1659530tB6 = videoItemParams9.mFeedContext) != null && (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) != null) {
                verticalViewPagerLJFF = feedViewPagerContext.LJFF();
            }
            if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
                if (this.o == null) {
                    this.o = new C1979607iR() { // from class: X.0tp5
                        @Override // X.C1979607iR, X.InterfaceC2287261EXx
                        public final void onCurrentPageDataChanged() {
                            InterfaceC1659530tB6 interfaceC1659530tB64;
                            FeedViewPagerContext feedViewPagerContext2;
                            InterfaceC1659530tB6 interfaceC1659530tB65;
                            FeedViewPagerContext feedViewPagerContext3;
                            Aweme awemeLJII;
                            String aid;
                            Aweme aweme2;
                            VideoItemParams videoItemParams10 = this.a.b;
                            if (videoItemParams10 != null && (interfaceC1659530tB64 = videoItemParams10.mFeedContext) != null && (feedViewPagerContext2 = interfaceC1659530tB64.feedViewPagerContext()) != null) {
                                int iLJIIIIZZ = feedViewPagerContext2.LJIIIIZZ();
                                VideoItemParams videoItemParams11 = this.a.b;
                                if (videoItemParams11 != null && (interfaceC1659530tB65 = videoItemParams11.mFeedContext) != null && (feedViewPagerContext3 = interfaceC1659530tB65.feedViewPagerContext()) != null && (awemeLJII = feedViewPagerContext3.LJII(iLJIIIIZZ)) != null && AwemeRawAdExtensions.LJIIZILJ(awemeLJII.getAid())) {
                                    VideoItemParams videoItemParams12 = this.a.b;
                                    if (videoItemParams12 != null && (aweme2 = videoItemParams12.getAweme()) != null) {
                                        aid = aweme2.getAid();
                                    } else {
                                        aid = null;
                                    }
                                    if (Intrinsics.areEqual(aid, awemeLJII.getAid())) {
                                        this.a.W();
                                        InterfaceC1684460tpJ interfaceC1684460tpJ = this.a.j;
                                        if (interfaceC1684460tpJ != null) {
                                            interfaceC1684460tpJ.LJ();
                                        }
                                    }
                                }
                            }
                        }
                    };
                }
                C1684320tp5 c1684320tp5 = this.o;
                if (c1684320tp5 != null) {
                    verticalViewPagerLJFF.LJIIIZ(c1684320tp5);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void VC(FeedPlayProgressParam param, String str) {
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param, str);
        InterfaceC1684460tpJ interfaceC1684460tpJ = this.j;
        if (interfaceC1684460tpJ != null) {
            interfaceC1684460tpJ.LJIIJ(param.LJ(), param.LIZLLL(), str);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
        Intrinsics.checkNotNullParameter(param, "param");
        InterfaceC1684460tpJ interfaceC1684460tpJ = this.j;
        if (interfaceC1684460tpJ != null) {
            interfaceC1684460tpJ.LJFF(param.LJ(), param.LIZLLL(), str);
        }
    }
}
