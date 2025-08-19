package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.presenter.viewpage2;

import X.AbstractC1230380i0v;
import X.C1398670mOM;
import X.InterfaceC1659530tB6;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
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
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.presenter.viewpage2.ClickDescFeedLayerViewPagerGuidePresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.widget.LayerMaskNestedScrollView;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class ClickDescFeedLayerViewPagerGuidePresenter extends AbstractC1230380i0v {
    public final Lazy q;
    public LayerMaskNestedScrollView r;
    public final C1398670mOM s;

    /* renamed from: t, reason: collision with root package name */
    public ViewPager2 f9952t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0mOM] */
    public ClickDescFeedLayerViewPagerGuidePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(342));
        this.s = new FeedPlayContextObserver() { // from class: X.0mOM
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.F0;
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
            public final void ip(FeedPlayCompletedParam param) {
                LayerMaskNestedScrollView layerMaskNestedScrollView;
                final String aid;
                String authorUid;
                Intrinsics.checkNotNullParameter(param, "param");
                int i = ((Keva) this.a.q.getValue()).getInt("show_time", 0);
                if (i < 1 && (layerMaskNestedScrollView = this.a.r) != null && !layerMaskNestedScrollView.canScrollVertically(1)) {
                    ClickDescFeedLayerViewPagerGuidePresenter clickDescFeedLayerViewPagerGuidePresenter = this.a;
                    ViewPager2 viewPager2 = clickDescFeedLayerViewPagerGuidePresenter.f9952t;
                    if (viewPager2 != null) {
                        final C1398700mOP c1398700mOP = new C1398700mOP(viewPager2);
                        c1398700mOP.LIZIZ = (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / 100) * (-1.0f);
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 100);
                        valueAnimatorOfInt.setDuration(400L);
                        valueAnimatorOfInt.setInterpolator(new InterpolatorC836940Wld(0.65f, 0.0f, 0.35f, 1.0f));
                        valueAnimatorOfInt.addUpdateListener(new AUListenerS213S0100000_29(c1398700mOP, 125));
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0mOO
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                if (c1398700mOP.LIZ.isFakeDragging()) {
                                    c1398700mOP.LIZ.endFakeDrag();
                                }
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                c1398700mOP.LIZ.beginFakeDrag();
                                c1398700mOP.LIZJ = 0;
                            }
                        });
                        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(100, 0);
                        valueAnimatorOfInt2.setDuration(400L);
                        valueAnimatorOfInt2.setInterpolator(new InterpolatorC836940Wld(0.65f, 0.0f, 0.35f, 1.0f));
                        valueAnimatorOfInt2.addUpdateListener(new AUListenerS213S0100000_29(c1398700mOP, 124));
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt2, new Animator.AnimatorListener() { // from class: X.0mON
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                c1398700mOP.LIZ.beginFakeDrag();
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                if (c1398700mOP.LIZ.isFakeDragging()) {
                                    c1398700mOP.LIZ.endFakeDrag();
                                }
                                c1398700mOP.LIZJ = 0;
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                if (c1398700mOP.LIZ.isFakeDragging()) {
                                    c1398700mOP.LIZ.endFakeDrag();
                                }
                                c1398700mOP.LIZJ = 0;
                            }
                        });
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.play(valueAnimatorOfInt2).after(4000L).after(valueAnimatorOfInt);
                        animatorSet.start();
                        Aweme aweme = clickDescFeedLayerViewPagerGuidePresenter.LJJIJIIJIL().getAweme();
                        final Function1 function1 = null;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        final String str = "";
                        if (aid == null) {
                            aid = "";
                        }
                        Aweme aweme2 = clickDescFeedLayerViewPagerGuidePresenter.LJJIJIIJIL().getAweme();
                        if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
                            str = authorUid;
                        }
                        Task.call(new Callable() { // from class: X.01xV
                            public final /* synthetic */ String a = "recommend_page";

                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                String str2 = this.a;
                                String str3 = aid;
                                String str4 = str;
                                Function1<EventMapBuilder, Unit> function12 = function1;
                                eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                                eventMapBuilderNewBuilder.appendParam("group_id", str3);
                                eventMapBuilderNewBuilder.appendParam("author_id", str4);
                                if (function12 != null) {
                                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                                    function12.invoke(eventMapBuilderNewBuilder);
                                }
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_guide_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.LayerMaskMobEvent", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.LayerMaskMobEvent$recommendGuideShowEvent$1", "call", "()V", "0");
                                return Unit.INSTANCE;
                            }
                        }, MobClickHelper.getExecutorService());
                    }
                    ((Keva) this.a.q.getValue()).storeInt("show_time", i + 1);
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

    @Override // X.AbstractC1230380i0v
    public final void LJJIJIL(Fragment fragment) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (Intrinsics.areEqual(LJJIJIIJIL().getEventType(), "homepage_hot") && (interfaceC1659530tB6 = LJJIJIIJIL().mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.observer(fragment, this.s);
        }
    }

    @Override // X.AbstractC1230380i0v
    public final void LJJIJL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewPager2 viewPager2 = (ViewPager2) getQuery().LJIIJ(R.id.znt).LJJIJL();
        this.f9952t = viewPager2;
        if (viewPager2 != null) {
            TimonTransmit.android_view_View_post(viewPager2, new Runnable() { // from class: X.0i1l
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ClickDescFeedLayerViewPagerGuidePresenter clickDescFeedLayerViewPagerGuidePresenter = this.a;
                    clickDescFeedLayerViewPagerGuidePresenter.r = (LayerMaskNestedScrollView) clickDescFeedLayerViewPagerGuidePresenter.getQuery().LJIIJ(R.id.sr_).LJJIJL();
                }
            });
        }
    }
}
