package com.ss.android.ugc.pendant_base.view;

import X.C0XNL;
import X.C1126880fJz;
import X.C1128530fMe;
import X.C1129790fOg;
import X.RunnableC1134560fWN;
import X.RunnableC1134630fWU;
import android.animation.Animator;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.gecko.loader.ResLoaderExtensionKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant_base.view.GoldCountDownPendant;
import com.ss.android.ugc.pendant_base.view.base.SimpleRoundProgress;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class GoldCountDownPendant extends C1126880fJz {
    public TextView C;
    public LottieAnimationView D;
    public TextView E;
    public SimpleRoundProgress F;
    public ViewPropertyAnimator G;
    public String H;
    public final RunnableC1134560fWN I;

    /* renamed from: J, reason: collision with root package name */
    public final RunnableC1134630fWU f14072J;

    public int getLayoutId() {
        return R.layout.__res_0x7f0d1f9c;
    }

    public final String getInitText() {
        return this.H;
    }

    public final TextView getTextView() {
        TextView textView = this.E;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("textView");
        return null;
    }

    public final void setInitText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.H = str;
    }

    public final void setTextView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.E = textView;
    }

    @Override // X.C1126880fJz, X.InterfaceC1128660fMr
    public final void updateProgress(float f) {
        SimpleRoundProgress simpleRoundProgress = this.F;
        if (simpleRoundProgress != null) {
            simpleRoundProgress.setProgress(f);
        }
    }

    @Override // X.C1126880fJz, X.InterfaceC1128660fMr
    public final void LJ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.C;
        if (textView != null) {
            textView.setText(text);
        } else {
            this.H = text;
        }
    }

    @Override // X.C1130750fQE, X.InterfaceC1130900fQT
    public void setOnContentClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, listener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0fWN] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0fWU] */
    public GoldCountDownPendant(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.H = "";
        this.I = new Runnable() { // from class: X.0fWN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final GoldCountDownPendant goldCountDownPendant = this.a;
                goldCountDownPendant.getTextView().setScaleX(0.0f);
                goldCountDownPendant.getTextView().setScaleY(0.0f);
                UIUtils.setViewVisibility(goldCountDownPendant.getTextView(), 0);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = goldCountDownPendant.getTextView().animate();
                goldCountDownPendant.G = viewPropertyAnimatorAnimate;
                Intrinsics.checkNotNull(viewPropertyAnimatorAnimate);
                viewPropertyAnimatorAnimate.scaleX(1.3f).scaleY(1.3f).setDuration(200L).setInterpolator(new C1138540fcn()).setListener(new Animator.AnimatorListener() { // from class: X.0fWR
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        GoldCountDownPendant goldCountDownPendant2 = goldCountDownPendant;
                        goldCountDownPendant2.G = goldCountDownPendant2.getTextView().animate();
                        ViewPropertyAnimator viewPropertyAnimator = goldCountDownPendant.G;
                        Intrinsics.checkNotNull(viewPropertyAnimator);
                        ViewPropertyAnimator interpolator = viewPropertyAnimator.scaleX(1.0f).scaleY(1.0f).setDuration(100L).setInterpolator(new C1138540fcn());
                        final GoldCountDownPendant goldCountDownPendant3 = goldCountDownPendant;
                        interpolator.setListener(new Animator.AnimatorListener() { // from class: X.0fWf
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation2) {
                                Intrinsics.checkNotNullParameter(animation2, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation2) {
                                Intrinsics.checkNotNullParameter(animation2, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation2) {
                                Intrinsics.checkNotNullParameter(animation2, "animation");
                                goldCountDownPendant3.getTextView().setScaleX(1.0f);
                                goldCountDownPendant3.getTextView().setScaleY(1.0f);
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation2) {
                                Intrinsics.checkNotNullParameter(animation2, "animation");
                                goldCountDownPendant3.getTextView().setScaleX(1.0f);
                                goldCountDownPendant3.getTextView().setScaleY(1.0f);
                                GoldCountDownPendant goldCountDownPendant4 = goldCountDownPendant3;
                                TimonTransmit.android_view_View_postDelayed(goldCountDownPendant4, goldCountDownPendant4.f14072J, 1300L);
                            }
                        }).start();
                    }
                });
                ViewPropertyAnimator viewPropertyAnimator = goldCountDownPendant.G;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.start();
                }
            }
        };
        this.f14072J = new Runnable() { // from class: X.0fWU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final GoldCountDownPendant goldCountDownPendant = this.a;
                ViewPropertyAnimator viewPropertyAnimatorAnimate = goldCountDownPendant.getTextView().animate();
                goldCountDownPendant.G = viewPropertyAnimatorAnimate;
                Intrinsics.checkNotNull(viewPropertyAnimatorAnimate);
                viewPropertyAnimatorAnimate.scaleX(0.0f).scaleY(0.0f).setDuration(200L).setInterpolator(new C1138530fcm()).setListener(new Animator.AnimatorListener() { // from class: X.0fWk
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        goldCountDownPendant.getTextView().setScaleX(1.0f);
                        goldCountDownPendant.getTextView().setScaleY(1.0f);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        goldCountDownPendant.getTextView().setScaleX(1.0f);
                        goldCountDownPendant.getTextView().setScaleY(1.0f);
                        UIUtils.setViewVisibility(goldCountDownPendant.getTextView(), 8);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        goldCountDownPendant.getTextView().setScaleX(1.0f);
                        goldCountDownPendant.getTextView().setScaleY(1.0f);
                        UIUtils.setViewVisibility(goldCountDownPendant.getTextView(), 8);
                    }
                }).start();
            }
        };
    }

    @Override // X.C1126880fJz, X.C1130750fQE, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.GoldCountDownPendant", "com_ss_android_ugc_pendant_base_view_GoldCountDownPendant_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C1126880fJz, X.C1130750fQE
    public final void LLZLLLL(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getLayoutId(), this, true);
        this.D = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.skw);
        this.C = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w5s);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setTextView((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.F = (SimpleRoundProgress) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.progress);
        C1128530fMe.LIZ("GoldCountDownPendant:initView");
        if (!TextUtils.isEmpty(this.H)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GoldCountDownPendant:setText:");
            sb.append(this.H);
            C1128530fMe.LIZ(StringBuilderCache.release(sb));
            getTextView().setText(this.H);
        }
        AFLambdaS383S0000000_25 aFLambdaS383S0000000_25 = AFLambdaS383S0000000_25.get$arr$(649);
        LottieAnimationView lottieAnimationView = this.D;
        if (lottieAnimationView != null) {
            ResLoaderExtensionKt.LIZ(lottieAnimationView, "aweme_ug_localres_upload", "home_feed_packet_open_lottie.zip", new GoldCountDownPendant$loadLottieRes$1(aFLambdaS383S0000000_25));
        }
    }

    @Override // X.C1126880fJz, X.InterfaceC1128660fMr
    public final void LLIFFJFJJ(C1129790fOg config, Animator.AnimatorListener animatorListener) {
        LottieAnimationView lottieAnimationView;
        Intrinsics.checkNotNullParameter(config, "config");
        if (animatorListener != null && (lottieAnimationView = this.D) != null) {
            lottieAnimationView.addAnimatorListener(animatorListener);
        }
        ALambdaS498S0200000_25 aLambdaS498S0200000_25 = new ALambdaS498S0200000_25(this, animatorListener, 85);
        LottieAnimationView lottieAnimationView2 = this.D;
        if (lottieAnimationView2 != null) {
            ResLoaderExtensionKt.LIZ(lottieAnimationView2, "aweme_ug_localres_upload", "home_feed_packet_open_lottie.zip", new GoldCountDownPendant$loadLottieRes$1(aLambdaS498S0200000_25));
        }
        if (!TextUtils.isEmpty(config.LJFF)) {
            getTextView().setText(config.LJFF);
            TimonTransmit.android_view_View_postDelayed(this, this.I, 1000L);
        }
    }
}
