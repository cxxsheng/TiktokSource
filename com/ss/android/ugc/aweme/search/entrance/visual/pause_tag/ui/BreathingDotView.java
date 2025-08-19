package com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui;

import X.C0XNL;
import X.InterpolatorC699100RNp;
import Y.AUListenerS205S0100000_20;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionTagAnimMemoryLeakExp;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class BreathingDotView extends View {
    public float a;
    public final ValueAnimator b;
    public final Paint c;
    public final Paint d;
    public boolean e;

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (((Boolean) SearchVisionTagAnimMemoryLeakExp.LIZJ.getValue()).booleanValue() && this.e) {
            LIZIZ();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (((Boolean) SearchVisionTagAnimMemoryLeakExp.LIZJ.getValue()).booleanValue()) {
            LIZ();
        }
    }

    public final void LIZ() {
        this.e = false;
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null && !valueAnimator.isStarted()) {
            return;
        }
        ValueAnimator valueAnimator2 = this.b;
        if (valueAnimator2 != null) {
            valueAnimator2.end();
        }
        ValueAnimator valueAnimator3 = this.b;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator4 = this.b;
        if (valueAnimator4 != null) {
            valueAnimator4.removeAllListeners();
        }
    }

    public final void LIZIZ() {
        ValueAnimator valueAnimator;
        this.e = true;
        if (((Boolean) SearchVisionTagAnimMemoryLeakExp.LIZJ.getValue()).booleanValue() && !isAttachedToWindow()) {
            return;
        }
        ValueAnimator valueAnimator2 = this.b;
        if ((valueAnimator2 == null || !valueAnimator2.isStarted()) && (valueAnimator = this.b) != null) {
            valueAnimator.addUpdateListener(new AUListenerS205S0100000_20(this, 80));
            valueAnimator.start();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.visual.pause_tag.ui.BreathingDotView", "com_ss_android_ugc_aweme_search_entrance_visual_pause_tag_ui_BreathingDotView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, UIUtils.dip2Px(getContext(), 3.0f), this.c);
        float fDip2Px = UIUtils.dip2Px(getContext(), this.a + 4.0f);
        Paint paint = this.d;
        paint.setStrokeWidth(UIUtils.dip2Px(getContext(), (2 * this.a) + 2.0f));
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, fDip2Px, paint);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        if (!((Boolean) SearchVisionTagAnimMemoryLeakExp.LIZIZ.getValue()).booleanValue() && this.b != null) {
            if (i == 0) {
                LIZIZ();
            } else {
                LIZ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BreathingDotView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        this.c = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(Color.argb(87, 0, 0, 0));
        paint2.setStrokeWidth(UIUtils.dip2Px(context, 2.0f));
        this.d = paint2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC699100RNp(0.46d, 0.0d, 0.18d, 1.0d));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(2);
        this.b = valueAnimatorOfFloat;
    }
}
