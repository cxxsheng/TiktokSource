package com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin;

import X.C0XNL;
import X.C547560LSt;
import X.C990950bmk;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.NearbyTabPinTopConfig;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.PinTopCouponUIContainer;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.TopGuideType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.AnimationListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class PinTopCouponUIContainer extends FrameLayout implements AnimationListener {
    public SmartImageView a;
    public ViewGroup b;
    public DuxTextView c;
    public DuxTextView d;
    public DuxTextView e;
    public NearbyTabPinTopConfig.PinTopCouponInfo f;
    public long g;
    public int h;

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i) {
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable2) {
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationReset(AnimatedDrawable2 animatedDrawable2) {
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
    }

    public final void LIZIZ() {
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        C990950bmk couponConfig = getCouponConfig();
        if (couponConfig != null) {
            DuxTextView duxTextView = this.c;
            if (duxTextView != null) {
                duxTextView.setText(couponConfig.LIZ);
            }
            DuxTextView duxTextView2 = this.c;
            if (duxTextView2 != null) {
                duxTextView2.setTextSize(couponConfig.LIZIZ);
            }
            DuxTextView duxTextView3 = this.d;
            if (duxTextView3 != null) {
                duxTextView3.setText(couponConfig.LIZJ);
            }
            DuxTextView duxTextView4 = this.e;
            if (duxTextView4 != null) {
                duxTextView4.setText(couponConfig.LIZLLL);
            }
        }
    }

    public final void LIZJ() {
        DraweeController controller;
        Animatable animatable;
        SmartImageView smartImageView = this.a;
        if (smartImageView != null) {
            smartImageView.setAlpha(1.0f);
        }
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        SmartImageView smartImageView2 = this.a;
        if (smartImageView2 != null && (controller = smartImageView2.getController()) != null && (animatable = controller.getAnimatable()) != null) {
            animatable.start();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.m_f);
        this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_i_res_0x7f0a2677);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ws__res_0x7f0a9525);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3f__res_0x7f0abf54);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._13__res_0x7f0ab684);
    }

    private final C990950bmk getCouponConfig() {
        Integer amount;
        int i;
        String couponDesc;
        NearbyTabPinTopConfig.PinTopCouponInfo pinTopCouponInfo = this.f;
        String tittle = null;
        if (pinTopCouponInfo == null) {
            return null;
        }
        NearbyTabPinTopConfig.CouponInfo couponInfo = pinTopCouponInfo.getCouponInfo();
        if (couponInfo != null) {
            amount = couponInfo.getAmount();
        } else {
            amount = null;
        }
        String strValueOf = String.valueOf(C547560LSt.LIZIZ(0, amount) / 100);
        int length = strValueOf.length();
        if (length != 1) {
            i = 26;
            if (length != 2) {
                if (pinTopCouponInfo.getGuideType() != TopGuideType.GuideTypeDialog) {
                    i = 20;
                }
            } else if (pinTopCouponInfo.getGuideType() == TopGuideType.GuideTypeDialog) {
                i = 36;
            }
        } else {
            i = pinTopCouponInfo.getGuideType() == TopGuideType.GuideTypeDialog ? 44 : 32;
        }
        NearbyTabPinTopConfig.CouponInfo couponInfo2 = pinTopCouponInfo.getCouponInfo();
        if (couponInfo2 != null) {
            tittle = couponInfo2.getTittle();
        }
        String str = "";
        if (tittle == null) {
            tittle = "";
        }
        NearbyTabPinTopConfig.CouponInfo couponInfo3 = pinTopCouponInfo.getCouponInfo();
        if (couponInfo3 != null && (couponDesc = couponInfo3.getCouponDesc()) != null) {
            str = couponDesc;
        }
        return new C990950bmk(strValueOf, i, tittle, str);
    }

    public final void LIZ() {
        TopGuideType guideType;
        int i;
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            PathInterpolator pathInterpolator = new PathInterpolator(0.37f, 0.0f, 0.63f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(450L);
            objectAnimatorOfFloat.setInterpolator(pathInterpolator);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) View.SCALE_X, 0.8f, 1.0f);
            objectAnimatorOfFloat2.setDuration(450L);
            objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) View.SCALE_Y, 0.8f, 1.0f);
            objectAnimatorOfFloat3.setDuration(450L);
            objectAnimatorOfFloat3.setInterpolator(pathInterpolator);
            NearbyTabPinTopConfig.PinTopCouponInfo pinTopCouponInfo = this.f;
            if (pinTopCouponInfo != null) {
                guideType = pinTopCouponInfo.getGuideType();
            } else {
                guideType = null;
            }
            if (guideType == TopGuideType.GuideTypeDialog) {
                i = 30;
            } else {
                i = 28;
            }
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) View.TRANSLATION_Y, DimensUtilKt.LIZIZ(Integer.valueOf(i)), 0.0f);
            objectAnimatorOfFloat4.setDuration(300L);
            objectAnimatorOfFloat4.setInterpolator(pathInterpolator);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0bgS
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
                    this.a.h++;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    TopGuideType guideType2;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    PinTopCouponUIContainer pinTopCouponUIContainer = this.a;
                    if (pinTopCouponUIContainer.h < 1) {
                        NearbyTabPinTopConfig.PinTopCouponInfo pinTopCouponInfo2 = pinTopCouponUIContainer.f;
                        if (pinTopCouponInfo2 != null) {
                            guideType2 = pinTopCouponInfo2.getGuideType();
                        } else {
                            guideType2 = null;
                        }
                        if (guideType2 == TopGuideType.GuideTypeDialog) {
                            this.a.LIZJ();
                        }
                    }
                }
            });
            animatorSet.start();
        }
    }

    @Override // com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
        TopGuideType guideType;
        if (this.h < 1) {
            NearbyTabPinTopConfig.PinTopCouponInfo pinTopCouponInfo = this.f;
            if (pinTopCouponInfo != null) {
                guideType = pinTopCouponInfo.getGuideType();
            } else {
                guideType = null;
            }
            if (guideType == TopGuideType.GuideTypeEnhanceSnackBar) {
                SmartImageView smartImageView = this.a;
                if (smartImageView != null) {
                    TimonTransmit.android_view_View_postDelayed(smartImageView, new Runnable() { // from class: X.0bmj
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a.a, (Property<SmartImageView, Float>) View.ALPHA, 1.0f, 0.0f);
                            objectAnimatorOfFloat.setDuration(200L);
                            final PinTopCouponUIContainer pinTopCouponUIContainer = this.a;
                            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0bgT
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
                                    PinTopCouponUIContainer pinTopCouponUIContainer2 = pinTopCouponUIContainer;
                                    if (pinTopCouponUIContainer2.h < 1) {
                                        pinTopCouponUIContainer2.LIZJ();
                                    }
                                }
                            });
                            objectAnimatorOfFloat.start();
                            this.a.LIZIZ();
                            this.a.LIZ();
                        }
                    }, 700L);
                    return;
                }
                return;
            }
            LIZIZ();
            LIZ();
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.gu.pin5.PinTopCouponUIContainer", "com_bytedance_locallife_aweme_groupon_bizmodule_guide_pin_PinTopCouponUIContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinTopCouponUIContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
