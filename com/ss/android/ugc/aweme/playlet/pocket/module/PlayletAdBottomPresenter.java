package com.ss.android.ugc.aweme.playlet.pocket.module;

import X.C0LMC;
import X.C14HE;
import X.C1694870u66;
import X.C1695690u7Q;
import X.C1695730u7U;
import X.C1697090u9g;
import X.C2002107m4;
import X.C920003bv;
import X.InterfaceC1632220sT3;
import X.InterfaceC2287261EXx;
import X.InterpolatorC836940Wld;
import Y.AConsumerS116S0100000_29;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS208S0200000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.exp.PlayletPerfDegradeExp;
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
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.playfailed.SeriesRefreshVM;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.playlet.pocket.module.PlayletAdBottomPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.SeriesInteractive;
import com.ss.ugc.aweme.SeriesStructV2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class PlayletAdBottomPresenter extends QPresenter implements FeedPlayContextObserver {
    public C1694870u66 A;
    public Aweme B;
    public boolean F;
    public View c;
    public View d;
    public View e;
    public View f;
    public TextView g;
    public TextView h;
    public TextView i;
    public View j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public View f11646m;
    public View n;
    public LottieAnimationView o;
    public View p;
    public View q;
    public AnimatorSet r;
    public AnimatorSet s;

    /* renamed from: t, reason: collision with root package name */
    public AnimatorSet f11647t;
    public Disposable u;
    public boolean v;
    public int w;
    public long x;
    public boolean z;
    public final String a = "PlayletAdBottomPresenter";
    public final long b = 60;
    public int y = -1;
    public String C = "";
    public final Lazy D = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 620));
    public final C1695690u7Q E = new InterfaceC2287261EXx() { // from class: X.0u7Q
        @Override // X.InterfaceC2287261EXx
        public final /* synthetic */ void RR() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
        }

        @Override // X.InterfaceC2287261EXx
        public final void onCurrentPageDataChanged() {
            PlayletAdBottomPresenter playletAdBottomPresenter = this.a;
            if (playletAdBottomPresenter.y != 0) {
                ALog.d(playletAdBottomPresenter.a, "onCurrentPageDataChanged()，等待页面静止后动画");
                this.a.z = true;
            } else {
                playletAdBottomPresenter.W();
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
            boolean z;
            View view;
            View view2;
            View view3;
            VideoControl videoControl;
            PlayletAdBottomPresenter playletAdBottomPresenter = this.a;
            playletAdBottomPresenter.y = i;
            Aweme currentAweme = playletAdBottomPresenter.getCurrentAweme();
            if (currentAweme != null && (videoControl = currentAweme.getVideoControl()) != null && videoControl.showProgressBar == 0) {
                z = true;
            } else {
                z = false;
            }
            if (i == 1) {
                View view4 = this.a.e;
                if (view4 != null && view4.getVisibility() == 0 && (view3 = this.a.e) != null) {
                    view3.setVisibility(8);
                    return;
                }
                return;
            }
            if (i != 0) {
                return;
            }
            ALog.d(this.a.a, "SCROLL_STATE_IDLE，页面滑动完成");
            PlayletAdBottomPresenter playletAdBottomPresenter2 = this.a;
            if (playletAdBottomPresenter2.z) {
                playletAdBottomPresenter2.z = false;
                playletAdBottomPresenter2.W();
            } else {
                if (!z || (view = playletAdBottomPresenter2.j) == null || view.getVisibility() != 0 || (view2 = this.a.e) == null) {
                    return;
                }
                view2.setVisibility(0);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:102:0x014d  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0064  */
        @Override // X.InterfaceC2287261EXx, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onPageSelected(int r7) {
            /*
                Method dump skipped, instructions count: 336
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1695690u7Q.onPageSelected(int):void");
        }
    };

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    public static InterpolatorC836940Wld V() {
        return new InterpolatorC836940Wld(0.33f, 0.0f, 0.67f, 1.0f);
    }

    public final Aweme getCurrentAweme() {
        FragmentActivity fragmentActivity;
        C1694870u66 c1694870u66 = this.A;
        if (c1694870u66 != null && (fragmentActivity = c1694870u66.a) != null) {
            return C2002107m4.al1(fragmentActivity);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
    public final long getFeedPlayerContextFlags() {
        return FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.z0;
    }

    public static int Y() {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.poc.mod.PlayletAdBottomPresenter", "pacolsaf", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        VerticalViewPager verticalViewPager;
        VerticalViewPager verticalViewPager2;
        super.onUnBind();
        C1694870u66 c1694870u66 = this.A;
        if (c1694870u66 != null && (verticalViewPager2 = c1694870u66.d) != null) {
            verticalViewPager2.LJJIJIL(this.E);
        }
        C1694870u66 c1694870u662 = this.A;
        if (c1694870u662 != null && (verticalViewPager = c1694870u662.d) != null) {
            verticalViewPager.setDisableScroll(false);
        }
        ((SeriesRefreshVM) this.D.getValue()).f.setValue(null);
        reset();
    }

    public final void reset() {
        AnimatorSet animatorSet = this.f11647t;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.r;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet3 = this.s;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        Z(this.c, 1.0f, 0);
        Z(this.d, 1.0f, 8);
        Z(this.e, 1.0f, 8);
        Z(this.f, 1.0f, 8);
        Z(this.j, 1.0f, 8);
    }

    public final void a0() {
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTimer()，剩余时间 = ");
        sb.append(this.w);
        sb.append("，isTiming = ");
        sb.append(this.v);
        ALog.d(str, StringBuilderCache.release(sb));
        if (this.w >= 1 && !this.v) {
            this.v = true;
            Disposable disposable = this.u;
            if (disposable != null) {
                disposable.dispose();
            }
            this.u = Observable.timer(1L, TimeUnit.SECONDS).repeatUntil(new InterfaceC1632220sT3() { // from class: X.0u7T
                @Override // X.InterfaceC1632220sT3
                public final boolean getAsBoolean() {
                    if (this.a.w < 1) {
                        return true;
                    }
                    return false;
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS917S0100000_33(this, 592), 103), new AConsumerS116S0100000_29((Function1) new ALambdaS917S0100000_33(this, 593), 103));
        }
    }

    public final void b0() {
        ALog.d(this.a, "stopTimer()");
        this.v = false;
        Disposable disposable = this.u;
        if (disposable != null) {
            disposable.dispose();
        }
        this.u = null;
        if (this.w < 1) {
            ALog.d(this.a, "tryMoveLockToUnlock()，阻断 -> 阻断完成动画");
            AnimatorSet animatorSet = this.f11647t;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.r;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.s;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
            long j = 2;
            objectAnimatorOfFloat.setDuration(this.b * j);
            objectAnimatorOfFloat.setInterpolator(V());
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.j, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat2.setDuration(j * this.b);
            objectAnimatorOfFloat2.setInterpolator(V());
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            TimonTransmit.android_animation_Animator_addListener(animatorSet4, new AnimatorListenerAdapter() { // from class: X.0lI9
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    PlayletAdBottomPresenter.Z(this.a.j, 0.0f, 0);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    VerticalViewPager verticalViewPager;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    PlayletAdBottomPresenter.Z(this.a.f, 1.0f, 8);
                    C1694870u66 c1694870u66 = this.a.A;
                    if (c1694870u66 != null && (verticalViewPager = c1694870u66.d) != null) {
                        verticalViewPager.setDisableScroll(false);
                    }
                }
            });
            animatorSet4.start();
            this.s = animatorSet4;
        }
    }

    public final void W() {
        String desc;
        VerticalViewPager verticalViewPager;
        VerticalViewPager verticalViewPager2;
        VerticalViewPager verticalViewPager3;
        Aweme currentAweme = getCurrentAweme();
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleBottomBar()，cur aweme = ");
        Object objValueOf = null;
        if (currentAweme != null) {
            desc = currentAweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(",  aweme.adPlayletExtraInfo?.adBlockType = ");
        if (currentAweme != null) {
            objValueOf = Integer.valueOf(C1695730u7U.LJJIJIIJIL(currentAweme) ? 1 : 0);
        }
        sb.append(objValueOf);
        ALog.d(str, StringBuilderCache.release(sb));
        if (currentAweme != null && currentAweme.isAd() && C1695730u7U.LJJIJIIJIL(currentAweme)) {
            AdPlayletExtraInfo adPlayletExtraInfo = currentAweme.getAdPlayletExtraInfo();
            if (adPlayletExtraInfo != null && adPlayletExtraInfo.isForcePlayFinished()) {
                ALog.d(this.a, "开始阻断完成动画");
                C1694870u66 c1694870u66 = this.A;
                if (c1694870u66 != null && (verticalViewPager3 = c1694870u66.d) != null) {
                    verticalViewPager3.setDisableScroll(false);
                }
                c0(false);
                return;
            }
            ALog.d(this.a, "开始阻断动画");
            C1694870u66 c1694870u662 = this.A;
            if (c1694870u662 != null && (verticalViewPager2 = c1694870u662.d) != null) {
                verticalViewPager2.setDisableScroll(true);
            }
            c0(true);
            return;
        }
        ALog.d(this.a, "非阻断");
        C1694870u66 c1694870u663 = this.A;
        if (c1694870u663 != null && (verticalViewPager = c1694870u663.d) != null) {
            verticalViewPager.setDisableScroll(false);
        }
        View view = this.c;
        if (view == null || view.getVisibility() != 8) {
            return;
        }
        ALog.d(this.a, "tryShowPanel()，非阻断 -> 选集入口动画");
        View view2 = this.c;
        if (view2 != null && view2.getVisibility() == 0) {
            return;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.s;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet3 = this.f11647t;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.j, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(this.b);
        objectAnimatorOfFloat.setInterpolator(V());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.c, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(this.b);
        objectAnimatorOfFloat2.setInterpolator(V());
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.c, (Property<View, Float>) View.TRANSLATION_Y, UIUtils.dip2Px(getQContext().context(), 10.0f), 0.0f);
        objectAnimatorOfFloat3.setDuration(this.b);
        objectAnimatorOfFloat3.setInterpolator(V());
        final AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        TimonTransmit.android_animation_Animator_addListener(animatorSet4, new AnimatorListenerAdapter() { // from class: X.0lHN
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                PlayletAdBottomPresenter.Z(this.a.c, 0.0f, 0);
            }
        });
        AnimatorSet animatorSet5 = new AnimatorSet();
        animatorSet5.play(objectAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(animatorSet5, new AnimatorListenerAdapter() { // from class: X.0lHO
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                PlayletAdBottomPresenter.Z(this.a.d, 1.0f, 8);
                PlayletAdBottomPresenter.Z(this.a.j, 1.0f, 8);
                animatorSet4.start();
            }
        });
        animatorSet5.start();
        this.f11647t = animatorSet5;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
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
    public final void LLLJ(FeedPlayReadyParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onRenderReady(this, param);
        a0();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void LI(FeedPausePlayParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPausePlay(this, param);
        if (System.currentTimeMillis() - this.x >= 200 && this.v) {
            b0();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Na(FeedResumePlayParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
        this.x = System.currentTimeMillis();
        a0();
    }

    public final void X(String str) {
        String seriesFromGroupId;
        SeriesViewModel seriesViewModel;
        PlayletVideoParam playletVideoParam;
        SeriesViewModel seriesViewModel2;
        PlayletVideoParam playletVideoParam2;
        String trackParamsExtra;
        HashMap map = new HashMap();
        C1694870u66 c1694870u66 = this.A;
        SeriesStructV2 seriesStructV2 = null;
        if (c1694870u66 != null && (seriesViewModel2 = c1694870u66.e) != null && (playletVideoParam2 = seriesViewModel2.L0) != null && (trackParamsExtra = playletVideoParam2.getTrackParamsExtra()) != null && trackParamsExtra.length() > 0) {
            AhaUtil.Companion.getClass();
            Json.INSTANCE.string2JSONObject(trackParamsExtra);
        }
        C1694870u66 c1694870u662 = this.A;
        if (c1694870u662 == null || (seriesViewModel = c1694870u662.e) == null || (playletVideoParam = seriesViewModel.L0) == null || (seriesFromGroupId = playletVideoParam.getSeriesFromGroupId()) == null) {
            seriesFromGroupId = "";
        }
        map.put("from_group_id", seriesFromGroupId);
        map.put("ce_paid_entrance", CePaidEntrance.MIDROLL_AD_LOWER_RIGHT_AD_FREE.getValue());
        Aweme aweme = this.B;
        if (aweme != null) {
            seriesStructV2 = aweme.seriesInfo;
        }
        C1697090u9g.LJIILL("playlet", str, map, seriesStructV2, null, aweme);
    }

    public final void c0(final boolean z) {
        final View view;
        int iIntValue;
        final boolean z2;
        Integer numValueOf;
        int iIntValue2;
        reset();
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null) {
            return;
        }
        if (z) {
            view = this.f;
        } else {
            view = this.j;
        }
        AdPlayletExtraInfo adPlayletExtraInfo = currentAweme.getAdPlayletExtraInfo();
        if (adPlayletExtraInfo != null && 1 <= (iIntValue2 = (numValueOf = Integer.valueOf(adPlayletExtraInfo.getForcePlayTime())).intValue()) && iIntValue2 < 60) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 5;
        }
        this.w = iIntValue;
        TextView textView = this.g;
        if (textView != null) {
            String str = String.format("%d秒后可继续上滑观看", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        }
        if (this.F) {
            TextView textView2 = this.l;
            if (textView2 != null) {
                ViewExtensionsKt.LJIIIIZZ(textView2);
            }
        } else {
            TextView textView3 = this.l;
            if (textView3 != null) {
                ViewExtensionsKt.makeGone(textView3);
            }
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.c, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(this.b);
        objectAnimatorOfFloat.setInterpolator(V());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.c, (Property<View, Float>) View.TRANSLATION_Y, 0.0f, UIUtils.dip2Px(getQContext().context(), 10.0f));
        objectAnimatorOfFloat2.setDuration(this.b);
        objectAnimatorOfFloat2.setInterpolator(V());
        VideoControl videoControl = currentAweme.getVideoControl();
        if (videoControl != null && videoControl.showProgressBar == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.e, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(this.b);
        objectAnimatorOfFloat3.setInterpolator(V());
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat4.setDuration(this.b);
        objectAnimatorOfFloat4.setInterpolator(V());
        final AnimatorSet animatorSet = new AnimatorSet();
        if (z2) {
            animatorSet.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        } else {
            animatorSet.play(objectAnimatorOfFloat4);
        }
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0lHP
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z) {
                    this.a.a0();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                PlayletAdBottomPresenter.Z(this.a.d, 1.0f, 0);
                if (z2) {
                    PlayletAdBottomPresenter.Z(this.a.e, 0.0f, 0);
                }
                PlayletAdBottomPresenter playletAdBottomPresenter = this.a;
                View view2 = view;
                playletAdBottomPresenter.getClass();
                PlayletAdBottomPresenter.Z(view2, 0.0f, 0);
            }
        });
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0lHM
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                PlayletAdBottomPresenter.Z(this.a.c, 1.0f, 8);
                View view2 = this.a.c;
                if (view2 != null) {
                    view2.setTranslationY(0.0f);
                }
                animatorSet.start();
            }
        });
        animatorSet2.start();
        this.r = animatorSet2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        LottieAnimationView lottieAnimationView;
        SeriesViewModel seriesViewModel;
        MutableLiveData<SeriesStructV2> mutableLiveData;
        SeriesStructV2 value;
        SeriesInteractive seriesInteractive;
        Fragment fragment;
        C0LMC c0lmc;
        FeedPlayerContext feedPlayerContext;
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.tm_);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x2);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.y4);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._0p_res_0x7f0a0480);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._0q_res_0x7f0a0481);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2m_res_0x7f0a04cd);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2o_res_0x7f0a04cf);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2n_res_0x7f0a04ce);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2p_res_0x7f0a04d0);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._28_res_0x7f0a04e3);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2__res_0x7f0a04e5);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2l_res_0x7f0a04cc);
        this.f11646m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._29_res_0x7f0a04e4);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2k_res_0x7f0a04cb);
        this.o = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p9q);
        if (qModel instanceof C1694870u66) {
            C1694870u66 c1694870u66 = (C1694870u66) qModel;
            if (c1694870u66.a != null) {
                ALog.d(this.a, "onBind with correct model");
                this.A = c1694870u66;
                VerticalViewPager verticalViewPager = c1694870u66.d;
                if (verticalViewPager != null) {
                    verticalViewPager.LJIIIZ(this.E);
                }
                C1694870u66 c1694870u662 = this.A;
                if (c1694870u662 != null && (fragment = c1694870u662.b) != null && (c0lmc = c1694870u662.c) != null && (feedPlayerContext = c0lmc.feedPlayerContext()) != null) {
                    feedPlayerContext.observer(fragment, this);
                }
                C1694870u66 c1694870u663 = this.A;
                if (c1694870u663 != null && (seriesViewModel = c1694870u663.e) != null && (mutableLiveData = seriesViewModel.H0) != null && (value = mutableLiveData.getValue()) != null && (seriesInteractive = value.seriesInteractive) != null && seriesInteractive.enableConfig) {
                    this.C = "上滑继续观看合集";
                } else {
                    this.C = "上滑继续观看视频";
                }
                TextView textView = this.k;
                if (textView != null) {
                    textView.setText(this.C);
                }
                View view = this.d;
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    int i = C14HE.LJIIL;
                    C14HE c14he = C920003bv.LIZ;
                    Context context = QPresenterKt.getContext(this);
                    c14he.getClass();
                    layoutParams.height = UnitExtKt.LIZIZ(C14HE.LJIIJ(context));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                }
                if (PlayletPerfDegradeExp.LIZ().LIZ() && (lottieAnimationView = this.o) != null) {
                    lottieAnimationView.pauseAnimation();
                }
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

    public static void Z(View view, float f, int i) {
        if (view != null) {
            view.setVisibility(i);
            view.setAlpha(f);
        }
    }

    public final ValueAnimator U(int i, int i2, View view) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new AUListenerS208S0200000_1(view, this, 34));
        return valueAnimatorOfInt;
    }

    public static ValueAnimator T(PlayletAdBottomPresenter playletAdBottomPresenter, View view, float f, float f2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setStartDelay(0L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 217));
        return valueAnimatorOfFloat;
    }
}
