package com.bytedance.locallife.aweme.groupon.bizmodule.gesture;

import X.C1002310c54;
import X.C1002590c5W;
import X.C547560LSt;
import X.C960380azR;
import X.C972830bJW;
import X.C980010bV6;
import X.C989900bl3;
import X.C990460blx;
import X.C997300bwz;
import X.InterfaceC973680bKt;
import X.RunnableC987940bht;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.bizmodule.gesture.NearbyC2GestureView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.basic.experiment.NearbyC2SwipeUpGuideV2Experiment;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbyC2GestureView {
    public final InterfaceC973680bKt LIZ;
    public final ViewGroup LIZIZ;
    public final Lazy LIZJ;
    public final NearbyPageType LIZLLL;
    public boolean LJ;
    public final boolean LJFF;
    public final Keva LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;
    public final float LJIIJ;
    public RunnableC987940bht LJIIJJI;
    public DuxGuestureGuideLottieAnimationView LJIIL;
    public final float LJIILIIL;
    public final float LJIILJJIL;
    public ValueAnimator LJIILL;
    public AnimatorSet LJIILLIIL;
    public AnimatorSet LJIIZILJ;
    public boolean LJIJ;
    public long LJIJI;
    public float LJIJJ;
    public float LJIJJLI;
    public final int LJIL;

    public final void LIZIZ() {
        TimonTransmit.android_view_View_post(this.LIZIZ, new Runnable() { // from class: X.0bqz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                ValueAnimator valueAnimator;
                DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView;
                final NearbyC2GestureView nearbyC2GestureView = this.a;
                if (nearbyC2GestureView.LJFF) {
                    if (nearbyC2GestureView.LIZIZ.getVisibility() == 0) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(nearbyC2GestureView.LIZIZ.getContext()), R.layout.__res_0x7f0d268b, nearbyC2GestureView.LIZIZ, false);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getVisibility() == 0) {
                            ViewPropertyAnimator viewPropertyAnimatorWithEndAction = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.animate().translationY(nearbyC2GestureView.LJIILIIL).alpha(0.0f).setDuration(300L).withEndAction(new Runnable() { // from class: X.0bqy
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    nearbyC2GestureView.LIZIZ.setVisibility(8);
                                    DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView2 = nearbyC2GestureView.LJIIL;
                                    if (duxGuestureGuideLottieAnimationView2 != null) {
                                        duxGuestureGuideLottieAnimationView2.cancelAnimation();
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(nearbyC2GestureView.LIZIZ);
                                }
                            });
                            if (viewPropertyAnimatorWithEndAction != null) {
                                viewPropertyAnimatorWithEndAction.start();
                            }
                        } else {
                            nearbyC2GestureView.LIZIZ.setVisibility(8);
                            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView2 = nearbyC2GestureView.LJIIL;
                            if (duxGuestureGuideLottieAnimationView2 != null && duxGuestureGuideLottieAnimationView2.isAnimating() && (duxGuestureGuideLottieAnimationView = nearbyC2GestureView.LJIIL) != null) {
                                duxGuestureGuideLottieAnimationView.cancelAnimation();
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(nearbyC2GestureView.LIZIZ);
                        }
                        Keva keva = nearbyC2GestureView.LJI;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("guide_up");
                        sb.append(AccountProxyService.userService().getCurUserId());
                        keva.storeBoolean(StringBuilderCache.release(sb), true);
                    }
                } else if (nearbyC2GestureView.LIZIZ.getVisibility() == 0) {
                    ValueAnimator valueAnimator2 = nearbyC2GestureView.LJIILL;
                    if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = nearbyC2GestureView.LJIILL) != null) {
                        valueAnimator.end();
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(nearbyC2GestureView.LIZIZ, R.id.r0b);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "alpha", 1.0f, 0.0f);
                        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "translationY", 0.0f, nearbyC2GestureView.LJIILIIL);
                        objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
                        AnimatorSet animatorSet = new AnimatorSet();
                        nearbyC2GestureView.LJIIZILJ = animatorSet;
                        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                        animatorSet.setDuration(300L);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0br1
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationEnd(animation);
                                nearbyC2GestureView.LIZIZ.setVisibility(8);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(nearbyC2GestureView.LIZIZ);
                            }
                        });
                        animatorSet.start();
                    } else {
                        nearbyC2GestureView.LIZIZ.setVisibility(8);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(nearbyC2GestureView.LIZIZ);
                    }
                    Keva keva2 = nearbyC2GestureView.LJI;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("guide_up");
                    sb2.append(AccountProxyService.userService().getCurUserId());
                    keva2.storeBoolean(StringBuilderCache.release(sb2), true);
                }
                this.a.LJ = false;
            }
        });
        TimonTransmit.android_view_View_postDelayed(this.LIZIZ, new Runnable() { // from class: X.0bhv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C980760bWJ c980760bWJ = (C980760bWJ) this.a.LIZ.LIZJ(C980760bWJ.class);
                if (c980760bWJ != null) {
                    c980760bWJ.f.setValue(Boolean.FALSE);
                }
            }
        }, 300L);
        C1002590c5W.LIZ(this.LIZLLL).post(new C960380azR(false));
    }

    public final void LIZ(int i) {
        String enterFrom = this.LIZLLL.getEnterFrom();
        String strLIZIZ = C997300bwz.LIZIZ(this.LIZLLL);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilder.appendParam("life_homepage_fresh_type", strLIZIZ);
        eventMapBuilder.appendParam("disappear_reason", i);
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_fresh_dual_slide_guide_disappear", mapBuilder);
    }

    public final void LIZLLL(int i) {
        TimonTransmit.android_view_View_removeCallbacks(this.LIZIZ, this.LJIIJJI);
        if (this.LIZIZ.getVisibility() == 0 && this.LJ) {
            LIZIZ();
            LIZ(i);
        } else {
            if (!this.LJ) {
                return;
            }
            this.LJ = false;
            C1002590c5W.LIZ(this.LIZLLL).post(new C960380azR(false));
        }
    }

    public final boolean LIZJ(NearbyPageType nearbyPageType) {
        C990460blx lifecycleOwner = this.LIZ.getLifecycleOwner();
        if (!lifecycleOwner.e || !lifecycleOwner.f || !lifecycleOwner.g || !AccountProxyService.userService().isLogin()) {
            return false;
        }
        Keva keva = this.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("guide_up");
        sb.append(AccountProxyService.userService().getCurUserId());
        if (keva.getBoolean(StringBuilderCache.release(sb), false)) {
            return false;
        }
        DialogShowingManager dialogShowingManager = (DialogShowingManager) this.LIZJ.getValue();
        if (dialogShowingManager != null && dialogShowingManager.isPinTopUiPanelShowing(false) && nearbyPageType != NearbyPageType.PAGE_GROUP_BUY) {
            return false;
        }
        if (C989900bl3.LJIILJJIL(nearbyPageType) && nearbyPageType != NearbyPageType.PAGE_GROUP_BUY) {
            return false;
        }
        C972830bJW<CommonResourceAbility> c972830bJW = CommonResourceAbility.LJIILL;
        Boolean boolValueOf = null;
        CommonResourceAbility commonResourceAbilityLIZ = C980010bV6.LIZ(nearbyPageType, false, null);
        if (commonResourceAbilityLIZ != null) {
            boolValueOf = Boolean.valueOf(commonResourceAbilityLIZ.LIZIZ(ICommonResourceAbility.DialogVoidType.NORMAL, "dialog", "gesture_dialog").LIZ);
        }
        if (C547560LSt.LIZLLL(boolValueOf, true)) {
            return true;
        }
        return false;
    }

    public NearbyC2GestureView(FragmentActivity fragmentActivity, InterfaceC973680bKt c2Context, ViewGroup containerView) {
        Keva kevaLIZJ;
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LIZ = c2Context;
        this.LIZIZ = containerView;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(fragmentActivity, 168));
        NearbyPageType pageType = c2Context.getPageType();
        this.LIZLLL = pageType;
        NearbyC2SwipeUpGuideV2Experiment.LIZ.getClass();
        boolean z = NearbyC2SwipeUpGuideV2Experiment.LJ;
        this.LJFF = z;
        if (z) {
            kevaLIZJ = C1002590c5W.LIZJ(pageType, "repo_nearby_c2_guide_old");
        } else {
            kevaLIZJ = C1002590c5W.LIZJ(pageType, "repo_nearby_c2_guide_new");
        }
        this.LJI = kevaLIZJ;
        this.LJII = NearbyC2SwipeUpGuideV2Experiment.LIZ().getShowTimeSecond();
        this.LJIIIIZZ = NearbyC2SwipeUpGuideV2Experiment.LIZ().getShowDelaySecond();
        this.LJIIIZ = NearbyC2SwipeUpGuideV2Experiment.LIZ().getGuideTips();
        this.LJIIJ = NearbyC2SwipeUpGuideV2Experiment.LIZ().getTips_font_size();
        this.LJIILIIL = DuxUnitExtensionKt.dp2px(20);
        this.LJIILJJIL = DuxUnitExtensionKt.dp2px(4);
        Context context = c2Context.getFragment().getContext();
        Intrinsics.checkNotNull(context);
        this.LJIL = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
