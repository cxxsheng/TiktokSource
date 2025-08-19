package com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.component;

import X.C096W;
import X.C1398600mOF;
import X.C14HE;
import X.C1690660tzJ;
import X.C2229908hi;
import X.C2230108hk;
import X.C788130Up6;
import X.C854003Ff;
import X.C920003bv;
import X.InterfaceC1659530tB6;
import X.InterfaceC2195308c8;
import Y.AObjectS144S0100000_4;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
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
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeConfig;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeManager;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.component.FeedVideoPlayerCtrlCleanModeComponent;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class FeedVideoPlayerCtrlCleanModeComponent extends AbsFeedComponent implements C096W {
    public final Lazy j;
    public Job k;
    public AnimatorSet l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9985m;
    public final C1398600mOF n;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedVideoPlayerCtrlCleanModeComponent";
    }

    @Override // X.C096W
    public final boolean Rj1() {
        return FeedVideoPlayerCtrlModeManager.LIZLLL(this.a);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        View viewLJL = LJL();
        if (viewLJL != null) {
            ViewExtensionsKt.makeGone(viewLJL);
        }
    }

    @Override // X.C096W
    public final boolean isAnimating() {
        AnimatorSet animatorSet = this.l;
        if (animatorSet == null || !animatorSet.isRunning()) {
            return false;
        }
        return true;
    }

    public final View LJL() {
        InterfaceC2195308c8 feedUGView;
        View rootView;
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null && (feedUGView = currentViewHolderP.getFeedUGView()) != null && (rootView = feedUGView.getRootView()) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4hi_res_0x7f0ac5d9);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        if (this.a.getFragmentP() != null) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(C096W.class, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        C2230108hk.LIZ(FeedVideoPlayerCtrlModeManager.ExitPlayerCtrlModeType.OTHER, this.a);
        C2230108hk.LIZIZ(this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0mOF] */
    public FeedVideoPlayerCtrlCleanModeComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(417));
        this.f9985m = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 259));
        this.n = new FeedPlayContextObserver() { // from class: X.0mOF
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.F0 | FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_PausePlay;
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
            public final void eN(FeedPlayingParam feedPlayingParam) {
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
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
                Aweme forwardItem;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, param);
                String id = param.getId();
                Aweme currentItem = feedContext.feedDataContext().getCurrentItem();
                Aweme currentItem2 = feedContext.feedDataContext().getCurrentItem();
                if (currentItem2 != null) {
                    forwardItem = currentItem2.getForwardItem();
                } else {
                    forwardItem = null;
                }
                if (C2229808hh.LIZ(currentItem, forwardItem, id)) {
                    C2230108hk.LIZIZ(feedContext);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam param) {
                Aweme forwardItem;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
                if (FeedVideoPlayerCtrlModeManager.LIZLLL(feedContext)) {
                    String id = param.getId();
                    Aweme currentItem = feedContext.feedDataContext().getCurrentItem();
                    Aweme currentItem2 = feedContext.feedDataContext().getCurrentItem();
                    if (currentItem2 != null) {
                        forwardItem = currentItem2.getForwardItem();
                    } else {
                        forwardItem = null;
                    }
                    if (C2229808hh.LIZ(currentItem, forwardItem, id)) {
                        FeedVideoPlayerCtrlCleanModeComponent feedVideoPlayerCtrlCleanModeComponent = this.a;
                        feedVideoPlayerCtrlCleanModeComponent.getClass();
                        C2230008hj c2230008hjLIZ = C2229908hi.LIZ(feedVideoPlayerCtrlCleanModeComponent.a.getFragmentP());
                        if (c2230008hjLIZ.d <= 0) {
                            c2230008hjLIZ.d = System.currentTimeMillis();
                        }
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, param);
                if (FeedVideoPlayerCtrlModeConfig.LIZ().LJIIIIZZ() == 1 && CleanModeService.INSTANCE.isCleanModeOn(this.a.getFragment(), this.a.getEventType())) {
                    Integer value = C2229908hi.LIZ(feedContext.getFragmentP()).b.getValue();
                    if (value == null || value.intValue() != 1) {
                        FeedVideoPlayerCtrlModeManager.LIZIZ(FeedVideoPlayerCtrlModeManager.ExitPlayerCtrlModeType.VIDEO_FINISH, feedContext);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }

    public static void LJJZ(FeedVideoPlayerCtrlCleanModeComponent feedVideoPlayerCtrlCleanModeComponent) {
        LifecycleCoroutineScope lifecycleScope;
        long jLIZJ = FeedVideoPlayerCtrlModeConfig.LIZ().LIZJ();
        Job job = feedVideoPlayerCtrlCleanModeComponent.k;
        Job jobLaunch$default = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (jLIZJ > 0) {
            Fragment fragmentP = feedVideoPlayerCtrlCleanModeComponent.a.getFragmentP();
            if (fragmentP != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragmentP)) != null) {
                jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FeedVideoPlayerCtrlCleanModeComponent$countDown$1(jLIZJ, feedVideoPlayerCtrlCleanModeComponent, null), 2, null);
            }
            feedVideoPlayerCtrlCleanModeComponent.k = jobLaunch$default;
        }
    }

    public final void LJLIL(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View rootView;
        View rootView2;
        InterfaceC2195308c8 currentFeedUGViewP;
        View rootView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current command from player ctrl, stateOn = ");
        sb.append(z);
        sb.append(' ');
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        final View viewLJL = LJL();
        if (viewLJL == null) {
            return;
        }
        if (FeedVideoPlayerCtrlModeConfig.LIZ().LJII() == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJL, R.id._4hn_res_0x7f0ac5de);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJL, R.id._4hq_res_0x7f0ac5e1);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            }
        }
        if (z) {
            int i = C14HE.LJIIL;
            if (!C920003bv.LIZ.LJIIIIZZ && (currentFeedUGViewP = this.a.getCurrentFeedUGViewP()) != null && (rootView3 = currentFeedUGViewP.getRootView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView3, R.id.ija)) != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                int iLIZIZ = HomepageCommonService.LJII().LIZIZ();
                if (layoutParams != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (marginLayoutParams.bottomMargin != iLIZIZ) {
                        marginLayoutParams.bottomMargin = iLIZIZ;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams);
                    }
                }
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.addUpdateListener(new AUListenerS189S0100000_1(viewLJL, 139));
            Intrinsics.checkNotNull(duration);
            TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.096a
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    ViewExtensionsKt.LJIIIIZZ(viewLJL);
                }
            });
            ValueAnimator duration2 = ValueAnimator.ofFloat(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0.0f).setDuration(200L);
            duration2.addUpdateListener(new AUListenerS189S0100000_1(viewLJL, 140));
            AnimatorSet animatorSet = new AnimatorSet();
            this.l = animatorSet;
            animatorSet.playTogether(duration, duration2);
            AnimatorSet animatorSet2 = this.l;
            if (animatorSet2 != null) {
                animatorSet2.start();
            }
            this.a.feedPlayerContext().LJ().hidePlayIcon();
            C2229908hi.LIZ(this.a.getFragmentP()).b.postValue(-1);
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FeedVideoPlayerCtrlCleanModeComponent_handleSeekBarVisibility");
            transmitHandler.postDelayed(new Runnable() { // from class: X.096Z
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r4 = this;
                        com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.component.FeedVideoPlayerCtrlCleanModeComponent r1 = r4.a
                        X.0tB6 r0 = r1.a
                        com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r0.getCurrentViewHolderP()
                        r3 = 0
                        if (r0 == 0) goto L37
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.getVideoItemParams()
                        if (r0 == 0) goto L37
                        int r0 = r0.canDragSeekBarBeforeEnterCleanMode
                        r2 = 1
                        if (r0 != r2) goto L37
                    L16:
                        android.view.View r1 = r1.LJL()
                        if (r1 == 0) goto L36
                        r0 = 2131376895(0x7f0a3aff, float:1.8373979E38)
                        android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                        if (r1 == 0) goto L36
                        if (r2 != 0) goto L29
                        r3 = 8
                    L29:
                        r1.setVisibility(r3)
                        r0 = 2131393465(0x7f0a7bb9, float:1.8407587E38)
                        android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                        r0.setEnabled(r2)
                    L36:
                        return
                    L37:
                        r2 = 0
                        goto L16
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C096Z.run():void");
                }
            }, 100L);
            UtilsKt.LIZLLL(viewLJL, new ALambdaS910S0100000_26(viewLJL, 189));
            return;
        }
        ValueAnimator duration3 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
        duration3.addUpdateListener(new AUListenerS189S0100000_1(viewLJL, 141));
        Intrinsics.checkNotNull(duration3);
        TimonTransmit.android_animation_Animator_addListener(duration3, new Animator.AnimatorListener() { // from class: X.085t
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ViewExtensionsKt.makeGone(viewLJL);
            }
        });
        ValueAnimator duration4 = ValueAnimator.ofFloat(0.0f, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))).setDuration(200L);
        duration4.addUpdateListener(new AUListenerS189S0100000_1(viewLJL, 144));
        InterfaceC2195308c8 currentFeedUGViewP2 = this.a.getCurrentFeedUGViewP();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
        if (currentFeedUGViewP2 != null && (rootView2 = currentFeedUGViewP2.getRootView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.jm);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        ValueAnimator duration5 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration5.addUpdateListener(new AUListenerS189S0100000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 142));
        InterfaceC2195308c8 currentFeedUGViewP3 = this.a.getCurrentFeedUGViewP();
        if (currentFeedUGViewP3 != null && (rootView = currentFeedUGViewP3.getRootView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.j8a);
        }
        ValueAnimator duration6 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration6.addUpdateListener(new AUListenerS189S0100000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, 143));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.l = animatorSet3;
        animatorSet3.playTogether(duration3, duration4, duration5, duration6);
        AnimatorSet animatorSet4 = this.l;
        if (animatorSet4 != null) {
            animatorSet4.start();
        }
        C2230108hk.LIZ(FeedVideoPlayerCtrlModeManager.ExitPlayerCtrlModeType.OTHER, this.a);
        C2230108hk.LIZIZ(this.a);
        if (!this.a.feedPlayerContext().LJIJI(getCurrentAweme())) {
            return;
        }
        this.a.feedPlayerContext().LJ().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragmentP;
        if (!FeedVideoPlayerCtrlModeManager.LJFF(this.a)) {
            Fragment fragment = getFragment();
            if (fragment != null) {
                this.a.feedPlayerContext().observer(fragment, this.n);
            }
            ((ICleanModeExecutor) this.j.getValue()).observeHolderClean(getFragment(), getEventType(), new AObjectS144S0100000_4(this, 52));
            Fragment fragmentP2 = this.a.getFragmentP();
            if (fragmentP2 != null) {
                C2229908hi.LIZ(fragmentP2).a.observe(fragmentP2, new C854003Ff(new ALambdaS888S0100000_4(this, 220)));
                C2229908hi.LIZ(fragmentP2).b.observe(fragmentP2, new C854003Ff(new ALambdaS888S0100000_4(this, 221)));
            }
            IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(LJJLIIJ(), getEventType());
            if (pinchViewModel != null) {
                pinchViewModel.TI0(getFragment(), new AObjectS144S0100000_4(this, 53));
            }
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
            if (interfaceC1659530tB6 != null && (fragmentP = interfaceC1659530tB6.getFragmentP()) != null) {
                C788130Up6.LIZ.getClass();
                C788130Up6.LIZ(C096W.class, this, fragmentP);
            }
        }
    }
}
