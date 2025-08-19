package com.ss.android.ad.splash.core.ui.compliance.button.normal;

import X.C0X77;
import X.C0X7D;
import X.C0XNL;
import X.C18ZB;
import X.C21342318Xi;
import X.C21351818aP;
import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.anim.WaveDrawable;
import com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class SplashAdWaveButton extends FrameLayout implements C18ZB {
    public boolean a;
    public int b;
    public NormalAdButton c;
    public final Lazy d;
    public final Lazy e;
    public boolean f;
    public boolean g;
    public Rect h;
    public boolean i;
    public boolean j;

    @Override // X.C18ZB
    public View getAnchorView() {
        return getMAdButton$SplashAd_release();
    }

    private final WaveDrawable getFirstWaveDrawable() {
        return (WaveDrawable) this.d.getValue();
    }

    private final WaveDrawable getSecondWaveDrawable() {
        return (WaveDrawable) this.e.getValue();
    }

    public final NormalAdButton getMAdButton$SplashAd_release() {
        NormalAdButton normalAdButton = this.c;
        if (normalAdButton != null) {
            return normalAdButton;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAdButton");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j = true;
        if (this.a) {
            LIZIZ();
        }
    }

    public final void LIZIZ() {
        C0X77 c0x77;
        if (this.a && this.i) {
            ViewParent mAdButton$SplashAd_release = getMAdButton$SplashAd_release();
            if ((mAdButton$SplashAd_release instanceof C0X77) && (c0x77 = (C0X77) mAdButton$SplashAd_release) != null) {
                c0x77.LJLJJI();
            }
            if (this.f) {
                getFirstWaveDrawable().stop();
                getSecondWaveDrawable().stop();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        this.j = false;
        if (this.a && this.f && !this.i) {
            this.i = true;
            if (this.b == 2) {
                j = 200;
            } else {
                j = 0;
            }
            getFirstWaveDrawable().i = j;
            getSecondWaveDrawable().i = 1000 + j;
            getFirstWaveDrawable().start();
            getSecondWaveDrawable().start();
        }
    }

    public final void setMAdButton$SplashAd_release(NormalAdButton normalAdButton) {
        Intrinsics.checkNotNullParameter(normalAdButton, "<set-?>");
        this.c = normalAdButton;
    }

    public SplashAdWaveButton(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 241));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 242));
        this.g = true;
        this.h = new Rect();
        this.j = true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.a) {
            return;
        }
        if (this.g && this.f) {
            this.g = false;
            setWaveRange(getFirstWaveDrawable());
            setWaveRange(getSecondWaveDrawable());
        }
        if (this.f) {
            getFirstWaveDrawable().draw(canvas);
            getSecondWaveDrawable().draw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.com6.but.nor.SplashAdWaveButton", "com_ss_android_ad_splash_core_ui_compliance_button_normal_SplashAdWaveButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable who) {
        Intrinsics.checkNotNullParameter(who, "who");
        if (!super.verifyDrawable(who) && !Intrinsics.areEqual(who, getFirstWaveDrawable()) && !Intrinsics.areEqual(who, getSecondWaveDrawable())) {
            return false;
        }
        return true;
    }

    private final void setWaveRange(WaveDrawable waveDrawable) {
        NormalAdButton mAdButton$SplashAd_release = getMAdButton$SplashAd_release();
        Rect rect = new Rect(mAdButton$SplashAd_release.getLeft(), mAdButton$SplashAd_release.getTop(), mAdButton$SplashAd_release.getRight(), mAdButton$SplashAd_release.getBottom());
        Rect rect2 = new Rect(rect);
        rect2.left -= C0X7D.LIZLLL(this.h.left, this);
        rect2.top -= C0X7D.LIZLLL(this.h.top, this);
        rect2.right += C0X7D.LIZLLL(this.h.right, this);
        rect2.bottom += C0X7D.LIZLLL(this.h.bottom, this);
        waveDrawable.LIZIZ(new RectF(rect), new RectF(rect2));
    }

    public final void LIZ(C21351818aP clickArea) {
        NormalAdButton bounceAdButton;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        int i = clickArea.LJIIIZ;
        this.b = i;
        if (i != 1) {
            if (i != 2) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                bounceAdButton = new NormalAdButton(context);
            } else {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                bounceAdButton = new BounceAdButton(context2);
            }
        } else {
            final Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "context");
            bounceAdButton = new AbsBlingAdButton(context3) { // from class: X.0X6h
                public int n;
                public int o;

                @Override // android.view.ViewGroup, android.view.View
                public final void onDetachedFromWindow() {
                    super.onDetachedFromWindow();
                    LJLJJI();
                }

                @Override // android.view.ViewGroup, android.view.View
                public final void onAttachedToWindow() {
                    super.onAttachedToWindow();
                    LIZ(800L);
                }

                @Override // com.ss.android.ad.splash.core.ui.compliance.button.normal.AbsBlingAdButton
                public final Animator LJII() {
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.n, this.o);
                    valueAnimatorOfInt.setDuration(300L);
                    valueAnimatorOfInt.setInterpolator(PathInterpolatorCompat.create(0.32f, 0.94f, 0.6f, 1.0f));
                    valueAnimatorOfInt.setEvaluator(new ArgbEvaluator());
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS205S0100000_20(this, 33));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0X6Z
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            super.onAnimationEnd(animator);
                            getBlingDrawable().start();
                        }
                    });
                    return valueAnimatorOfInt;
                }

                {
                    Intrinsics.checkNotNullParameter(context3, "context");
                    new LinkedHashMap();
                    super(context3);
                    this.n = -1728053248;
                    this.o = -1728053248;
                }

                @Override // com.ss.android.ad.splash.core.ui.compliance.button.normal.AbsBlingAdButton, com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton
                public final void LIZIZ(C21351818aP clickArea2) {
                    Intrinsics.checkNotNullParameter(clickArea2, "clickArea");
                    super.LIZIZ(clickArea2);
                    this.n = C21342318Xi.LJIIL(-1728053248, clickArea2.LJFF);
                    this.o = C21342318Xi.LJIIL(-1728053248, clickArea2.LJI);
                    setBgColor(this.n);
                }

                @Override // com.ss.android.ad.splash.core.ui.compliance.button.normal.AbsBlingAdButton, com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton, android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.com6.but.nor.GradientAdButton", "com_ss_android_ad_splash_core_ui_compliance_button_normal_GradientAdButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            };
        }
        C0X7D.LIZ(bounceAdButton, clickArea.LIZ());
        bounceAdButton.LIZIZ(clickArea);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(bounceAdButton, layoutParams);
        setMAdButton$SplashAd_release(bounceAdButton);
        this.a = true;
        setWillNotDraw(false);
        int iLJIIL = C21342318Xi.LJIIL(1073741823, clickArea.LIZJ);
        getFirstWaveDrawable().LIZ(iLJIIL);
        getSecondWaveDrawable().LIZ(iLJIIL);
        if (clickArea.LIZIZ()) {
            this.f = true;
            this.h = clickArea.LIZIZ;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.g = true;
    }
}
