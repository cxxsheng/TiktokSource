package com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds;

import X.AbstractC1321470kNq;
import X.C1348700l5l;
import X.C1670160tSF;
import X.C1679780thl;
import X.C1680380tij;
import X.C1684710tpi;
import X.C1690660tzJ;
import X.C1692470u2E;
import X.C1694220u53;
import X.C1694230u54;
import X.C1695330u6q;
import X.C1CZ5;
import X.C1CZH;
import X.C510540JtR;
import X.C792950Uws;
import X.C960790b06;
import X.C960800b07;
import X.C964790b6Y;
import X.InterfaceC1659530tB6;
import X.InterfaceC1685090tqK;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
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
import com.ss.android.ugc.aweme.feed.model.VideoMuteStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.mute.api.IMuteModeService;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes28.dex */
public class AbsLVideoAdsPaymentPresenter extends C1348700l5l implements FeedPlayContextObserver, C1CZ5 {
    public boolean A;
    public boolean B;
    public final C1680380tij C;
    public final AbsLVideoAdsPaymentPresenter$playerController$1 D;
    public Aweme u;
    public boolean v;
    public final TransmitHandler w;
    public FeedItemFragmentVM x;
    public final Lazy y;
    public boolean z;

    public void LJFF(C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public void LJI(Long l) {
    }

    public void LJII(C960790b06 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public void LJIIJ(C960800b07 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public void LJIILIIL(C1684710tpi params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJIJI() {
    }

    @Override // X.C1CZ5
    public final void LJLJJI(C1670160tSF params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    public void LJJJJL() {
        this.A = false;
        this.B = true;
    }

    public void LJJJIL() {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 798));
    }

    public void LJJJJ() {
        LJJJJLI(" asyncPageUnSelected");
        this.z = false;
    }

    public final C1679780thl LJJJJI() {
        return (C1679780thl) this.y.getValue();
    }

    public void LJJJJJL() {
        this.z = false;
        this.A = true;
        this.B = false;
    }

    public long getFeedPlayerContextFlags() {
        return FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_Playing;
    }

    @Override // X.C1348700l5l
    public void LJJIZ() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        LJJJJLI(" onAsyncUnBind");
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(this);
        }
    }

    public final String LJJJJIZL() {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdsLVideo aid:");
        Aweme aweme = this.u;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0tij] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter$playerController$1] */
    public AbsLVideoAdsPaymentPresenter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AbsLVideoAdsPaymentPresenter_<init>_uiHandler");
        this.w = transmitHandler;
        this.y = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(this, 801));
        this.C = new AbstractC1321470kNq<Boolean>() { // from class: X.0tij
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                if (bool.booleanValue()) {
                    AbsLVideoAdsPaymentPresenter absLVideoAdsPaymentPresenter = this.a;
                    absLVideoAdsPaymentPresenter.v = true;
                    absLVideoAdsPaymentPresenter.LJJJIL();
                } else {
                    AbsLVideoAdsPaymentPresenter absLVideoAdsPaymentPresenter2 = this.a;
                    absLVideoAdsPaymentPresenter2.v = false;
                    absLVideoAdsPaymentPresenter2.LJJJJ();
                }
            }
        };
        new AbstractC1321470kNq<Boolean>() { // from class: X.0tik
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                if (bool.booleanValue()) {
                    this.a.LJJJIL();
                }
            }
        };
        this.D = new C1CZH() { // from class: com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter$playerController$1
            @Override // X.C1CZH
            public final void play() {
                MapModeKtxKt.runOnUiThread(this, 200L, new ALambdaS864S0100000_33(this.a, 800));
            }

            @Override // X.C1CZH
            public final void pause() {
                QLiveData<Boolean> qLiveData;
                AbsLVideoAdsPaymentPresenter absLVideoAdsPaymentPresenter = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IPaymentPlayerController pause，isPageSelected=");
                sb.append(this.a.v);
                absLVideoAdsPaymentPresenter.LJJJJLI(StringBuilderCache.release(sb));
                AbsLVideoAdsPaymentPresenter absLVideoAdsPaymentPresenter2 = this.a;
                if (!absLVideoAdsPaymentPresenter2.v) {
                    return;
                }
                absLVideoAdsPaymentPresenter2.LJJJJLI("IPaymentPlayerController pause");
                FeedItemFragmentVM feedItemFragmentVM = this.a.x;
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.g5) != null) {
                    qLiveData.setValue(Boolean.FALSE);
                }
            }
        };
    }

    public final InterfaceC1685090tqK LJJJJZ() {
        FeedParam feedParamLJJ;
        String paymentEntranceKey;
        IPaymentService iPaymentServiceLJIILJJIL;
        VideoItemParams videoItemParams = this.g;
        String aid = null;
        if (videoItemParams == null || (feedParamLJJ = videoItemParams.LJJ()) == null || (paymentEntranceKey = feedParamLJJ.getPaymentEntranceKey()) == null || (iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL()) == null) {
            return null;
        }
        Aweme aweme = this.u;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        return iPaymentServiceLJIILJJIL.LJI(aid, paymentEntranceKey);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
        FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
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
    public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
        FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
    }

    public void j9(FeedFirstFrameParam feedFirstFrameParam) {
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
    public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
        FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void wm(FeedResumeParam feedResumeParam) {
        FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void yF(boolean z) {
        FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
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

    public void LJIILJJIL(C1695330u6q paymentData) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
    }

    @Override // X.C1CZ5
    public final void LJJ(C1694230u54 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJJI(C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJJJLZIJ(C964790b6Y params) {
        Intrinsics.checkNotNullParameter(params, "params");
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
    public final void LI(FeedPausePlayParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPausePlay(this, param);
        if (this.v && !this.A) {
            this.z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPausePlay, isPlayerPaused=");
        sb.append(this.z);
        sb.append(", isPageSelected=");
        sb.append(this.v);
        sb.append(", isFragmentPaused=");
        sb.append(this.A);
        LJJJJLI(StringBuilderCache.release(sb));
    }

    public final void LJJJJLI(String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        String strLJJJJIZL = LJJJJIZL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Reflection.getOrCreateKotlinClass(getClass()).getSimpleName());
        sb.append(' ');
        sb.append(log);
        ALog.i(strLJJJJIZL, StringBuilderCache.release(sb));
    }

    public final void LJJJJLL(String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        String strLJJJJIZL = LJJJJIZL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Reflection.getOrCreateKotlinClass(getClass()).getSimpleName());
        sb.append(' ');
        sb.append(log);
        ALog.v(strLJJJJIZL, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Na(FeedResumePlayParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
        this.z = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResumePlay, isPlayerPaused=");
        sb.append(this.z);
        LJJJJLI(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void eN(FeedPlayingParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPlaying(this, param);
        this.z = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlaying, isPlayerPaused=");
        sb.append(this.z);
        LJJJJLI(StringBuilderCache.release(sb));
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        QArchLiveData<C1690660tzJ> qArchLiveData;
        QArchLiveData<C1690660tzJ> qArchLiveData2;
        QLiveData<Boolean> qLiveData;
        if (fragment == null) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        this.x = feedItemFragmentVM;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            C792950Uws.LIZIZ(qLiveData, fragment, this.f, this.C);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.x;
        if (feedItemFragmentVM2 != null && (qArchLiveData2 = feedItemFragmentVM2.M4) != null) {
            qArchLiveData2.observe(fragment, new C510540JtR(new ALambdaS917S0100000_33(this, 520)));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.x;
        if (feedItemFragmentVM3 != null && (qArchLiveData = feedItemFragmentVM3.N4) != null) {
            qArchLiveData.observe(fragment, new C510540JtR(new ALambdaS917S0100000_33(this, 521)));
        }
    }

    public final void LJJJLIIL(boolean z) {
        VideoMuteStruct videoMuteStatus = this.g.getAweme().getVideoMuteStatus();
        if (videoMuteStatus != null && videoMuteStatus.isMute() == z) {
            return;
        }
        if (this.g.getAweme().getVideoMuteStatus() == null) {
            this.g.getAweme().setVideoMuteStatus(new VideoMuteStruct());
        }
        VideoMuteStruct videoMuteStatus2 = this.g.getAweme().getVideoMuteStatus();
        if (videoMuteStatus2 != null) {
            videoMuteStatus2.setMute(z);
        }
        FeedPlayerContext feedPlayerContext = this.g.mFeedContext.feedPlayerContext();
        if (z) {
            feedPlayerContext.LJIIJ().LJFF();
        } else {
            IMuteModeService.DefaultImpls.setGlobalMuteExternal$default(MuteModeService.LIZIZ, false, null, Boolean.TRUE, "click_button", 2, null);
            feedPlayerContext.LJIIJ().LJLJLJ();
        }
    }

    public void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
    }

    @Override // X.C1348700l5l
    public void LJJIL(View view, VideoItemParams videoItemParams) {
        Aweme aweme;
        InterfaceC1685090tqK interfaceC1685090tqKLJJJJZ;
        LJJJJLI("asyncbind");
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        this.u = aweme;
        if (!C1692470u2E.LJII(aweme)) {
            LJJJJLI("asyncbind return because isLVideoADChargeContent false");
            return;
        }
        if (PaymentStatusUtils.INSTANCE.isAwemeChargeContent(this.u)) {
            LJJJJLI("asyncbind return because isAwemeChargeContent");
            return;
        }
        InterfaceC1685090tqK interfaceC1685090tqKLJJJJZ2 = LJJJJZ();
        if (interfaceC1685090tqKLJJJJZ2 != null) {
            interfaceC1685090tqKLJJJJZ2.LIZLLL(this);
        }
        AbsLVideoAdsPaymentPresenter$playerController$1 absLVideoAdsPaymentPresenter$playerController$1 = this.D;
        if (absLVideoAdsPaymentPresenter$playerController$1 != null && (interfaceC1685090tqKLJJJJZ = LJJJJZ()) != null) {
            interfaceC1685090tqKLJJJJZ.LJJIFFI(absLVideoAdsPaymentPresenter$playerController$1);
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 799));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
        Intrinsics.checkNotNullParameter(param, "param");
    }
}
