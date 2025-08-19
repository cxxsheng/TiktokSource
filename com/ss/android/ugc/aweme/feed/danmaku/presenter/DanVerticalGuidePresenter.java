package com.ss.android.ugc.aweme.feed.danmaku.presenter;

import X.AbstractC2339708zQ;
import X.C0XAI;
import Y.AObjectS144S0100000_4;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuInputGuideShowTimesAb;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuInputGuideStayTimeAb;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuInputGuideStyleAb;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanVerticalGuidePresenter;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuPostGuideHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.DanmakuControlStruct;
import com.ss.ugc.aweme.DanmakuPostGuideStruct;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class DanVerticalGuidePresenter extends AbstractC2339708zQ {
    public Animator b;
    public Animator c;
    public float e;
    public C0XAI i;
    public boolean j;
    public boolean k;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(296));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 207));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 195));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 208));

    public final LottieAnimationView V() {
        return (LottieAnimationView) this.h.getValue();
    }

    public final TextView W() {
        return (TextView) this.g.getValue();
    }

    public final boolean X() {
        C0XAI c0xai = this.i;
        if (c0xai != null && c0xai.rK() && getView().getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void Z() {
        if (!this.k) {
            return;
        }
        this.k = false;
        TextView textViewW = W();
        if (textViewW != null) {
            textViewW.setVisibility(8);
        }
        DanmakuPostGuideHelper.LJFF = false;
    }

    public final void Y() {
        if (!this.j) {
            return;
        }
        ((View) this.f.getValue()).setAlpha(1.0f);
        LottieAnimationView lottieAnimationViewV = V();
        if (lottieAnimationViewV != null) {
            lottieAnimationViewV.setVisibility(8);
        }
        LottieAnimationView lottieAnimationViewV2 = V();
        if (lottieAnimationViewV2 != null) {
            lottieAnimationViewV2.c.c.removeAllListeners();
        }
        LottieAnimationView lottieAnimationViewV3 = V();
        if (lottieAnimationViewV3 != null) {
            lottieAnimationViewV3.cancelAnimation();
        }
        this.j = false;
        DanmakuPostGuideHelper.LJFF = false;
    }

    public final boolean U() {
        Aweme aweme;
        DanmakuControlStruct danmakuControlStruct;
        if (!X()) {
            return false;
        }
        Lazy lazy = DanmakuPostGuideHelper.LIZ;
        C0XAI c0xai = this.i;
        int i = DanmakuPostGuideHelper.LJ;
        if (i <= 0) {
            if (!DanmakuPostGuideHelper.LIZ().getBoolean("need_guide", true)) {
                return false;
            }
        } else if (c0xai == null || (aweme = c0xai.getAweme()) == null || (danmakuControlStruct = aweme.danmakuControl) == null || danmakuControlStruct.postGuide == null || !AccountProxyService.userService().isLogin() || DanmakuPostGuideHelper.LIZIZ || DanmakuPostGuideHelper.LIZLLL >= i || System.currentTimeMillis() - DanmakuPostGuideHelper.LIZJ < TimeUnit.DAYS.toMillis(3L)) {
            return false;
        }
        return true;
    }

    public final void a0() {
        long j;
        Aweme aweme;
        DanmakuControlStruct danmakuControlStruct;
        DanmakuPostGuideStruct danmakuPostGuideStruct;
        if (!U() || LargeFontModeService.LIZ().isElderModeEnable()) {
            return;
        }
        View view = getView();
        Runnable runnable = new Runnable() { // from class: X.095S
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String string;
                Aweme aweme2;
                DanmakuControlStruct danmakuControlStruct2;
                DanmakuPostGuideStruct danmakuPostGuideStruct2;
                LottieAnimationView lottieAnimationViewV;
                LottieAnimationView lottieAnimationViewV2;
                final DanVerticalGuidePresenter danVerticalGuidePresenter = this.a;
                if (danVerticalGuidePresenter.U()) {
                    if (((Number) DanmakuInputGuideShowTimesAb.LIZ.getValue()).intValue() > 0 && ((Boolean) DanmakuInputGuideStyleAb.LIZ.getValue()).booleanValue()) {
                        if (!danVerticalGuidePresenter.j && (lottieAnimationViewV = danVerticalGuidePresenter.V()) != null && !lottieAnimationViewV.isAnimating() && (lottieAnimationViewV2 = danVerticalGuidePresenter.V()) != null && !lottieAnimationViewV2.q) {
                            danVerticalGuidePresenter.j = true;
                            LottieAnimationView lottieAnimationViewV3 = danVerticalGuidePresenter.V();
                            if (lottieAnimationViewV3 != null) {
                                lottieAnimationViewV3.cancelAnimation();
                            }
                            LottieAnimationView lottieAnimationViewV4 = danVerticalGuidePresenter.V();
                            if (lottieAnimationViewV4 != null) {
                                lottieAnimationViewV4.c.c.removeAllListeners();
                            }
                            LottieAnimationView lottieAnimationViewV5 = danVerticalGuidePresenter.V();
                            if (lottieAnimationViewV5 != null) {
                                lottieAnimationViewV5.setVisibility(0);
                            }
                            LottieAnimationView lottieAnimationViewV6 = danVerticalGuidePresenter.V();
                            if (lottieAnimationViewV6 != null) {
                                lottieAnimationViewV6.setAnimation("danmaku_post_guide.json");
                            }
                            LottieAnimationView lottieAnimationViewV7 = danVerticalGuidePresenter.V();
                            if (lottieAnimationViewV7 != null) {
                                lottieAnimationViewV7.setSpeed(1.0f);
                            }
                            LottieAnimationView lottieAnimationViewV8 = danVerticalGuidePresenter.V();
                            if (lottieAnimationViewV8 != null) {
                                lottieAnimationViewV8.setProgress(0.0f);
                            }
                            LottieAnimationView lottieAnimationViewV9 = danVerticalGuidePresenter.V();
                            if (lottieAnimationViewV9 != null) {
                                lottieAnimationViewV9.setRepeatCount(0);
                            }
                            LottieAnimationView lottieAnimationViewV10 = danVerticalGuidePresenter.V();
                            if (lottieAnimationViewV10 != null) {
                                lottieAnimationViewV10.playAnimation();
                            }
                            LottieAnimationView lottieAnimationViewV11 = danVerticalGuidePresenter.V();
                            if (lottieAnimationViewV11 != null) {
                                lottieAnimationViewV11.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.095T
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        danVerticalGuidePresenter.Y();
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        ((View) danVerticalGuidePresenter.f.getValue()).setAlpha(0.0f);
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        LottieAnimationView lottieAnimationViewV12 = danVerticalGuidePresenter.V();
                                        if (lottieAnimationViewV12 != null) {
                                            lottieAnimationViewV12.c.c.removeAllListeners();
                                        }
                                        C0XAI c0xai = danVerticalGuidePresenter.i;
                                        if (c0xai != null && c0xai.rK()) {
                                            View view2 = danVerticalGuidePresenter.getView();
                                            final DanVerticalGuidePresenter danVerticalGuidePresenter2 = danVerticalGuidePresenter;
                                            TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.095U
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    final DanVerticalGuidePresenter danVerticalGuidePresenter3 = danVerticalGuidePresenter2;
                                                    if (danVerticalGuidePresenter3.X()) {
                                                        LottieAnimationView lottieAnimationViewV13 = danVerticalGuidePresenter3.V();
                                                        if (lottieAnimationViewV13 != null) {
                                                            lottieAnimationViewV13.setSpeed(-1.0f);
                                                        }
                                                        LottieAnimationView lottieAnimationViewV14 = danVerticalGuidePresenter3.V();
                                                        if (lottieAnimationViewV14 != null) {
                                                            lottieAnimationViewV14.setRepeatCount(0);
                                                        }
                                                        LottieAnimationView lottieAnimationViewV15 = danVerticalGuidePresenter3.V();
                                                        if (lottieAnimationViewV15 != null) {
                                                            lottieAnimationViewV15.playAnimation();
                                                        }
                                                        LottieAnimationView lottieAnimationViewV16 = danVerticalGuidePresenter3.V();
                                                        if (lottieAnimationViewV16 != null) {
                                                            lottieAnimationViewV16.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.08Il
                                                                public DelegateAnimatorListener _d_p;

                                                                @Override // android.animation.Animator.AnimatorListener
                                                                public final void onAnimationRepeat(Animator animation2) {
                                                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                                                }

                                                                @Override // android.animation.Animator.AnimatorListener
                                                                public final void onAnimationCancel(Animator animation2) {
                                                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                                                    danVerticalGuidePresenter3.Y();
                                                                }

                                                                @Override // android.animation.Animator.AnimatorListener
                                                                public final void onAnimationEnd(Animator animation2) {
                                                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                                                    danVerticalGuidePresenter3.Y();
                                                                }

                                                                @Override // android.animation.Animator.AnimatorListener
                                                                public final void onAnimationStart(Animator animation2) {
                                                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                                                    ((View) danVerticalGuidePresenter3.f.getValue()).setAlpha(0.0f);
                                                                }
                                                            });
                                                        }
                                                    }
                                                }
                                            }, ((Number) DanmakuInputGuideStayTimeAb.LIZ.getValue()).longValue());
                                        }
                                    }
                                });
                            }
                            Lazy lazy = DanmakuPostGuideHelper.LIZ;
                            DanmakuPostGuideHelper.LIZIZ(1, danVerticalGuidePresenter.i);
                            return;
                        }
                        return;
                    }
                    Animator animator = danVerticalGuidePresenter.b;
                    if (animator != null && animator.isRunning()) {
                        return;
                    }
                    danVerticalGuidePresenter.k = true;
                    C0XAI c0xai = danVerticalGuidePresenter.i;
                    if (c0xai == null || (aweme2 = c0xai.getAweme()) == null || (danmakuControlStruct2 = aweme2.danmakuControl) == null || (danmakuPostGuideStruct2 = danmakuControlStruct2.postGuide) == null || (string = danmakuPostGuideStruct2.text) == null || string.length() <= 0) {
                        string = danVerticalGuidePresenter.getView().getContext().getString(R.string.__res_0x7f112fb0);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                    TextView textViewW = danVerticalGuidePresenter.W();
                    if (textViewW != null) {
                        textViewW.setText(string);
                    }
                    danVerticalGuidePresenter.e = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, (string.length() * 13) + 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
                    Intrinsics.checkNotNull(valueAnimatorOfFloat);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.08Ik
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator2) {
                            Intrinsics.checkNotNullParameter(animator2, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator2) {
                            Intrinsics.checkNotNullParameter(animator2, "animator");
                            danVerticalGuidePresenter.Z();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator2) {
                            Intrinsics.checkNotNullParameter(animator2, "animator");
                            View view2 = danVerticalGuidePresenter.getView();
                            final DanVerticalGuidePresenter danVerticalGuidePresenter2 = danVerticalGuidePresenter;
                            TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.08Ii
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    final DanVerticalGuidePresenter danVerticalGuidePresenter3 = danVerticalGuidePresenter2;
                                    if (danVerticalGuidePresenter3.X()) {
                                        Animator animator3 = danVerticalGuidePresenter3.b;
                                        if (animator3 != null && animator3.isRunning()) {
                                            return;
                                        }
                                        ValueAnimator valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(1.0f, 0.0f);
                                        Intrinsics.checkNotNull(valueAnimatorOfFloat2);
                                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.08Ij
                                            public DelegateAnimatorListener _d_p;

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationRepeat(Animator animator4) {
                                                Intrinsics.checkNotNullParameter(animator4, "animator");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationStart(Animator animator4) {
                                                Intrinsics.checkNotNullParameter(animator4, "animator");
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationCancel(Animator animator4) {
                                                Intrinsics.checkNotNullParameter(animator4, "animator");
                                                danVerticalGuidePresenter3.Z();
                                            }

                                            @Override // android.animation.Animator.AnimatorListener
                                            public final void onAnimationEnd(Animator animator4) {
                                                Intrinsics.checkNotNullParameter(animator4, "animator");
                                                danVerticalGuidePresenter3.Z();
                                            }
                                        });
                                        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS192S0100000_4(danVerticalGuidePresenter3, 80));
                                        valueAnimatorOfFloat2.setDuration(300L);
                                        valueAnimatorOfFloat2.setInterpolator(new C1383460lzp());
                                        danVerticalGuidePresenter3.c = valueAnimatorOfFloat2;
                                        valueAnimatorOfFloat2.start();
                                    }
                                }
                            }, ((Number) DanmakuInputGuideStayTimeAb.LIZ.getValue()).longValue());
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator2) {
                            ViewGroup.LayoutParams layoutParams;
                            Intrinsics.checkNotNullParameter(animator2, "animator");
                            Lazy lazy2 = DanmakuPostGuideHelper.LIZ;
                            DanmakuPostGuideHelper.LIZIZ(0, danVerticalGuidePresenter.i);
                            TextView textViewW2 = danVerticalGuidePresenter.W();
                            if (textViewW2 != null) {
                                textViewW2.setVisibility(0);
                            }
                            TextView textViewW3 = danVerticalGuidePresenter.W();
                            if (textViewW3 != null) {
                                textViewW3.setAlpha(0.0f);
                            }
                            TextView textViewW4 = danVerticalGuidePresenter.W();
                            if (textViewW4 != null && (layoutParams = textViewW4.getLayoutParams()) != null) {
                                layoutParams.width = ((Number) danVerticalGuidePresenter.d.getValue()).intValue();
                            }
                            TextView textViewW5 = danVerticalGuidePresenter.W();
                            if (textViewW5 != null) {
                                textViewW5.requestLayout();
                            }
                        }
                    });
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(danVerticalGuidePresenter, 81));
                    valueAnimatorOfFloat.setDuration(300L);
                    valueAnimatorOfFloat.setInterpolator(new C1383460lzp());
                    danVerticalGuidePresenter.b = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.start();
                }
            }
        };
        if (((Number) DanmakuInputGuideShowTimesAb.LIZ.getValue()).intValue() > 0) {
            C0XAI c0xai = this.i;
            if (c0xai != null && (aweme = c0xai.getAweme()) != null && (danmakuControlStruct = aweme.danmakuControl) != null && (danmakuPostGuideStruct = danmakuControlStruct.postGuide) != null) {
                j = danmakuPostGuideStruct.offset;
            } else {
                j = 5000;
            }
        } else {
            j = 6000;
        }
        TimonTransmit.android_view_View_postDelayed(view, runnable, j);
    }

    @Override // X.AbstractC2339708zQ
    public final void T(C0XAI model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.i = model;
        a0();
    }

    @Override // X.AbstractC2339708zQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C0XAI c0xai = this.i;
        if (c0xai != null) {
            c0xai.wA0(fragment, new AObjectS144S0100000_4(this, 35));
        }
    }
}
