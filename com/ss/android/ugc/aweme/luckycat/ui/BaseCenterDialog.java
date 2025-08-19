package com.ss.android.ugc.aweme.luckycat.ui;

import X.C2252671CzW;
import Y.AUListenerS230S0100000_48;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.luckycat.ui.BaseCenterDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public abstract class BaseCenterDialog extends BaseAnimDialog {
    public static final C2252671CzW Companion = new Object() { // from class: X.1CzW
    };
    public static final Interpolator enterInterpolator;
    public static final Interpolator exitInterpolator;
    public float bgAlpha;
    public int bgBlue;
    public int bgGreen;
    public int bgRed;
    public float currentAlpha;

    @Override // com.ss.android.ugc.aweme.luckycat.ui.BaseAnimDialog
    public float getBgAlpha() {
        return this.bgAlpha;
    }

    public final int getBgBlue() {
        return this.bgBlue;
    }

    public final int getBgGreen() {
        return this.bgGreen;
    }

    public final int getBgRed() {
        return this.bgRed;
    }

    public final float getCurrentAlpha() {
        return this.currentAlpha;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1CzW] */
    static {
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        exitInterpolator = interpolatorCreate;
        enterInterpolator = interpolatorCreate;
    }

    public View getBgView() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
    }

    @Override // com.ss.android.ugc.aweme.luckycat.ui.BaseAnimDialog
    public void setBgAlpha(float f) {
        this.bgAlpha = f;
    }

    public final void setBgBlue(int i) {
        this.bgBlue = i;
    }

    public final void setBgGreen(int i) {
        this.bgGreen = i;
    }

    public final void setBgRed(int i) {
        this.bgRed = i;
    }

    public final void setCurrentAlpha(float f) {
        this.currentAlpha = f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseCenterDialog(Context context) {
        this(context, R.style.Theme.Translucent.NoTitleBar);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.luckycat.ui.BaseAnimDialog
    public void playEnterAnim(final Function0<Unit> function0) {
        View rootView = getRootView();
        if (rootView != null) {
            TimonTransmit.android_view_View_post(rootView, new Runnable() { // from class: X.1CzS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getBgView().setBackgroundColor(Color.argb(0, 0, 0, 0));
                    View rootView2 = this.a.getRootView();
                    if (rootView2 != null) {
                        rootView2.setVisibility(0);
                    }
                    Animator scaleAnim = this.a.getScaleAnim(0.0f, 1.0f, 300L, true);
                    Animator alphaAnim = this.a.getAlphaAnim(0.0f, 1.0f, 300L);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(scaleAnim, alphaAnim);
                    final BaseCenterDialog baseCenterDialog = this.a;
                    final Function0<Unit> function02 = function0;
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1CzU
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            if (baseCenterDialog.isAttached()) {
                                baseCenterDialog.getBgView().setBackgroundColor(Color.argb((int) (255 * baseCenterDialog.getBgAlpha()), 0, 0, 0));
                                Function0<Unit> function03 = function02;
                                if (function03 != null) {
                                    function03.invoke();
                                }
                            }
                        }
                    });
                    Animator currentAnim = this.a.getCurrentAnim();
                    if (currentAnim != null) {
                        currentAnim.cancel();
                    }
                    this.a.setCurrentAnim(animatorSet);
                    animatorSet.start();
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.luckycat.ui.BaseAnimDialog
    public void playExitAnim(final Function0<Unit> function0) {
        View rootView = getRootView();
        if (rootView != null) {
            TimonTransmit.android_view_View_post(rootView, new Runnable() { // from class: X.1CzT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getBgView().setBackgroundColor(Color.argb(0, 0, 0, 0));
                    Animator scaleAnim = this.a.getScaleAnim(1.0f, 0.0f, 300L, false);
                    Animator alphaAnim = this.a.getAlphaAnim(1.0f, 0.0f, 300L);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(scaleAnim, alphaAnim);
                    final BaseCenterDialog baseCenterDialog = this.a;
                    final Function0<Unit> function02 = function0;
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1CzV
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Function0<Unit> function03;
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            if (baseCenterDialog.isAttached() && (function03 = function02) != null) {
                                function03.invoke();
                            }
                        }
                    });
                    Animator currentAnim = this.a.getCurrentAnim();
                    if (currentAnim != null) {
                        currentAnim.cancel();
                    }
                    this.a.setCurrentAnim(animatorSet);
                    animatorSet.start();
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.luckycat.ui.BaseAnimDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View rootView = getRootView();
        if (rootView != null) {
            ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rootView, layoutParams2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCenterDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.bgAlpha = 0.5f;
    }

    public final Animator getAlphaAnim(float f, float f2, long j) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getRootView(), "alpha", f, f2);
        objectAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    public Animator getBgAlphaAnim(float f, float f2, long j) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS230S0100000_48(this, 3));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public final Animator getScaleAnim(float f, float f2, long j, boolean z) {
        Interpolator interpolator;
        Interpolator interpolator2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getRootView(), "scaleX", f, f2);
        objectAnimatorOfFloat.setDuration(j);
        if (z) {
            interpolator = enterInterpolator;
        } else {
            interpolator = exitInterpolator;
        }
        objectAnimatorOfFloat.setInterpolator(interpolator);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getRootView(), "scaleY", f, f2);
        objectAnimatorOfFloat2.setDuration(j);
        if (z) {
            interpolator2 = enterInterpolator;
        } else {
            interpolator2 = exitInterpolator;
        }
        objectAnimatorOfFloat2.setInterpolator(interpolator2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }
}
