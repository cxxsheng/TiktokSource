package com.ss.android.ugc.aweme.payment.adcharge.bottomaction;

import X.C09EF;
import X.C1080410e72;
import X.C1101420eev;
import X.C1690660tzJ;
import X.C1691250u0G;
import X.C1691350u0Q;
import X.C1691380u0T;
import X.C1692420u29;
import X.C510510JtO;
import X.InterfaceC1659530tB6;
import Y.ACListenerS40S0100000_2;
import Y.AObserverS263S0100000_33;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.exp.EntertainmentLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.exp.PlayletInnerFpsOptExperiment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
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
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.FeedAds2BtnPaymentBottomActionPresenter;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate;
import com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentBottomButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonClickType;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.PreviewConfig;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.Job;

/* loaded from: classes28.dex */
public final class FeedAds2BtnPaymentBottomActionPresenter extends FeedKtAsyncPresenter implements IFeedBottomBtnPresenter {
    public Aweme A;
    public final Lazy B;
    public FeedItemFragmentVM C;
    public ValueAnimator D;
    public AnimatorSet E;
    public final C1691250u0G F;
    public boolean G;
    public final IFeedBottomBtnAbility q;
    public BaseBottomActionDelegate r;
    public AdsPaymentBottomButtonStatus s;

    /* renamed from: t, reason: collision with root package name */
    public Job f11519t;
    public View u;
    public DuxTextView v;
    public DuxTextView w;
    public FrameLayout x;
    public DuxTextView y;
    public CeWatchStatus z;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        FeedPlayerContext feedPlayerContext;
        InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(this.F);
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 740));
    }

    public final void LJJJJZ() {
        ValueAnimator valueAnimator = this.D;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        AnimatorSet animatorSet = this.E;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.E = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        FeedPlayerContext feedPlayerContext;
        LJJJJLL("onAsyncUnBind");
        InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(this.F);
        }
        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(this, 744));
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final Map<String, String> provideShowTrackParams() {
        FeedParam feedParamLJJ;
        String aid;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        if (videoItemParamsLJJIZ != null) {
            feedParamLJJ = videoItemParamsLJJIZ.LJJ();
        } else {
            feedParamLJJ = null;
        }
        Map<String, String> mapLIZIZ = C1691380u0T.LIZIZ(64, awemeLJJIJLIJ, feedParamLJJ, CeButtonClickType.CLICK, new C1691350u0Q(CeButtonStatus.NONE, this.z, CePaidEntrance.TRY_BUTTON, false), null, "FeedAdsPaymentBottomActionPresenter", false).LIZIZ();
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 == null || (aid = awemeLJJIJLIJ2.getAid()) == null) {
            aid = "";
        }
        mapLIZIZ.put("ce_item_id", aid);
        return mapLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        Long lValueOf;
        FeedPlayerContext feedPlayerContext;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ;
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        StringBuilder sb = new StringBuilder("asyncPageSelected: episode=");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String str = null;
        if (awemeLJJIJLIJ != null && (seriesStructV2 = awemeLJJIJLIJ.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            lValueOf = Long.valueOf(seriesStatsStruct.currentEpisode);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", isActivated=");
        sb.append(this.q.isActivated());
        sb.append(", btnName=");
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (commonBtnBasicInfoStructLIZ = this.q.LIZ(awemeLJJIJLIJ2)) != null) {
            str = commonBtnBasicInfoStructLIZ.btnName;
        }
        sb.append(str);
        ALog.i("FeedAdsPaymentBottomActionPresenter", sb.toString());
        if (!this.q.isActivated()) {
            AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(this, 738));
            return;
        }
        InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.observerForever(this.F);
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 739));
    }

    public final void LJJJJLI() {
        ViewGroup viewGroup;
        this.u = getQuery().LJIIJ(R.id._8h_res_0x7f0a05b8).LJJIJL();
        this.v = (DuxTextView) getQuery().LJIIJ(R.id._8d_res_0x7f0a05b4).LJJIJL();
        this.w = (DuxTextView) getQuery().LJIIJ(R.id._8j_res_0x7f0a05ba).LJJIJL();
        this.x = (FrameLayout) getQuery().LJIIJ(R.id.v_v_res_0x7f0a919c).LJJIJL();
        DuxTextView duxTextView = (DuxTextView) getQuery().LJIIJ(R.id.v_w_res_0x7f0a919d).LJJIJL();
        this.y = duxTextView;
        if (duxTextView != null) {
            View view = this.u;
            ViewParent parent = null;
            if (view != null) {
                parent = view.getParent();
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                viewGroup.setClipChildren(false);
                viewGroup.setClipToPadding(false);
            }
        }
        Float fLIZJ = C1080410e72.LIZJ(14.0f, 14.0f, 16.0f, 18.0f);
        if (fLIZJ != null) {
            float fFloatValue = fLIZJ.floatValue();
            DuxTextView duxTextView2 = this.v;
            if (duxTextView2 != null) {
                duxTextView2.setTextSize(1, fFloatValue);
            }
            DuxTextView duxTextView3 = this.w;
            if (duxTextView3 != null) {
                duxTextView3.setTextSize(1, fFloatValue);
            }
        }
        LJJJLIIL();
        LJJJJZ();
        int i = C1101420eev.LIZIZ[EntertainmentLargeFontAdaptationExp.LIZ().ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            DuxTextView duxTextView4 = this.v;
            if (duxTextView4 != null) {
                duxTextView4.setTextSize(1, 16.0f);
            }
            DuxTextView duxTextView5 = this.v;
            if (duxTextView5 != null) {
                duxTextView5.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            DuxTextView duxTextView6 = this.w;
            if (duxTextView6 != null) {
                duxTextView6.setTextSize(1, 16.0f);
            }
            DuxTextView duxTextView7 = this.w;
            if (duxTextView7 != null) {
                duxTextView7.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
    }

    public final void LJJJLIIL() {
        Long lValueOf;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStructLIZ;
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        StringBuilder sb = new StringBuilder("resetButton:  episode=");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String str = null;
        if (awemeLJJIJLIJ != null && (seriesStructV2 = awemeLJJIJLIJ.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            lValueOf = Long.valueOf(seriesStatsStruct.currentEpisode);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(",, isActivated=");
        sb.append(this.q.isActivated());
        sb.append(", btnName=");
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (commonBtnBasicInfoStructLIZ = this.q.LIZ(awemeLJJIJLIJ2)) != null) {
            str = commonBtnBasicInfoStructLIZ.btnName;
        }
        sb.append(str);
        ALog.i("FeedAdsPaymentBottomActionPresenter", sb.toString());
        this.q.LIZIZ();
        View view = this.u;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        DuxTextView duxTextView = this.y;
        if (duxTextView != null) {
            ViewExtensionsKt.makeGone(duxTextView);
        }
        DuxTextView duxTextView2 = this.w;
        if (duxTextView2 != null) {
            duxTextView2.setAlpha(1.0f);
            duxTextView2.setBackground(ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f08128c));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS40S0100000_2(duxTextView2, 3318));
        }
        LJJJLL(1.0f);
        DuxTextView duxTextView3 = this.v;
        if (duxTextView3 != null) {
            duxTextView3.setBackground(ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f08128c));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView3, new ACListenerS40S0100000_2(duxTextView3, 3319));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final void N(String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
    }

    public final void LJJJLL(float f) {
        LinearLayout.LayoutParams layoutParams;
        View view = this.x;
        if (view == null) {
            view = this.w;
        }
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view != null) {
            layoutParams2 = view.getLayoutParams();
        }
        if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.weight = f;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0u0G] */
    public FeedAds2BtnPaymentBottomActionPresenter(IFeedBottomBtnAbility ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.q = ability;
        this.s = AdsPaymentBottomButtonStatus.NONE;
        this.z = CeWatchStatus.NO_TRY;
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 242));
        this.F = new FeedPlayContextObserver() { // from class: X.0u0G
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.D0;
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
                BaseBottomActionDelegate baseBottomActionDelegate = this.a.r;
                if (baseBottomActionDelegate != null) {
                    baseBottomActionDelegate.LJIILJJIL(param);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam param, String str) {
                String aid;
                PreviewConfig previewConfigLIZ;
                PreviewConfig previewConfigLIZ2;
                CeWatchStatus ceWatchStatus;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(param, "param");
                Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
                String aid2 = null;
                if (awemeLJJIJLIJ != null) {
                    aid = awemeLJJIJLIJ.getAid();
                } else {
                    aid = null;
                }
                if (!Intrinsics.areEqual(str, aid) && (aweme = this.a.A) != null && Intrinsics.areEqual(aweme.getAid(), str)) {
                    Aweme awemeLJJIJLIJ2 = this.a.LJJIJLIJ();
                    if (awemeLJJIJLIJ2 != null) {
                        str = awemeLJJIJLIJ2.getAid();
                    } else {
                        str = null;
                    }
                }
                Aweme awemeLJJIJLIJ3 = this.a.LJJIJLIJ();
                if (awemeLJJIJLIJ3 != null) {
                    aid2 = awemeLJJIJLIJ3.getAid();
                }
                if (Intrinsics.areEqual(str, aid2) && this.a.LJJIJLIJ() != null) {
                    BaseBottomActionDelegate baseBottomActionDelegate = this.a.r;
                    if (baseBottomActionDelegate != null) {
                        baseBottomActionDelegate.LJIJJ(param, str);
                    }
                    Aweme awemeLJJIJLIJ4 = this.a.LJJIJLIJ();
                    if (awemeLJJIJLIJ4 != null && (previewConfigLIZ = C1693090u3E.LIZ(awemeLJJIJLIJ4)) != null) {
                        long j = previewConfigLIZ.endTime;
                        Aweme awemeLJJIJLIJ5 = this.a.LJJIJLIJ();
                        if (awemeLJJIJLIJ5 != null && (previewConfigLIZ2 = C1693090u3E.LIZ(awemeLJJIJLIJ5)) != null) {
                            long j2 = previewConfigLIZ2.startTime;
                            FeedAds2BtnPaymentBottomActionPresenter feedAds2BtnPaymentBottomActionPresenter = this.a;
                            long jLJ = param.LJ();
                            if (j2 <= jLJ && jLJ <= j) {
                                ceWatchStatus = CeWatchStatus.TRY;
                            } else {
                                ceWatchStatus = CeWatchStatus.TRY_END;
                            }
                            feedAds2BtnPaymentBottomActionPresenter.z = ceWatchStatus;
                        }
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }

    public final void LJJJJLL(String str) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdsLVideo aid:");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(FeedAds2BtnPaymentBottomActionPresenter.class.getSimpleName());
        sb2.append(' ');
        sb2.append(str);
        ALog.i(strRelease, StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        String operatorClzName;
        IFeedViewHolder currentViewHolderP;
        Aweme originalAweme;
        FeedParam feedParamLJJ;
        if (this.q.isActivated() && C09EF.LIZIZ(this.h)) {
            VideoItemParams videoItemParamsLJJIZ = LJJIZ();
            Aweme aweme = null;
            if (videoItemParamsLJJIZ != null && (feedParamLJJ = videoItemParamsLJJIZ.LJJ()) != null) {
                operatorClzName = feedParamLJJ.getOperatorClzName();
            } else {
                operatorClzName = null;
            }
            if (Intrinsics.areEqual(operatorClzName, "ExtDetailChatOperator")) {
                InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
                if (interfaceC1659530tB6 != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (originalAweme = currentViewHolderP.getOriginalAweme()) != null && originalAweme.isForwardAweme()) {
                    aweme = originalAweme;
                }
                this.A = aweme;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        String eventType;
        QArchLiveData<C1690660tzJ> qArchLiveData;
        QArchLiveData<C1690660tzJ> qArchLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        this.C = feedItemFragmentVM;
        if (feedItemFragmentVM != null && (qArchLiveData2 = feedItemFragmentVM.M4) != null) {
            qArchLiveData2.observe(fragment, new C510510JtO(new ALambdaS917S0100000_33(this, 505)));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.C;
        if (feedItemFragmentVM2 != null && (qArchLiveData = feedItemFragmentVM2.N4) != null) {
            qArchLiveData.observe(fragment, new C510510JtO(new ALambdaS917S0100000_33(this, 506)));
        }
        C1692420u29 c1692420u29 = PlayletInnerFpsOptExperiment.LIZ;
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        if (videoItemParamsLJJIZ != null) {
            eventType = videoItemParamsLJJIZ.getEventType();
        } else {
            eventType = null;
        }
        if (Intrinsics.areEqual(eventType, "playlet") && PlayletInnerFpsOptExperiment.LIZIZ().LIZIZ()) {
            FeedItemFragmentVM feedItemFragmentVM3 = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
            feedItemFragmentVM3.Q5.observe(fragment, new C510510JtO(new ALambdaS917S0100000_33(this, 507)));
            feedItemFragmentVM3.N5.observe(fragment, new AObserverS263S0100000_33(this, 145));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJJJJLL("onAsyncBind");
        Job job = this.f11519t;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f11519t = null;
        if (LJJIJLIJ() != null && (qModel instanceof VideoItemParams)) {
            if (!this.q.isActivated()) {
                AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(this, 743));
                return;
            } else {
                AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS558S0200000_33(this, qModel, 66));
                return;
            }
        }
        ALog.i("FeedAdsPaymentBottomActionPresenter", "onAsyncBind: return");
    }
}
