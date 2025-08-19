package com.rocket.android.rtc.ui.chat.middle;

import X.C0XNL;
import X.InterpolatorC836960Wlf;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.rocket.android.rtc.ui.chat.middle.LightSweepTextView;
import defpackage.v2;

/* loaded from: classes45.dex */
public class LightSweepTextView extends AppCompatTextView {
    public Rect a;
    public Paint b;
    public Interpolator c;
    public long d;
    public long e;
    public ObjectAnimator f;
    public int g;

    public final void LJIJJ() {
        ObjectAnimator objectAnimator = this.f;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        final Class<Integer> cls = Integer.class;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, new Property<LightSweepTextView, Integer>(cls) { // from class: X.08o3
            @Override // android.util.Property
            public final Integer get(LightSweepTextView lightSweepTextView) {
                return Integer.valueOf(this.LIZ.g);
            }

            @Override // android.util.Property
            public final void set(LightSweepTextView lightSweepTextView, Integer num) {
                Integer num2 = num;
                int iIntValue = num2.intValue();
                LightSweepTextView lightSweepTextView2 = this.LIZ;
                if (iIntValue != lightSweepTextView2.g) {
                    lightSweepTextView2.g = num2.intValue();
                    this.LIZ.invalidate();
                }
            }
        }, 0, getWidth());
        this.f = objectAnimatorOfInt;
        objectAnimatorOfInt.setInterpolator(this.c);
        this.f.setDuration(this.d);
        this.f.setStartDelay(this.e);
        this.f.setRepeatCount(-1);
        this.f.start();
    }

    public void setDuration(long j) {
        this.d = j;
        LJIJJ();
    }

    public void setInterpolator(Interpolator interpolator) {
        this.c = interpolator;
        LJIJJ();
    }

    public void setStartDelay(long j) {
        this.e = j;
        LJIJJ();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int iSave = canvas.save();
        try {
            canvas.translate(this.g, 0.0f);
            this.a.set(0, 0, 0, getHeight());
            canvas.drawRect(this.a, this.b);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LightSweepTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new InterpolatorC836960Wlf(0.15d, 0.12d, 0.0d);
        this.d = 1200L;
        this.e = 2000L;
        this.g = Integer.MIN_VALUE;
        setLayerType(2, null);
        this.a = new Rect();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        LJIJJ();
    }
}
