package com.bytedance.ies.ugc.aweme.photos.service.scale;

import X.C1FRZ;
import X.C284370AyW;
import X.C677270Qag;
import X.InterfaceC1656550t6I;
import X.InterfaceC2311041FRj;
import X.InterfaceC677280Qah;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.ab.PinchScaleConfig;
import com.bytedance.keva.Keva;
import com.bytedance.lottie.LottieAnimationView;
import com.bytedance.lottie.LottieComposition;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PinchGuideManager implements InterfaceC1656550t6I, InterfaceC677280Qah {
    public static final PinchGuideManager LIZ = new PinchGuideManager();
    public static final String LIZIZ;
    public static ViewGroup LIZJ;
    public static C677270Qag LIZLLL;
    public static final Lazy LJ;
    public static boolean LJFF;

    @Override // X.InterfaceC677280Qah
    public final void LIZIZ() {
        CrashlyticsWrapper.log("PinchGuideManager:load pinch animation start");
    }

    @Override // X.InterfaceC1656550t6I
    public final void LIZJ() {
        ((Keva) LJ.getValue()).storeBoolean(LIZIZ, true);
    }

    @Override // X.InterfaceC1656550t6I
    public final boolean LJI() {
        return ((Keva) LJ.getValue()).getBoolean(LIZIZ, false);
    }

    @Override // X.InterfaceC1656550t6I
    public final void clear() {
        ((Keva) LJ.getValue()).clear();
    }

    @Override // X.InterfaceC677280Qah
    public final void onTouchDown() {
        CrashlyticsWrapper.log("PinchGuideManager:pinch touch down");
        LJ();
    }

    static {
        PinchScaleConfig pinchScaleConfig = C284370AyW.LIZ;
        LIZIZ = "pinch_guide_showed_new";
        LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS322S0000000_24.get$arr$(34));
    }

    @Override // X.InterfaceC1656550t6I
    public final void LJ() {
        ViewGroup viewGroup = LIZJ;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, LIZLLL);
        }
        ViewGroup viewGroup2 = LIZJ;
        if (viewGroup2 != null) {
            viewGroup2.setTag(R.id.yk6, null);
        }
        LIZJ = null;
    }

    @Override // X.InterfaceC677280Qah
    public final void LJFF() {
        CrashlyticsWrapper.log("PinchGuideManager:pinch animation show");
        ((Keva) LJ.getValue()).storeBoolean(LIZIZ, true);
    }

    public final void LJIIIZ() {
        final C677270Qag c677270Qag = LIZLLL;
        if (c677270Qag != null) {
            LottieAnimationView lottieAnimationView = c677270Qag.a;
            if (lottieAnimationView != null) {
                lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0Qai
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c677270Qag.setVisibility(8);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c677270Qag.setVisibility(8);
                    }
                });
            }
            InterfaceC677280Qah interfaceC677280Qah = c677270Qag.c;
            if (interfaceC677280Qah != null) {
                interfaceC677280Qah.LIZIZ();
            }
            final LottieAnimationView lottieAnimationView2 = c677270Qag.a;
            if (lottieAnimationView2 != null) {
                C1FRZ c1frz = C1FRZ.LIZ;
                InterfaceC2311041FRj interfaceC2311041FRj = new InterfaceC2311041FRj() { // from class: X.0djm
                    @Override // X.InterfaceC2311041FRj
                    public final void onFailure(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        InterfaceC677280Qah animationCallBack = c677270Qag.getAnimationCallBack();
                        if (animationCallBack != null) {
                            animationCallBack.LIZ(e);
                        }
                    }

                    @Override // X.InterfaceC2311041FRj
                    public final void LIZIZ(LottieComposition lottieComposition) {
                        Intrinsics.checkNotNullParameter(lottieComposition, "lottieComposition");
                        LottieAnimationView lottieAnimationView3 = lottieAnimationView2;
                        lottieAnimationView3.setImageAssetDelegate(null);
                        lottieAnimationView3.setComposition(lottieComposition);
                        lottieAnimationView3.setRepeatCount(3);
                        C677270Qag c677270Qag2 = c677270Qag;
                        LottieAnimationView lottieAnimationView4 = c677270Qag2.a;
                        if (lottieAnimationView4 != null) {
                            lottieAnimationView4.cancelAnimation();
                        }
                        LottieAnimationView lottieAnimationView5 = c677270Qag2.a;
                        if (lottieAnimationView5 != null) {
                            lottieAnimationView5.setVisibility(0);
                        }
                        DuxTextView duxTextView = c677270Qag2.b;
                        if (duxTextView != null) {
                            duxTextView.setVisibility(0);
                        }
                        c677270Qag2.setVisibility(0);
                        LottieAnimationView lottieAnimationView6 = c677270Qag2.a;
                        if (lottieAnimationView6 != null) {
                            lottieAnimationView6.playAnimation();
                        }
                        InterfaceC677280Qah interfaceC677280Qah2 = c677270Qag2.c;
                        if (interfaceC677280Qah2 != null) {
                            interfaceC677280Qah2.LJFF();
                        }
                    }
                };
                c1frz.getClass();
                C1FRZ.LJI("commentPinch", interfaceC2311041FRj, null, true);
            }
        }
    }

    @Override // X.InterfaceC1656550t6I
    public final void LJIIIIZZ(boolean z) {
        LJFF = z;
    }

    @Override // X.InterfaceC677280Qah
    public final void LIZ(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PinchGuideManager:pinch anim load field,error message:");
        sb.append(e);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        LJ();
    }

    @Override // X.InterfaceC1656550t6I
    public final PinchGuideManager LJII(ViewGroup viewGroup) {
        if (viewGroup == null || !C284370AyW.LIZ.getPinchGuideEnable()) {
            return this;
        }
        LIZJ = viewGroup;
        if (viewGroup.getTag(R.id.yk6) != null) {
            return this;
        }
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C677270Qag c677270Qag = new C677270Qag(context);
        c677270Qag.setAnimationCallBack(LIZ);
        LIZLLL = c677270Qag;
        ViewGroup viewGroup2 = LIZJ;
        if (viewGroup2 != null) {
            viewGroup2.setTag(R.id.yk6, c677270Qag);
        }
        viewGroup.addView(LIZLLL);
        return this;
    }

    @Override // X.InterfaceC1656550t6I
    public final boolean LIZLLL(Activity activity) {
        if (activity == null) {
            return false;
        }
        DialogShowingManager companion = DialogShowingManager.Companion.getInstance(activity);
        if (companion.isSharePanelShowing(true) || companion.isCommentPanelShowing(true) || companion.isLongPressLayerShowing(true) || companion.isPadControlPlaySpeedShowing(true) || companion.isDownloadDialogShowing(true) || companion.isDownloadedVideoShareDialogShowing(true) || companion.isPrivacyDialogShowing(true) || companion.isSwipeUpGuideShowing(true) || FeedPinchService.INSTANCE.getSpeedService().LIZ() || LJFF) {
            return false;
        }
        return !((Keva) LJ.getValue()).getBoolean(LIZIZ, false);
    }
}
