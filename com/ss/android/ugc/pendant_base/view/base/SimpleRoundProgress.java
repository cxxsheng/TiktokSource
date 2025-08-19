package com.ss.android.ugc.pendant_base.view.base;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class SimpleRoundProgress extends View {
    public final Paint a;
    public final int b;
    public float c;
    public int d;
    public float e;
    public int f;
    public final int g;
    public float h;
    public float i;
    public float j;
    public RectF k;

    public synchronized float getProgress() {
        return this.h;
    }

    public void setProgressColor(int i) {
        this.d = i;
    }

    public void setStyle(int i) {
        this.f = i;
    }

    public void setRoundWidth(float f) {
        this.c = f;
        this.e = f;
    }

    public synchronized void setMax(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("max not less than 0");
        }
    }

    public synchronized void setProgress(float f) {
        if (f >= 0.0f) {
            if (f > 1.0f) {
                f = 1.0f;
            }
            this.h = f;
            postInvalidate();
        } else {
            throw new IllegalArgumentException("progress not less than 0");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.ba.SimpleRoundProgress", "com_ss_android_ugc_pendant_base_view_base_SimpleRoundProgress_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.a.setShader(null);
        this.a.setStrokeWidth(this.c);
        this.a.setColor(this.b);
        this.a.setStrokeCap(Paint.Cap.ROUND);
        this.a.setAntiAlias(true);
        int i = this.f;
        if (i != 0) {
            if (i == 1) {
                this.a.setStyle(Paint.Style.FILL_AND_STROKE);
            }
        } else {
            this.a.setStyle(Paint.Style.STROKE);
        }
        float f = this.i;
        canvas.drawCircle(f, f, this.j, this.a);
        this.a.setStrokeWidth(this.e);
        this.a.setColor(this.d);
        if (this.k == null) {
            float f2 = this.i;
            float f3 = this.j;
            this.k = new RectF(f2 - f3, f2 - f3, f2 + f3, f2 + f3);
        }
        float f4 = this.h * 360.0f;
        int i2 = this.f;
        if (i2 != 0) {
            if (i2 == 1) {
                canvas.drawArc(this.k, this.g, f4, true, this.a);
                return;
            }
            return;
        }
        canvas.drawArc(this.k, this.g, f4, false, this.a);
    }

    public SimpleRoundProgress(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new Paint();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040cd5, R.attr.__res_0x7f040cd6, R.attr.__res_0x7f040cd7, R.attr.__res_0x7f040cd8, R.attr.__res_0x7f040cd9, R.attr.__res_0x7f040cda, R.attr.__res_0x7f040cdb});
        this.b = typedArrayObtainStyledAttributes.getColor(3, -65536);
        this.c = typedArrayObtainStyledAttributes.getDimension(4, 5.0f);
        this.d = typedArrayObtainStyledAttributes.getColor(1, -16711936);
        this.e = typedArrayObtainStyledAttributes.getDimension(2, this.c);
        this.f = typedArrayObtainStyledAttributes.getInt(6, 0);
        this.g = typedArrayObtainStyledAttributes.getInt(5, 90);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float width = getWidth() / 2.0f;
        this.i = width;
        this.j = width - (this.c / 2.0f);
    }
}
