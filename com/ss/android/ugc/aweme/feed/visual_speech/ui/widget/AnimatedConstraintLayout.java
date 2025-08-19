package com.ss.android.ugc.aweme.feed.visual_speech.ui.widget;

import X.C085X;
import X.C0XNL;
import X.InterfaceC2138408Jf;
import X.InterfaceC2138508Jg;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Outline;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class AnimatedConstraintLayout extends ConstraintLayout {
    public static final Interpolator j;
    public static final Interpolator k;
    public int a;
    public int b;
    public Integer c;
    public int d;
    public InterfaceC2138408Jf e;
    public C085X f;
    public InterfaceC2138508Jg g;
    public final Lazy h;
    public final Lazy i;

    public static /* synthetic */ void getAnimationType$annotations() {
    }

    public static /* synthetic */ void getState$annotations() {
    }

    public final int getAnimationType() {
        return this.b;
    }

    public final int getState() {
        return this.a;
    }

    private final ValueAnimator getTranslationYHideAnimation() {
        return (ValueAnimator) this.i.getValue();
    }

    private final ValueAnimator getTranslationYShowAnimation() {
        return (ValueAnimator) this.h.getValue();
    }

    static {
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        j = interpolatorCreate;
        Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate2, "create(...)");
        k = interpolatorCreate2;
    }

    public final void setAnimationType(int i) {
        this.b = i;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
    }

    public final void setOnStateChangeListener(InterfaceC2138508Jg stateChangeListener) {
        Intrinsics.checkNotNullParameter(stateChangeListener, "stateChangeListener");
        this.g = stateChangeListener;
    }

    public final void setOnTranslationYChangeListener(InterfaceC2138408Jf translationYListener) {
        Intrinsics.checkNotNullParameter(translationYListener, "translationYListener");
        this.e = translationYListener;
    }

    public final void setTranslationYStartListener(C085X translationYAnimListener) {
        Intrinsics.checkNotNullParameter(translationYAnimListener, "translationYAnimListener");
        this.f = translationYAnimListener;
    }

    public final void setFixedHeightValue(int i) {
        this.d = i;
        getLayoutParams().height = i;
        requestLayout();
    }

    public final void setState(int i) {
        if (this.a != i) {
            this.a = i;
            InterfaceC2138508Jg interfaceC2138508Jg = this.g;
            if (interfaceC2138508Jg != null) {
                interfaceC2138508Jg.onStateChange(i);
            }
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        InterfaceC2138408Jf interfaceC2138408Jf = this.e;
        if (interfaceC2138408Jf != null) {
            interfaceC2138408Jf.LIZ(f);
        }
    }

    public static void E1(AnimatedConstraintLayout animatedConstraintLayout) {
        ValueAnimator translationYShowAnimation = animatedConstraintLayout.getTranslationYShowAnimation();
        Intrinsics.checkNotNull(translationYShowAnimation);
        if (!translationYShowAnimation.isRunning()) {
            translationYShowAnimation.start();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vis3.ui.w.AnimatedConstraintLayout", "com_ss_android_ugc_aweme_feed_visual_speech_ui_widget_AnimatedConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTopCorner(final Integer num) {
        if (Intrinsics.areEqual(num, this.c)) {
            return;
        }
        this.c = num;
        if (num != null && num.intValue() > 0) {
            setOutlineProvider(new ViewOutlineProvider() { // from class: X.08J4
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    if (view == null) {
                        return;
                    }
                    int width = view.getWidth();
                    int height = view.getHeight();
                    if (outline != null) {
                        outline.setRoundRect(0, 0, width, height + num.intValue(), num.intValue());
                    }
                }
            });
            setClipToOutline(true);
        } else {
            setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnimatedConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void D1(final AnimatedConstraintLayout animatedConstraintLayout, boolean z) {
        if (z) {
            ValueAnimator translationYHideAnimation = animatedConstraintLayout.getTranslationYHideAnimation();
            Intrinsics.checkNotNull(translationYHideAnimation);
            if (!translationYHideAnimation.isRunning()) {
                translationYHideAnimation.start();
                return;
            }
            return;
        }
        animatedConstraintLayout.setVisibility(8);
        TimonTransmit.android_view_View_post(animatedConstraintLayout, new Runnable() { // from class: X.085Y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setState(3);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 3;
        this.d = -1;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS835S0100000_4(this, 296));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS835S0100000_4(this, 295));
    }
}
