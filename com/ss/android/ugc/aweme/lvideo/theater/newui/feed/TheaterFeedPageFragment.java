package com.ss.android.ugc.aweme.lvideo.theater.newui.feed;

import X.AbstractC1023460cdB;
import X.C05GH;
import X.C0LMC;
import X.C1351240l9r;
import X.C2002107m4;
import X.C2146608Mj;
import X.C2254208ld;
import X.C554280Lhn;
import X.InterfaceC1351250l9s;
import X.InterfaceC2137908Ja;
import X.InterfaceC2195308c8;
import X.InterfaceC545910LMk;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RelatedVideoServiceImpl;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.exp.PaidPageRecommendExp;
import com.ss.android.ugc.aweme.exp.PayVideoPurchaseJumpCommonInnerExp;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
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
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.TheaterScene;
import com.ss.android.ugc.aweme.lvideo.theater.newui.feed.TheaterFeedPageFragment;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class TheaterFeedPageFragment extends C1351240l9r implements InterfaceC2137908Ja, FeedPlayContextObserver {
    public View H0;
    public C2254208ld L0;
    public String P0;
    public final Lazy T = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, LivePhotoEditExperiments.DEFAULT));
    public final Lazy U = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 523));
    public final Lazy V = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 524));
    public int V0;
    public VerticalViewPager W;

    /* renamed from: X, reason: collision with root package name */
    public Aweme f11154X;

    /* renamed from: Y, reason: collision with root package name */
    public long f11155Y;
    public final Lazy Z;
    public int b1;

    @Override // X.C1351240l9r
    public final String getEnterFrom() {
        return "theater_feed_page";
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/lvideo/theater/newui/feed/TheaterFeedPageFragment";
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TheaterFeedPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
    public final long getFeedPlayerContextFlags() {
        return FeedPlayContextObserver.z0 | FeedPlayContextObserver.F0 | FeedPlayContextObserver.T0 | FeedPlayContextObserver.C0;
    }

    public final TheaterFeedViewModel kW() {
        return (TheaterFeedViewModel) this.Z.getValue();
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.u.feedPlayerContext().removeObserverForever(this);
    }

    public final boolean hW() {
        String str;
        TheaterFeedViewModel theaterFeedViewModelKW = kW();
        if (theaterFeedViewModelKW != null) {
            str = theaterFeedViewModelKW.D;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, String.valueOf(TheaterScene.PaymentRecommend.getValue()))) {
            return PaidPageRecommendExp.LIZ();
        }
        if (Intrinsics.areEqual(str, String.valueOf(TheaterScene.PayVideoPaid.getValue()))) {
            return ((Boolean) PayVideoPurchaseJumpCommonInnerExp.LIZ.getValue()).booleanValue();
        }
        return false;
    }

    public final boolean jW() {
        String str;
        TheaterFeedViewModel theaterFeedViewModelKW = kW();
        String str2 = null;
        if (theaterFeedViewModelKW != null) {
            str = theaterFeedViewModelKW.D;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, String.valueOf(TheaterScene.PaymentRecommend.getValue()))) {
            TheaterFeedViewModel theaterFeedViewModelKW2 = kW();
            if (theaterFeedViewModelKW2 != null) {
                str2 = theaterFeedViewModelKW2.D;
            }
            if (!Intrinsics.areEqual(str2, String.valueOf(TheaterScene.PayVideoPaid.getValue()))) {
                return false;
            }
            return true;
        }
        return true;
    }

    public TheaterFeedPageFragment() {
        new CleanModeCommand(true, "TheaterFeedPageFragment");
        this.Z = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 602));
        this.P0 = "";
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
    public final void Na(FeedResumePlayParam feedResumePlayParam) {
        FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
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
    public final void yD(FeedResumePlayParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Pz(FeedPlayProgressParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
        this.f11155Y = param.LJ();
    }

    @Override // X.InterfaceC2137908Ja
    public final void Uj(Aweme aweme) {
        Aweme aweme2 = this.f11154X;
        if (aweme2 != null && Intrinsics.areEqual(aweme2, aweme)) {
            return;
        }
        this.f11154X = aweme;
    }

    @Override // X.C1351240l9r
    public final InterfaceC1351250l9s zV(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        final TheaterFeedViewModel theaterFeedViewModelKW = kW();
        return new C554280Lhn<FlowAwemeSet>(theaterFeedViewModelKW) { // from class: X.0Lhp
            @Override // X.C554280Lhn, X.InterfaceC1351250l9s
            public final boolean isDataEmpty() {
                return ((ArrayList) this.g.kW().nl1()).isEmpty();
            }

            @Override // X.C554280Lhn, X.InterfaceC1351250l9s
            public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                InterfaceC2264641Ddj interfaceC2264641Ddj;
                Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                if (i == 2) {
                    i = 1;
                }
                super.request(i, feedParam, i2, z);
                if (i == 1 && CollectionUtils.isEmpty(this.g.kW().nl1()) && (interfaceC2264641Ddj = this.e) != null) {
                    interfaceC2264641Ddj.showLoading();
                }
            }
        };
    }

    @Override // X.C1351240l9r
    public final void initArguments(Bundle bundle) {
        super.initArguments(bundle);
        FeedParam feedParam = this.q;
        String str = feedParam.extra.get("open_selection_panel");
        if (str == null) {
            str = "";
        }
        feedParam.setOpenSelectionPanel(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void a4(FeedPlayStopParam param) {
        LVideoBriefStruct lVideoBriefStruct;
        Intrinsics.checkNotNullParameter(param, "param");
        long j = this.f11155Y;
        Aweme aweme = getAweme();
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && lVideoBriefStruct.albumInfo != null) {
            IRelatedVideoService iRelatedVideoServiceLIZ = RelatedVideoServiceImpl.LIZ();
            String aid = getAweme().getAid();
            if (aid == null) {
                aid = "";
            }
            Aweme aweme2 = getAweme();
            Intrinsics.checkNotNullExpressionValue(aweme2, "getAweme(...)");
            iRelatedVideoServiceLIZ.LJJIZ(j, aweme2, aid);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void ip(FeedPlayCompletedParam param) {
        String str;
        String aid;
        String aid2;
        String aid3;
        View rootView;
        IFeedViewHolder curViewHolder;
        InterfaceC2195308c8 feedUGView;
        IFeedViewHolder curViewHolder2;
        InterfaceC2195308c8 feedUGView2;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, param);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TheaterFeedPageFragment onPlayCompleted scene = ");
        TheaterFeedViewModel theaterFeedViewModelKW = kW();
        final View rootView2 = null;
        if (theaterFeedViewModelKW != null) {
            str = theaterFeedViewModelKW.D;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", exp = ");
        sb.append(PaidPageRecommendExp.LIZ());
        sb.append(", index = ");
        sb.append(IV());
        sb.append(", curId = ");
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", target = ");
        sb.append(this.P0);
        ALog.i("shinsubdy", StringBuilderCache.release(sb));
        if (hW() && IV() == 0) {
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null) {
                aid2 = currentAweme2.getAid();
            } else {
                aid2 = null;
            }
            if (Intrinsics.areEqual(aid2, this.P0)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TheaterFeedPageFragment showGuide index = ");
                sb2.append(IV());
                sb2.append(", curId = ");
                Aweme currentAweme3 = getCurrentAweme();
                if (currentAweme3 != null) {
                    aid3 = currentAweme3.getAid();
                } else {
                    aid3 = null;
                }
                sb2.append(aid3);
                sb2.append(", target = ");
                sb2.append(this.P0);
                sb2.append(" curView = ");
                C0LMC c0lmc = this.u;
                if (c0lmc != null && (curViewHolder2 = c0lmc.getCurViewHolder()) != null && (feedUGView2 = curViewHolder2.getFeedUGView()) != null) {
                    rootView = feedUGView2.getRootView();
                } else {
                    rootView = null;
                }
                sb2.append(rootView);
                ALog.i("shinsubdy", StringBuilderCache.release(sb2));
                final C2254208ld c2254208ld = this.L0;
                if (c2254208ld != null) {
                    C0LMC c0lmc2 = this.u;
                    if (c0lmc2 != null && (curViewHolder = c0lmc2.getCurViewHolder()) != null && (feedUGView = curViewHolder.getFeedUGView()) != null) {
                        rootView2 = feedUGView.getRootView();
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" show guide view = ");
                    sb3.append(rootView2);
                    sb3.append(", guideLayout = ");
                    sb3.append(c2254208ld.LIZIZ);
                    ALog.i("shinsubdy", StringBuilderCache.release(sb3));
                    if (rootView2 != null) {
                        View view = c2254208ld.LIZIZ;
                        if (view != null && ViewExtensionsKt.isVisibile(view)) {
                            return;
                        }
                        c2254208ld.LJII = rootView2;
                        final float translationY = rootView2.getTranslationY();
                        final float f = c2254208ld.LJ - c2254208ld.LIZLLL;
                        View view2 = c2254208ld.LIZIZ;
                        if (view2 != null) {
                            LayoutParamExtensionsKt.setLayoutMarginBottom(view2, (int) f);
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(" show guide guideInitialMarginBottom = ");
                        sb4.append(f);
                        ALog.i("shinsubdy", StringBuilderCache.release(sb4));
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                        c2254208ld.LIZJ = duration;
                        if (duration != null) {
                            TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.08lw
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationEnd(animation);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationCancel(animation);
                                    View view3 = rootView2;
                                    if (view3 != null) {
                                        view3.setTranslationY(translationY);
                                    }
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationStart(animation);
                                    View view3 = c2254208ld.LIZIZ;
                                    if (view3 != null) {
                                        view3.setVisibility(0);
                                    }
                                }
                            });
                        }
                        ValueAnimator valueAnimator = c2254208ld.LIZJ;
                        if (valueAnimator != null) {
                            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.08zM
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    Object animatedValue = it.getAnimatedValue();
                                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                    rootView2.setTranslationY(-(c2254208ld.LIZLLL * ((Float) animatedValue).floatValue()));
                                    View view3 = c2254208ld.LIZIZ;
                                    if (view3 != null) {
                                        LayoutParamExtensionsKt.setLayoutMarginBottom(view3, (int) (((int) (r3 * r0.LIZLLL)) + f));
                                    }
                                }
                            });
                        }
                        ValueAnimator valueAnimator2 = c2254208ld.LIZJ;
                        if (valueAnimator2 == null) {
                            return;
                        }
                        valueAnimator2.start();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x014e  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLJ(com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam r14) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.feed.TheaterFeedPageFragment.LLLJ(com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Integer] */
    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws NumberFormatException {
        boolean z;
        int iIntValue;
        Integer num;
        String str = GeckoXAdapter.INVALID_BUCKET_ID;
        String strValueOf = "c.s.a.u.aw.lv.th.new5.f.the4";
        super.onCreate(bundle);
        initArguments(getArguments());
        TheaterFeedViewModel theaterFeedViewModelKW = kW();
        String str2 = this.q.extra.get("aweme_ids");
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        theaterFeedViewModelKW.getClass();
        theaterFeedViewModelKW.w = str2;
        TheaterFeedViewModel theaterFeedViewModelKW2 = kW();
        String str4 = this.q.extra.get("aweme_id");
        if (str4 == null) {
            str4 = "";
        }
        theaterFeedViewModelKW2.getClass();
        theaterFeedViewModelKW2.x = str4;
        this.P0 = kW().x;
        TheaterFeedViewModel theaterFeedViewModelKW3 = kW();
        String str5 = this.q.extra.get("album_id");
        if (str5 == null) {
            str5 = "";
        }
        theaterFeedViewModelKW3.getClass();
        theaterFeedViewModelKW3.y = str5;
        TheaterFeedViewModel theaterFeedViewModelKW4 = kW();
        String str6 = this.q.extra.get("album_ids");
        if (str6 == null) {
            str6 = "";
        }
        theaterFeedViewModelKW4.getClass();
        theaterFeedViewModelKW4.z = str6;
        TheaterFeedViewModel theaterFeedViewModelKW5 = kW();
        String str7 = this.q.extra.get("episode_id");
        if (str7 == null) {
            str7 = "";
        }
        theaterFeedViewModelKW5.getClass();
        theaterFeedViewModelKW5.A = str7;
        TheaterFeedViewModel theaterFeedViewModelKW6 = kW();
        String str8 = this.q.extra.get("previous_page");
        if (str8 == null) {
            str8 = "";
        }
        theaterFeedViewModelKW6.getClass();
        theaterFeedViewModelKW6.B = str8;
        TheaterFeedViewModel theaterFeedViewModelKW7 = kW();
        String str9 = this.q.extra.get("enter_method");
        if (str9 == null) {
            str9 = "";
        }
        theaterFeedViewModelKW7.getClass();
        theaterFeedViewModelKW7.C = str9;
        TheaterFeedViewModel theaterFeedViewModelKW8 = kW();
        String str10 = this.q.extra.get("enter_scene");
        if (str10 == null) {
            str10 = "";
        }
        theaterFeedViewModelKW8.getClass();
        theaterFeedViewModelKW8.D = str10;
        TheaterFeedViewModel theaterFeedViewModelKW9 = kW();
        String str11 = this.q.extra.get("enter_type");
        if (str11 == null) {
            str11 = "";
        }
        theaterFeedViewModelKW9.getClass();
        theaterFeedViewModelKW9.Q = str11;
        TheaterFeedViewModel theaterFeedViewModelKW10 = kW();
        String str12 = this.q.extra.get("request_params");
        if (str12 == null) {
            str12 = "";
        }
        theaterFeedViewModelKW10.getClass();
        theaterFeedViewModelKW10.E = str12;
        TheaterFeedViewModel theaterFeedViewModelKW11 = kW();
        if (!Intrinsics.areEqual(this.q.extra.get("forbid_load_more"), ProfileManager.VERSION) && ComplianceBusinessServiceImpl.LIZ().isPersonalRecommendOn()) {
            z = false;
        } else {
            z = true;
        }
        theaterFeedViewModelKW11.G = z;
        TheaterFeedViewModel theaterFeedViewModelKW12 = kW();
        String str13 = this.q.extra.get(MiPushMessage.KEY_EXTRA);
        if (str13 == null) {
            str13 = "";
        }
        theaterFeedViewModelKW12.getClass();
        theaterFeedViewModelKW12.F = str13;
        kW().L = Intrinsics.areEqual(this.q.extra.get("disable_cache"), ProfileManager.VERSION);
        TheaterFeedViewModel theaterFeedViewModelKW13 = kW();
        String str14 = this.q.extra.get("feed_type");
        if (str14 == null) {
            str14 = "";
        }
        theaterFeedViewModelKW13.getClass();
        theaterFeedViewModelKW13.N = str14;
        TheaterFeedViewModel theaterFeedViewModelKW14 = kW();
        String str15 = this.q.extra.get("target_cursor");
        if (str15 == null) {
            str15 = "";
        }
        theaterFeedViewModelKW14.getClass();
        theaterFeedViewModelKW14.f11157O = str15;
        TheaterFeedViewModel theaterFeedViewModelKW15 = kW();
        this.q.extra.get("target_album_id");
        theaterFeedViewModelKW15.getClass();
        kW().I = this.q;
        TheaterFeedViewModel theaterFeedViewModelKW16 = kW();
        try {
            String str16 = this.q.extra.get("current_time");
            if (str16 == null) {
                str16 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            iIntValue = Integer.valueOf(str16).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.f.the4", "oc", "java/lang/Exception", ProfileManager.VERSION);
            iIntValue = -1;
        }
        theaterFeedViewModelKW16.f11156J = iIntValue;
        String str17 = this.q.extra.get("offset");
        if (str17 != null) {
            str3 = str17;
        }
        if (!TextUtils.isEmpty(str3)) {
            try {
                String str18 = this.q.extra.get("offset");
                if (str18 != null) {
                    str = str18;
                }
                strValueOf = Integer.valueOf(str);
                num = strValueOf;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, strValueOf, "oc", "java/lang/Exception", ProfileManager.VERSION);
                num = -1;
            }
            if (num == null || num.intValue() != -1) {
                TheaterFeedViewModel theaterFeedViewModelKW17 = kW();
                Intrinsics.checkNotNull(num);
                theaterFeedViewModelKW17.M = num.intValue();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        C0LMC c0lmc;
        Resources resources;
        ScrollableViewPager scrollableViewPager;
        FrameLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = (View) this.T.getValue();
        String str = null;
        if (view2 != null) {
            layoutParams = view2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
            layoutParams2.topMargin = StatusBarUtil.getStatusBarHeight();
            View view3 = (View) this.T.getValue();
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams2);
            }
        }
        View view4 = (View) this.U.getValue();
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS40S0100000_2(this, 3094));
        }
        View view5 = (View) this.V.getValue();
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS40S0100000_2(this, 3095));
        }
        this.W = (VerticalViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.viewpager);
        this.H0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vln);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TheaterFeedPageFragment onViewCreated enable = ");
        sb.append(hW());
        ALog.i("shinsubdy", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("TheaterFeedPageFragment onViewCreated scene = ");
        TheaterFeedViewModel theaterFeedViewModelKW = kW();
        if (theaterFeedViewModelKW != null) {
            str = theaterFeedViewModelKW.D;
        }
        sb2.append(str);
        sb2.append(", exp = ");
        sb2.append(PaidPageRecommendExp.LIZ());
        ALog.i("shinsubdy", StringBuilderCache.release(sb2));
        if (hW()) {
            VerticalViewPager verticalViewPager = this.W;
            View view6 = this.H0;
            FragmentActivity activity = getActivity();
            C2254208ld c2254208ld = new C2254208ld(verticalViewPager, view6, activity);
            if (activity != null && (scrollableViewPager = (ScrollableViewPager) activity.findViewById(R.id.viewpager)) != null) {
                scrollableViewPager.y4.add(c2254208ld.LJFF.getValue());
            }
            if (verticalViewPager != null) {
                verticalViewPager.LJIIIZ((C2146608Mj) c2254208ld.LJI.getValue());
            }
            if (view6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS42S0100000_4(c2254208ld, 413));
            }
            this.L0 = c2254208ld;
        }
        VerticalViewPager verticalViewPager2 = this.W;
        if (verticalViewPager2 != null) {
            FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
            String eventType = this.q.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            companion.create(eventType).LIZIZ(verticalViewPager2);
        }
        DmtStatusView dmtStatusView = this.c;
        DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
        builder.LJ(R.string.__res_0x7f11b48d, new ACListenerS40S0100000_2(this, 3093));
        dmtStatusView.setBuilder(builder);
        BaseDataFlowViewModel.this.j.observe(this, new C05GH(new ALambdaS897S0100000_13(this, 552)));
        BaseDataFlowViewModel.this.i.observe(this, new C05GH(new ALambdaS897S0100000_13(this, 553)));
        BaseDataFlowViewModel.this.c.observe(this, new C05GH(new ALambdaS897S0100000_13(this, 554)));
        BaseDataFlowViewModel.this.n.observe(this, new C05GH(new ALambdaS897S0100000_13(this, 555)));
        kW().P.observe(this, new C05GH(new ALambdaS904S0100000_20(this, 247)));
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            C2002107m4.Yk1(activity2, activity2, this);
        }
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 3096);
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getActivity());
        builder2.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder2.title(R.string.__res_0x7f11b48d);
        builder2.desc(R.string.__res_0x7f11b489);
        ButtonStyle buttonStyle = ButtonStyle.BORDER;
        builder2.button(buttonStyle, R.string.__res_0x7f11b495, aCListenerS40S0100000_2);
        DmtDefaultStatus dmtDefaultStatusBuild = builder2.build();
        DmtDefaultStatus.Builder builder3 = new DmtDefaultStatus.Builder(getActivity());
        builder3.title(R.string.__res_0x7f1150e1);
        builder3.desc(R.string.__res_0x7f115412);
        builder3.button(buttonStyle, R.string.__res_0x7f11b495, aCListenerS40S0100000_2);
        DmtDefaultStatus dmtDefaultStatusBuild2 = builder3.build();
        DmtStatusView dmtStatusView2 = this.c;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild2);
        dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
        Context context = getContext();
        if (context != null && (resources = context.getResources()) != null) {
            this.c.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.TextReverse));
        }
        this.u.feedPlayerContext().observerForever(this);
        if (jW() && (c0lmc = this.u) != null) {
            c0lmc.U = new InterfaceC545910LMk() { // from class: X.0uFu
                @Override // X.InterfaceC545910LMk
                public final void LIZ(int i) {
                    String aid;
                    TheaterFeedPageFragment theaterFeedPageFragment = this.LIZ;
                    theaterFeedPageFragment.V0 = theaterFeedPageFragment.b1;
                    Aweme currentAweme = theaterFeedPageFragment.getCurrentAweme();
                    if (currentAweme != null) {
                        aid = currentAweme.getAid();
                    } else {
                        aid = null;
                    }
                    theaterFeedPageFragment.b1 = !Intrinsics.areEqual(aid, this.LIZ.P0) ? 1 : 0;
                    if (ComplianceBusinessServiceImpl.LIZ().isPersonalRecommendOn()) {
                        if (!TextUtils.equals(this.LIZ.kW().Q, "more_recommend") || this.LIZ.kW().K) {
                            if (!TextUtils.equals(this.LIZ.kW().Q, "more_recommend") && this.LIZ.jW()) {
                                TheaterFeedPageFragment theaterFeedPageFragment2 = this.LIZ;
                                if (theaterFeedPageFragment2.V0 != 0 || theaterFeedPageFragment2.b1 != 1) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        FragmentActivity activity3 = this.LIZ.getActivity();
                        if (activity3 != null) {
                            IDuxToastOperation iDuxToastOperationLJFF = DuxToastV2.INSTANCE.LJFF(activity3, new DuxToastContent.DuxToastTextContent("正在播放推荐内容"), null, new DuxToastTopLocation(0, (int) (((-UIUtils.getScreenHeight(r4.getContext())) / 2) + UIUtils.dip2Px(this.LIZ.getContext(), 51.0f) + UIUtils.getStatusBarHeight(r4.getContext()))), 3000, false, false, false);
                            if (iDuxToastOperationLJFF != null) {
                                iDuxToastOperationLJFF.makeShow(3000, 17);
                            }
                        }
                        this.LIZ.kW().K = true;
                    }
                }
            };
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d36fa, viewGroup, false);
    }
}
