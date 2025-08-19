package com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds;

import X.C1684710tpi;
import X.C1694220u53;
import X.C960790b06;
import X.C960800b07;
import X.InterpolatorC1218690hi4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.uimodule.DanmakuVerticalEntrance;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedLVideoAdsPaymentBlockPresenter extends AbsLVideoAdsPaymentPresenter {
    public View E;
    public DuxTextView F;
    public AnimatorSet G;
    public AnimatorSet H;
    public boolean I;

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter
    public final void LJJJIL() {
        super.LJJJIL();
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 804));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1348700l5l
    public final void LJJIZ() {
        super.LJJIZ();
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 806));
        this.I = false;
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter
    public final void LJJJJ() {
        super.LJJJJ();
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 805));
        this.I = false;
    }

    public final void LJJJLL() {
        QLiveData<Boolean> qLiveData;
        AnimatorSet animatorSet = this.G;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.G;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            View view = this.E;
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
            }
        }
        View view2 = this.E;
        if (view2 != null && !ViewExtensionsKt.isVisibile(view2)) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = this.x;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.U5) != null) {
            qLiveData.postValue(Boolean.FALSE);
        }
        InterpolatorC1218690hi4 interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.46f, 0.0f, 0.18f, 1.0f);
        View view3 = this.E;
        Intrinsics.checkNotNull(view3);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.play(objectAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.0tig
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                ALog.i(this.a.LJJJJIZL(), "隐藏付费阻断UI");
                View view4 = this.a.E;
                if (view4 != null) {
                    ViewExtensionsKt.makeGone(view4);
                }
            }
        });
        this.H = animatorSet3;
        AnimatorSet animatorSet4 = this.G;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
        AnimatorSet animatorSet5 = this.H;
        if (animatorSet5 != null) {
            animatorSet5.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJII(C960790b06 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJJJLL();
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJIIJ(C960800b07 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJJJLL();
    }

    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        View viewLJJIJL = getQuery().LJJIJL();
        DuxTextView duxTextView = null;
        if (viewLJJIJL != null) {
            ViewExtensionsKt.makeGone(viewLJJIJL);
        } else {
            viewLJJIJL = null;
        }
        this.E = viewLJJIJL;
        DuxTextView duxTextView2 = (DuxTextView) getQuery().LJIIJ(R.id.s6s).LJJIJL();
        if (duxTextView2 != null) {
            duxTextView2.setText("");
            duxTextView = duxTextView2;
        }
        this.F = duxTextView;
        Aweme aweme = this.u;
        if (aweme != null) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS558S0200000_33(aweme, this, 75));
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJFF(C1694220u53 params) {
        QUIManager uiManager;
        Intrinsics.checkNotNullParameter(params, "params");
        LJJJLL();
        if (this.I) {
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            if (iDanmakuServiceLIZ.O()) {
                IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
                Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
                this.g.getClass();
                if (iDanmakuServiceLIZ2.v0(this.g.getAweme())) {
                    QContext qContext = getQContext();
                    if (qContext != null && (uiManager = qContext.getUiManager()) != null) {
                        uiManager.setVisibility(DanmakuVerticalEntrance.class, 0);
                    }
                    this.I = false;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.AbsLVideoAdsPaymentPresenter, X.C1CZ5
    public final void LJIILIIL(C1684710tpi params) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(params, "params");
        AnimatorSet animatorSet = this.H;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.H;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            View view = this.E;
            if (view != null) {
                ViewExtensionsKt.LJIIIIZZ(view);
            }
        }
        View view2 = this.E;
        if (view2 != null && ViewExtensionsKt.isVisibile(view2)) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = this.x;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.U5) != null) {
            qLiveData.postValue(Boolean.TRUE);
        }
        DuxTextView duxTextView = this.F;
        if (duxTextView != null) {
            duxTextView.setText("解锁后可看");
        }
        InterpolatorC1218690hi4 interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.46f, 0.0f, 0.18f, 1.0f);
        View view3 = this.E;
        Intrinsics.checkNotNull(view3);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.play(objectAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.0tih
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view4 = this.a.E;
                if (view4 != null) {
                    ViewExtensionsKt.LJIIIIZZ(view4);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                ALog.i(this.a.LJJJJIZL(), "展示付费阻断UI");
                View view4 = this.a.E;
                if (view4 != null) {
                    ViewExtensionsKt.LJIIIIZZ(view4);
                }
            }
        });
        this.G = animatorSet3;
        AnimatorSet animatorSet4 = this.H;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
        AnimatorSet animatorSet5 = this.G;
        if (animatorSet5 == null) {
            return;
        }
        animatorSet5.start();
    }
}
