package com.ss.android.ugc.aweme.commercialize.uikit.animator;

import X.C0XNL;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MaskAnimationView extends FrameLayout {
    public final PointF a;
    public final RectF b;
    public final Lazy c;

    private final ValueAnimator getAnimator() {
        return (ValueAnimator) this.c.getValue();
    }

    public final void LIZ() {
        getAnimator().start();
        Intrinsics.checkNotNullExpressionValue(getAnimator(), "<get-animator>(...)");
    }

    public final void LIZIZ() {
        ValueAnimator animator = getAnimator();
        Intrinsics.checkNotNullExpressionValue(animator, "<get-animator>(...)");
        animator.setInterpolator(new CubicBezierInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
    }

    public final void setDuration(long j) {
        getAnimator().setDuration(j);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.clipRect(this.b);
        super.draw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.uik.ani.MaskAnimationView", "com_ss_android_ugc_aweme_commercialize_uikit_animator_MaskAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaskAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new PointF();
        this.b = new RectF();
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 294));
        setWillNotDraw(false);
    }
}
