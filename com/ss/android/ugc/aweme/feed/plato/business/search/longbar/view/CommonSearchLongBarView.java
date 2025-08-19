package com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view;

import X.C0XNL;
import X.C2139408Jp;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.AttributeSet;
import android.util.Property;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public abstract class CommonSearchLongBarView extends SearchLongBarBaseView {
    @Override // com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView
    public void LJIILIIL(C2139408Jp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.LJIILIIL(event);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.sea.lon9.v.CommonSearchLongBarView", "com_ss_android_ugc_aweme_feed_plato_business_search_longbar_view_CommonSearchLongBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SearchLongBarBaseView
    public final void LJIIIZ(C2139408Jp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        switch (event.LIZ) {
            case 8:
                if (event.LIZIZ) {
                    final ALambdaS529S0200000_4 aLambdaS529S0200000_4 = new ALambdaS529S0200000_4(this, event, 49);
                    Intrinsics.checkNotNullParameter(this, "view");
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<CommonSearchLongBarView, Float>) View.ALPHA, 1.0f, 0.0f);
                    objectAnimatorOfFloat.setDuration(150L);
                    Intrinsics.checkNotNull(objectAnimatorOfFloat);
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.07v7
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            aLambdaS529S0200000_4.invoke();
                        }
                    });
                    Intrinsics.checkNotNull(objectAnimatorOfFloat);
                    LJIIJ(objectAnimatorOfFloat, 3, event.LJ);
                    break;
                } else {
                    final ALambdaS529S0200000_4 aLambdaS529S0200000_42 = new ALambdaS529S0200000_4(this, event, 50);
                    Intrinsics.checkNotNullParameter(this, "view");
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<CommonSearchLongBarView, Float>) View.ALPHA, 0.0f, 1.0f);
                    objectAnimatorOfFloat2.setDuration(150L);
                    Intrinsics.checkNotNull(objectAnimatorOfFloat2);
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.07v6
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            aLambdaS529S0200000_42.invoke();
                        }
                    });
                    Intrinsics.checkNotNull(objectAnimatorOfFloat2);
                    LJIIJ(objectAnimatorOfFloat2, 4, event.LJ);
                    break;
                }
            case 9:
                if (event.LIZIZ) {
                    final ALambdaS529S0200000_4 aLambdaS529S0200000_43 = new ALambdaS529S0200000_4(this, event, 51);
                    Intrinsics.checkNotNullParameter(this, "view");
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, (Property<CommonSearchLongBarView, Float>) View.TRANSLATION_Y, getTranslationY(), -(getHeight() + ScreenUtils.getStatusBarHeight()));
                    objectAnimatorOfFloat3.setDuration(300L);
                    Intrinsics.checkNotNull(objectAnimatorOfFloat3);
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat3, new Animator.AnimatorListener() { // from class: X.07v9
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            aLambdaS529S0200000_43.invoke();
                        }
                    });
                    Intrinsics.checkNotNull(objectAnimatorOfFloat3);
                    LJIIJ(objectAnimatorOfFloat3, 1, event.LJ);
                    break;
                } else {
                    final ALambdaS529S0200000_4 aLambdaS529S0200000_44 = new ALambdaS529S0200000_4(this, event, 52);
                    Intrinsics.checkNotNullParameter(this, "view");
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this, (Property<CommonSearchLongBarView, Float>) View.TRANSLATION_Y, getTranslationY(), 0.0f);
                    objectAnimatorOfFloat4.setDuration(300L);
                    Intrinsics.checkNotNull(objectAnimatorOfFloat4);
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat4, new Animator.AnimatorListener() { // from class: X.07v8
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            aLambdaS529S0200000_44.invoke();
                        }
                    });
                    Intrinsics.checkNotNull(objectAnimatorOfFloat4);
                    LJIIJ(objectAnimatorOfFloat4, 2, event.LJ);
                    break;
                }
            case 10:
                if (event.LIZIZ) {
                    final ALambdaS529S0200000_4 aLambdaS529S0200000_45 = new ALambdaS529S0200000_4(this, event, 48);
                    Intrinsics.checkNotNullParameter(this, "view");
                    AnimatorSet animatorSet = new AnimatorSet();
                    Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.4f, 0.0f, 0.2f, 1.0f);
                    Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this, (Property<CommonSearchLongBarView, Float>) View.ALPHA, 1.0f, 0.0f);
                    ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this, (Property<CommonSearchLongBarView, Float>) View.TRANSLATION_Y, 0.0f, -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    animatorSet.setDuration(200L);
                    animatorSet.setInterpolator(interpolatorCreate);
                    animatorSet.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat6);
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.07v5
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            aLambdaS529S0200000_45.invoke();
                        }
                    });
                    LJIIJ(animatorSet, 5, event.LJ);
                    break;
                }
                break;
            case 13:
                final ALambdaS529S0200000_4 aLambdaS529S0200000_46 = new ALambdaS529S0200000_4(this, event, 53);
                Intrinsics.checkNotNullParameter(this, "view");
                ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this, (Property<CommonSearchLongBarView, Float>) View.ALPHA, 0.0f, 1.0f);
                objectAnimatorOfFloat7.setDuration(430L);
                objectAnimatorOfFloat7.setStartDelay(260L);
                Intrinsics.checkNotNull(objectAnimatorOfFloat7);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat7, new Animator.AnimatorListener() { // from class: X.07vA
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        aLambdaS529S0200000_46.invoke();
                    }
                });
                Intrinsics.checkNotNull(objectAnimatorOfFloat7);
                LJIIJ(objectAnimatorOfFloat7, 6, event.LJ);
                break;
            case 14:
                final ALambdaS529S0200000_4 aLambdaS529S0200000_47 = new ALambdaS529S0200000_4(this, event, 54);
                Intrinsics.checkNotNullParameter(this, "view");
                ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this, (Property<CommonSearchLongBarView, Float>) View.ALPHA, 0.0f, 1.0f);
                objectAnimatorOfFloat8.setDuration(100L);
                Intrinsics.checkNotNull(objectAnimatorOfFloat8);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat8, new Animator.AnimatorListener() { // from class: X.07vB
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        aLambdaS529S0200000_47.invoke();
                    }
                });
                Intrinsics.checkNotNull(objectAnimatorOfFloat8);
                LJIIJ(objectAnimatorOfFloat8, 7, event.LJ);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSearchLongBarView(FragmentActivity context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
