package com.ss.android.ugc.pendant_base.view.gift;

import X.AbstractC1131440fRL;
import X.C1044620dBJ;
import X.C1127030fKE;
import X.C1129790fOg;
import X.C1131470fRO;
import X.C1131640fRf;
import X.C1131760fRr;
import X.C1131770fRs;
import X.C1134580fWP;
import X.C1214150hak;
import X.InterfaceC1136760fZv;
import X.RunnableC1134520fWJ;
import X.RunnableC1134610fWS;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.gecko.loader.ResLoaderExtensionKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.interpolator.EaseCubicInterpolator;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager;
import com.ss.android.ugc.pendant_base.view.gift.NewGiftCenterBlock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class NewGiftCenterBlock extends AbstractC1131440fRL {
    public final NewGiftPendant b;
    public final String c;
    public ViewGroup d;
    public LottieAnimationView e;
    public LottieAnimationView f;
    public LottieAnimationView g;
    public ImageView h;
    public TextView i;
    public int j;
    public AnimatorSet k;
    public final RunnableC1134520fWJ l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC1134610fWS f14073m;
    public final C1134580fWP n;

    @Override // X.AbstractC1131440fRL, X.InterfaceC1128660fMr
    public final void LJ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.InterfaceC1130010fP2
    public final void release() {
        LJJLIIJ();
    }

    public final TextView LJJLJ() {
        TextView textView = this.i;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAwardTv");
        return null;
    }

    public final ImageView LLLFF() {
        ImageView imageView = this.h;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mGiftDefaultView");
        return null;
    }

    public final LottieAnimationView LLLIIL() {
        LottieAnimationView lottieAnimationView = this.f;
        if (lottieAnimationView != null) {
            return lottieAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mGiftGoldLottieView");
        return null;
    }

    public final ViewGroup LLLLJ() {
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mGiftLayout");
        return null;
    }

    public final LottieAnimationView LLLLL() {
        LottieAnimationView lottieAnimationView = this.e;
        if (lottieAnimationView != null) {
            return lottieAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mGiftLottieView");
        return null;
    }

    public final LottieAnimationView LLLLLIL() {
        LottieAnimationView lottieAnimationView = this.g;
        if (lottieAnimationView != null) {
            return lottieAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mGiftShineLottieView");
        return null;
    }

    @Override // X.AbstractC1131440fRL
    public final boolean LJJJZ() {
        if (!LLLLL().isAnimating() && !LLLIIL().isAnimating()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1130010fP2
    public final void hide() {
        if (this.d != null) {
            ALog.i(this.c, "hide");
            UIUtils.setViewVisibility(LLLLJ(), 8);
        }
    }

    public final void LJJLIIJ() {
        try {
            TimonTransmit.android_view_View_removeCallbacks(LLLLJ(), this.f14073m);
            TimonTransmit.android_view_View_removeCallbacks(LLLLJ(), this.l);
            AnimatorSet animatorSet = this.k;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.gi.new45", "can1ani", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i(this.c, "cancel Animation failed");
        }
        LJJLJ().setVisibility(8);
    }

    @Override // X.InterfaceC1130010fP2
    public final void show() {
        if (this.d != null) {
            ALog.i(this.c, "show");
            if (LLLLJ().getVisibility() != 0) {
                LLLLLL(new ALambdaS909S0100000_25(this, 331));
            }
        }
        LLLLLLIL();
    }

    public final void LLLLLLIL() {
        C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
        if (GiftPendantStatusManager.LJI()) {
            ALog.i(this.c, "updateCenterBlockStyle change skin");
            C1044620dBJ.LJJJZ(LLLFF(), -1);
            C1044620dBJ.LJJJLL(LLLFF(), -1);
            C1131470fRO c1131470fRO2 = GiftPendantStatusManager.LIZ;
            if (c1131470fRO2 != null) {
                c1131470fRO2.getClass();
            }
            ALog.i(this.c, "updateCenterBlockStyle change skin use defaultIconDrawable");
            LLLFF().setImageDrawable(GiftPendantStatusManager.LIZIZ());
            return;
        }
        if (GiftPendantStatusManager.LIZ() == 1) {
            ALog.i(this.c, "updateCenterBlockStyle gold");
            LLLFF().setImageResource(R.drawable.__res_0x7f084e2b);
        } else {
            ALog.i(this.c, "updateCenterBlockStyle default");
            LLLFF().setImageResource(R.drawable.__res_0x7f084e2d);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0fWJ] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0fWS] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0fWP] */
    public NewGiftCenterBlock(NewGiftPendant pendantView) {
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        this.b = pendantView;
        this.c = "NewGiftPendantBlock";
        this.j = -1;
        this.l = new Runnable() { // from class: X.0fWJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final NewGiftCenterBlock newGiftCenterBlock = this.a;
                newGiftCenterBlock.LJJLJ().setAlpha(0.0f);
                boolean zLJIIJJI = false;
                newGiftCenterBlock.LJJLJ().setVisibility(0);
                C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
                if (c1131470fRO != null) {
                    zLJIIJJI = c1131470fRO.LJIIJJI();
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(newGiftCenterBlock.LJJLJ(), "scaleX", 0.8f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(newGiftCenterBlock.LJJLJ(), "scaleY", 0.8f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(newGiftCenterBlock.LJJLJ(), "alpha", 0.0f, 1.0f);
                if (zLJIIJJI) {
                    objectAnimatorOfFloat = ObjectAnimator.ofFloat(newGiftCenterBlock.LJJLJ(), (Property<TextView, Float>) View.SCALE_X, 0.0f, 1.2f, 1.0f);
                    objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(newGiftCenterBlock.LJJLJ(), (Property<TextView, Float>) View.SCALE_Y, 0.0f, 1.2f, 1.0f);
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(200L);
                animatorSet.setInterpolator(new C1138540fcn());
                animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new C1131640fRf() { // from class: X.0fWa
                    public DelegateAnimatorListener _d_p;

                    @Override // X.C1131640fRf, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        long jLIZLLL;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ViewGroup viewGroupLLLLJ = newGiftCenterBlock.LLLLJ();
                        RunnableC1134610fWS runnableC1134610fWS = newGiftCenterBlock.f14073m;
                        C1131470fRO c1131470fRO2 = GiftPendantStatusManager.LIZ;
                        if (c1131470fRO2 != null) {
                            jLIZLLL = c1131470fRO2.LIZLLL();
                        } else {
                            jLIZLLL = 1200;
                        }
                        TimonTransmit.android_view_View_postDelayed(viewGroupLLLLJ, runnableC1134610fWS, jLIZLLL);
                        super.onAnimationEnd(animation);
                    }
                });
                animatorSet.start();
                newGiftCenterBlock.k = animatorSet;
            }
        };
        this.f14073m = new Runnable() { // from class: X.0fWS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NewGiftCenterBlock newGiftCenterBlock = this.a;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(newGiftCenterBlock.LJJLJ(), "alpha", 1.0f, 0.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(200L);
                animatorSet.setInterpolator(new C1138540fcn());
                animatorSet.play(objectAnimatorOfFloat);
                animatorSet.start();
                newGiftCenterBlock.k = animatorSet;
            }
        };
        this.n = new C1131640fRf() { // from class: X.0fWP
            public DelegateAnimatorListener _d_p;

            @Override // X.C1131640fRf
            public final void LIZ() {
                ALog.i(this.b.c, "onAnimationCancelOrEnd");
                NewGiftCenterBlock newGiftCenterBlock = this.b;
                if (newGiftCenterBlock.LLLLL().isAnimating()) {
                    newGiftCenterBlock.LLLLL().pauseAnimation();
                }
                if (newGiftCenterBlock.LLLIIL().isAnimating()) {
                    newGiftCenterBlock.LLLIIL().pauseAnimation();
                }
                newGiftCenterBlock.LLLLL().setProgress(0.0f);
                newGiftCenterBlock.LLLIIL().setProgress(0.0f);
                newGiftCenterBlock.LJJLIIJ();
                newGiftCenterBlock.LLLLL().setVisibility(8);
                newGiftCenterBlock.LLLIIL().setVisibility(8);
                newGiftCenterBlock.LLLFF().setVisibility(0);
                newGiftCenterBlock.LLLLLLIL();
            }

            @Override // X.C1131640fRf, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ALog.i(this.b.c, "onAnimationStart");
                super.onAnimationStart(animation);
            }
        };
    }

    public final void LLLLLL(Function1<? super Boolean, Unit> function1) {
        float fLIZLLL;
        C1131760fRr c1131760fRrLJII;
        C1131760fRr c1131760fRrLJII2;
        C1131760fRr c1131760fRrLJII3;
        C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
        if (GiftPendantStatusManager.LJI()) {
            LottieAnimationView lottieAnimationViewLLLLL = LLLLL();
            C1131470fRO c1131470fRO2 = GiftPendantStatusManager.LIZ;
            float fLIZLLL2 = 1.0f;
            if (c1131470fRO2 != null && (c1131760fRrLJII3 = c1131470fRO2.LJII()) != null) {
                fLIZLLL = c1131760fRrLJII3.LIZLLL();
            } else {
                fLIZLLL = 1.0f;
            }
            lottieAnimationViewLLLLL.setScaleX(fLIZLLL);
            LottieAnimationView lottieAnimationViewLLLLL2 = LLLLL();
            C1131470fRO c1131470fRO3 = GiftPendantStatusManager.LIZ;
            if (c1131470fRO3 != null && (c1131760fRrLJII2 = c1131470fRO3.LJII()) != null) {
                fLIZLLL2 = c1131760fRrLJII2.LIZLLL();
            }
            lottieAnimationViewLLLLL2.setScaleY(fLIZLLL2);
            LottieAnimationView lottieAnimationViewLLLLL3 = LLLLL();
            Context context = UGFileUtilsKt.getContext();
            C1131470fRO c1131470fRO4 = GiftPendantStatusManager.LIZ;
            if (c1131470fRO4 != null) {
                c1131760fRrLJII = c1131470fRO4.LJII();
            } else {
                c1131760fRrLJII = null;
            }
            C1131770fRs.LIZ(lottieAnimationViewLLLLL3, context, c1131760fRrLJII, function1);
            return;
        }
        if (GiftPendantStatusManager.LIZ() == 1) {
            function1.invoke(Boolean.TRUE);
            ResLoaderExtensionKt.LIZ(LLLIIL(), "aweme_ug_localres_upload", "gold_gift_pendant.zip", function1);
        } else {
            function1.invoke(Boolean.TRUE);
            ResLoaderExtensionKt.LIZ(LLLLL(), "aweme_ug_localres_upload", "new_gift_pendant.zip", function1);
        }
    }

    @Override // X.AbstractC1131440fRL, X.InterfaceC1128660fMr
    public final void updateProgress(float f) {
        int i;
        if (f >= 0.6666667f && f != 1.0f) {
            i = 1;
        } else {
            i = 0;
        }
        if (i != this.j) {
            this.j = i;
            if (i == 1) {
                ALog.i(this.c, "showGiftShine");
                UIUtils.setViewVisibility(LLLLLIL(), 0);
                if (!LLLLLIL().isAnimating()) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(LLLLLIL(), "alpha", 0.0f, 1.0f);
                    objectAnimatorOfFloat.setInterpolator(new EaseCubicInterpolator() { // from class: X.0fcp
                        {
                            PointF pointF = this.mControlPoint1;
                            pointF.x = 0.33f;
                            pointF.y = 0.0f;
                            PointF pointF2 = this.mControlPoint2;
                            pointF2.x = 0.83f;
                            pointF2.y = 1.0f;
                        }
                    });
                    objectAnimatorOfFloat.setDuration(200L);
                    objectAnimatorOfFloat.start();
                    LLLLLIL().setRepeatCount(-1);
                    LLLLLIL().playAnimation();
                    return;
                }
                return;
            }
            ALog.i(this.c, "stopGiftAnimation");
            LLLLLIL().cancelAnimation();
            UIUtils.setViewVisibility(LLLLLIL(), 8);
        }
    }

    @Override // X.AbstractC1131440fRL, X.InterfaceC1130010fP2
    public final void LJJIJL(InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        ViewGroup viewGroup = (ViewGroup) this.b.a(R.id.ocw);
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.d = viewGroup;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.b.a(R.id.p87);
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<set-?>");
        this.e = lottieAnimationView;
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) this.b.a(R.id.p88);
        Intrinsics.checkNotNullParameter(lottieAnimationView2, "<set-?>");
        this.f = lottieAnimationView2;
        LLLIIL().setVisibility(8);
        LLLIIL().addAnimatorListener(this.n);
        LLLLL().setScaleX(1.0f);
        LLLLL().setScaleY(1.0f);
        LLLLL().setVisibility(8);
        LLLLL().addAnimatorListener(this.n);
        LottieAnimationView lottieAnimationView3 = (LottieAnimationView) this.b.a(R.id.p9j);
        Intrinsics.checkNotNullParameter(lottieAnimationView3, "<set-?>");
        this.g = lottieAnimationView3;
        LLLLLIL().setImageAssetsFolder("giftshine/");
        LLLLLIL().setAnimation("gift_shine.json");
        ImageView imageView = (ImageView) this.b.a(R.id.m3w);
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.h = imageView;
        LLLFF().setVisibility(0);
        TextView textView = (TextView) this.b.a(R.id.bg6);
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.i = textView;
        C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
        if (c1131470fRO != null) {
            C1214150hak.LJIIIIZZ(LJJLJ(), (int) UIUtils.dip2Px(UGFileUtilsKt.getContext(), c1131470fRO.LJFF()));
            if (StringUtilsKt.isNonNullOrEmpty(c1131470fRO.LIZJ())) {
                LJJLJ().setTextColor(C1127030fKE.LIZ(c1131470fRO.LIZJ()));
            }
        }
        if (GoldBoosterDowngradeImpl.LIZ().isShoppingPendantPerformanceOptExp()) {
            GiftPendantStatusManager.LJIIJ = ContextCompat.getDrawable(UGFileUtilsKt.getContext(), R.drawable.__res_0x7f081709);
            GiftPendantStatusManager.LJIIJJI = ContextCompat.getDrawable(UGFileUtilsKt.getContext(), R.drawable.__res_0x7f087409);
        }
        super.LJJIJL(bContext);
    }

    @Override // X.AbstractC1131440fRL, X.InterfaceC1128660fMr
    public final void LLIFFJFJJ(C1129790fOg config, Animator.AnimatorListener animatorListener) {
        long jLJ;
        Intrinsics.checkNotNullParameter(config, "config");
        ALog.i(this.c, "playOpenRedPacketAnimation");
        LJJLJ().setText(config.LJFF);
        try {
            if (LLLLL().isAnimating()) {
                LLLLL().cancelAnimation();
                LLLLL().setProgress(0.0f);
            }
            if (LLLIIL().isAnimating()) {
                LLLIIL().cancelAnimation();
                LLLIIL().setProgress(0.0f);
            }
            AnimatorSet animatorSet = this.k;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.gi.new45", "plopani", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i(this.c, "cancel Animation failed");
        }
        this.n.a = animatorListener;
        LLLLLL(new ALambdaS909S0100000_25(this, 330));
        ViewGroup viewGroupLLLLJ = LLLLJ();
        RunnableC1134520fWJ runnableC1134520fWJ = this.l;
        C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
        if (c1131470fRO != null) {
            jLJ = c1131470fRO.LJ();
        } else {
            jLJ = 1200;
        }
        TimonTransmit.android_view_View_postDelayed(viewGroupLLLLJ, runnableC1134520fWJ, jLJ);
    }
}
