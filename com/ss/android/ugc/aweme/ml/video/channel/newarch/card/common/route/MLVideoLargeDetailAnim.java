package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.route;

import X.AnonymousClass1463;
import X.C0Y1L;
import X.C202495145a;
import X.C202496145b;
import X.C490510J5i;
import X.InterfaceC1659530tB6;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS198S0100000_13;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.route.MLVideoLargeDetailAnim;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class MLVideoLargeDetailAnim extends DetailFeedAnimExtension<FeedParam> {
    public static final C202495145a Companion = new C202495145a();
    public static C202496145b enterParams;
    public static C202496145b exitParams;
    public AnimatorSet animSet;
    public View bottomView;
    public View containerBg;
    public Aweme enterAweme;
    public boolean fragmentInitialized;
    public final Handler mainThread;
    public float offsetY;
    public IPlayerManager playerManager;
    public View topView;
    public View videoView;

    private final void initPlayerManager() {
        this.playerManager = C0Y1L.LIZIZ().LIZ();
    }

    public MLVideoLargeDetailAnim() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MLVideoLargeDetailAnim_<init>_mainThread");
        this.mainThread = transmitHandler;
    }

    public final void downgradeExitAnim() {
        getActivity().finish();
        getActivity().overridePendingTransition(R.anim.__res_0x7f01023d, R.anim.fade_out);
    }

    public final void initFragmentIfNeeded() {
        final AnonymousClass1463 anonymousClass1463;
        if (this.fragmentInitialized || getActivity().getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        final FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        KeyEventDispatcher.Component activity = getActivity();
        if ((activity instanceof AnonymousClass1463) && (anonymousClass1463 = (AnonymousClass1463) activity) != null) {
            if (!supportFragmentManager.isStateSaved()) {
                C490510J5i.LIZ(getActivity());
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0LiI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.getActivity().getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED && !supportFragmentManager.isStateSaved()) {
                            anonymousClass1463.LLLLIILL(this.a.getDetailFeedContext().LJJIL());
                        }
                    }
                });
            } else {
                getActivity().finish();
            }
            this.fragmentInitialized = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x010c  */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r8v7, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean customEnteringAnim() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.route.MLVideoLargeDetailAnim.customEnteringAnim():boolean");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customScaleExitTransition() {
        AnonymousClass1463 anonymousClass1463;
        final FrameLayout frameLayoutC0;
        Aweme aweme;
        IFeedViewHolder currentViewHolderP;
        IFeedPlayerView feedPlayerView;
        View videoView;
        IFeedViewHolder currentViewHolderP2;
        KeyEventDispatcher.Component activity = getActivity();
        if (activity instanceof AnonymousClass1463) {
            anonymousClass1463 = (AnonymousClass1463) activity;
        } else {
            anonymousClass1463 = null;
        }
        if (anonymousClass1463 == null || (frameLayoutC0 = anonymousClass1463.C0()) == null) {
            return false;
        }
        if (getDetailFeedContext().getFeedContextNullable() == null) {
            downgradeExitAnim();
            return true;
        }
        View view = this.topView;
        if (view != null) {
            ViewExtensionsKt.LJII(view);
        }
        View view2 = this.bottomView;
        if (view2 != null) {
            ViewExtensionsKt.LJII(view2);
        }
        View view3 = this.containerBg;
        if (view3 != null) {
            ViewExtensionsKt.LJII(view3);
        }
        ViewGroup viewGroup = (ViewGroup) getActivity().findViewById(R.id.hkp);
        if (viewGroup != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                viewGroup.suppressLayout(true);
            }
        } else {
            viewGroup = null;
        }
        frameLayoutC0.setVisibility(0);
        C490510J5i.LIZIZ(getActivity(), null);
        getActivity().overridePendingTransition(R.anim.__res_0x7f010428, R.anim.__res_0x7f010428);
        View view4 = this.videoView;
        if (view4 != null) {
            C202496145b c202496145b = new C202496145b();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view4, new int[2]);
            c202496145b.LIZ = r0[1] - this.offsetY;
            c202496145b.LIZIZ = 1.0f;
            C202496145b c202496145b2 = exitParams;
            Intrinsics.checkNotNull(c202496145b2);
            c202496145b2.LIZ -= this.offsetY;
            final AnimatorSet transitionAnim = getTransitionAnim(view4, viewGroup, c202496145b, c202496145b2, new Animator.AnimatorListener() { // from class: X.0Lir
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view5 = this.a.videoView;
                    if (view5 != null) {
                        ViewExtensionsKt.makeGone(view5);
                    }
                    this.a.getActivity().finish();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view5 = this.a.videoView;
                    if (view5 != null) {
                        ViewExtensionsKt.makeGone(view5);
                    }
                    this.a.getActivity().finish();
                }
            });
            if (transitionAnim != null) {
                InterfaceC1659530tB6 feedContextNullable = getDetailFeedContext().getFeedContextNullable();
                if (feedContextNullable != null && (currentViewHolderP2 = feedContextNullable.getCurrentViewHolderP()) != null) {
                    aweme = currentViewHolderP2.getAweme();
                } else {
                    aweme = null;
                }
                if (Intrinsics.areEqual(aweme, this.enterAweme)) {
                    InterfaceC1659530tB6 feedContextNullable2 = getDetailFeedContext().getFeedContextNullable();
                    if (feedContextNullable2 != null && (currentViewHolderP = feedContextNullable2.getCurrentViewHolderP()) != null && (feedPlayerView = currentViewHolderP.getFeedPlayerView()) != null && (videoView = feedPlayerView.getVideoView()) != null) {
                        ViewExtensionsKt.makeGone(videoView);
                    }
                } else {
                    View view5 = this.videoView;
                    if (view5 != null) {
                        view5.setAlpha(0.0f);
                    }
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS198S0100000_13(this, 24));
                    valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                    valueAnimatorOfFloat.setDuration(50L);
                    transitionAnim.playTogether(valueAnimatorOfFloat);
                }
            } else {
                transitionAnim = null;
            }
            view4.setLayerType(2, null);
            this.mainThread.postDelayed(new Runnable() { // from class: X.145Z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (frameLayoutC0.getVisibility() != 0) {
                        this.downgradeExitAnim();
                        return;
                    }
                    AnimatorSet animatorSet = transitionAnim;
                    if (animatorSet != null) {
                        animatorSet.start();
                    }
                    MLVideoLargeDetailAnim.Companion.getClass();
                    MLVideoLargeDetailAnim.enterParams = null;
                    MLVideoLargeDetailAnim.exitParams = null;
                }
            }, 200L);
            return true;
        }
        enterParams = null;
        this.videoView = null;
        return false;
    }

    public final AnimatorSet getTransitionAnim(View view, View view2, C202496145b c202496145b, C202496145b c202496145b2, Animator.AnimatorListener animatorListener) {
        float f = c202496145b.LIZ;
        if (view == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i = iArr[1];
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f - i, c202496145b2.LIZ - i);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 203));
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(c202496145b.LIZIZ, c202496145b2.LIZIZ);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1(view2, 202));
        valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(200L);
        if (animatorListener != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListener);
        }
        return animatorSet;
    }
}
