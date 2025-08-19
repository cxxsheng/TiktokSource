package com.ss.android.ugc.tools.view.widget;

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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CircleProgressView extends View {
    public Paint a;
    public Paint b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public float i;
    public final RectF j;

    public final int getHeight$creativex_lib_runtime_release() {
        return this.d;
    }

    public final int getWidth$creativex_lib_runtime_release() {
        return this.c;
    }

    public final void setCircleRadius(float f) {
        this.i = f;
    }

    public final void setHeight$creativex_lib_runtime_release(int i) {
        this.d = i;
    }

    public final void setMaxProgress(int i) {
        this.f = i;
    }

    public final void setStartAngle(int i) {
        this.g = i;
    }

    public final void setWidth$creativex_lib_runtime_release(int i) {
        this.c = i;
    }

    public final void setProgress(int i) {
        this.e = i;
        invalidate();
    }

    public final void setBgCircleColor(int i) {
        Paint paint = this.a;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPaint");
            paint = null;
        }
        paint.setColor(i);
    }

    public final void setCircleWidth(int i) {
        Paint paint = this.b;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
            paint = null;
        }
        paint.setStrokeWidth(i);
    }

    public final void setProgressColor(int i) {
        Paint paint = this.b;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
            paint = null;
        }
        paint.setColor(i);
    }

    public final void setBgCircleWidth(int i) {
        this.h = i / 2;
        Paint paint = this.a;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPaint");
            paint = null;
        }
        paint.setStrokeWidth(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.CircleProgressView", "com_ss_android_ugc_tools_view_widget_CircleProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = this.i;
        if (f > 0.0f) {
            RectF rectF = this.j;
            int i = this.c;
            rectF.set((i / 2) - f, (this.d / 2) - f, (i / 2) + f, (i / 2) + f);
        } else {
            RectF rectF2 = this.j;
            int i2 = this.h;
            rectF2.set(i2, i2, this.c - i2, this.d - i2);
        }
        RectF rectF3 = this.j;
        float f2 = this.g - 90;
        float f3 = ((this.e * 1.0f) / this.f) * 360;
        Paint paint = this.b;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
            paint = null;
        }
        canvas.drawArc(rectF3, f2, f3, false, paint);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c = View.MeasureSpec.getSize(i);
        this.d = View.MeasureSpec.getSize(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = 100;
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.a;
        Paint paint3 = null;
        if (paint2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPaint");
            paint2 = null;
        }
        paint2.setStyle(Paint.Style.STROKE);
        Paint paint4 = this.a;
        if (paint4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgPaint");
        } else {
            paint3 = paint4;
        }
        Paint paint5 = new Paint(paint3);
        this.b = paint5;
        paint5.setStrokeCap(Paint.Cap.ROUND);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040e24, R.attr.__res_0x7f040e25, R.attr.__res_0x7f040e26, R.attr.__res_0x7f040e27, R.attr.__res_0x7f040e28, R.attr.__res_0x7f040e29, R.attr.__res_0x7f040e2a, R.attr.__res_0x7f040e2b, R.attr.__res_0x7f040e2c, R.attr.__res_0x7f040e2d, R.attr.__res_0x7f040e2e, R.attr.__res_0x7f040e2f, R.attr.__res_0x7f040e30, R.attr.__res_0x7f040e31, R.attr.__res_0x7f040e32, R.attr.__res_0x7f040e33, R.attr.__res_0x7f040e34, R.attr.__res_0x7f040e35, R.attr.__res_0x7f040e36, R.attr.__res_0x7f040e37, R.attr.__res_0x7f040e38, R.attr.__res_0x7f040e39, R.attr.__res_0x7f040e3a, R.attr.__res_0x7f040e3b, R.attr.__res_0x7f040e3c, R.attr.__res_0x7f040e3d, R.attr.__res_0x7f040e3e, R.attr.__res_0x7f040e3f});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.i = typedArrayObtainStyledAttributes.getDimension(14, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.j = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
