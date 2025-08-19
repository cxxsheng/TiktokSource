package com.ss.android.ugc.aweme.im.sdk.widget;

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

/* loaded from: classes45.dex */
public class CircleProgressView extends View {
    public final Paint a;
    public final Paint b;
    public RectF c;
    public float d;
    public boolean e;
    public float f;
    public int g;
    public int h;
    public Paint.Cap i;

    public final int getMHintProgressColor() {
        return this.h;
    }

    public final float getMProgress() {
        return this.d;
    }

    public final int getMProgressColor() {
        return this.g;
    }

    public final Paint.Cap getMProgressPaintStrokeCap() {
        return this.i;
    }

    public void LIZIZ() {
        setProgressWidth(this.f);
        setProgressColor(this.g);
        setHintProgressWidth(this.f);
        setHintProgressColor(this.h);
        Paint paint = this.a;
        if (paint != null) {
            paint.setStrokeCap(this.i);
        }
    }

    public final void setMHintProgressColor(int i) {
        this.h = i;
    }

    public final void setMProgress(float f) {
        this.d = f;
    }

    public final void setMProgressColor(int i) {
        this.g = i;
    }

    public final void setHintProgressWidth(float f) {
        this.b.setStrokeWidth(f);
    }

    public final void setMProgressPaintStrokeCap(Paint.Cap cap) {
        Intrinsics.checkNotNullParameter(cap, "<set-?>");
        this.i = cap;
    }

    public final void setProgressColor(int i) {
        this.g = i;
        this.a.setColor(i);
    }

    public final void setProgressWidth(float f) {
        this.f = f;
        Paint paint = this.a;
        if (paint != null) {
            paint.setStrokeWidth(f);
        }
    }

    public final void setHintProgressColor(int i) {
        this.h = i;
        this.b.setStrokeWidth(this.f);
        this.b.setColor(this.h);
    }

    public void setProgress(double d) {
        if (d > 1.0d) {
            d = 1.0d;
        }
        this.d = (float) Math.max(d, 0.0d);
        postInvalidate();
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.CircleProgressView", "com_ss_android_ugc_aweme_im_sdk_widget_CircleProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.e) {
            int width = getWidth();
            int height = getHeight();
            if (this.c == null) {
                this.c = new RectF();
            }
            float f = this.f / 2.0f;
            RectF rectF = this.c;
            rectF.left = f;
            rectF.right = width - f;
            rectF.top = f;
            rectF.bottom = height - f;
            this.e = true;
        }
        this.a.setColor(this.g);
        this.b.setColor(this.h);
        float f2 = this.d * 360.0f;
        canvas.drawArc(this.c, -90.0f, 360.0f, false, this.b);
        canvas.drawArc(this.c, -90.0f, f2, false, this.a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void LIZ(Context context, AttributeSet attributeSet) {
        Paint.Cap cap;
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040651, R.attr.__res_0x7f040a3e, R.attr.__res_0x7f040a41, R.attr.__res_0x7f040a45, R.attr.__res_0x7f040d81, R.attr.__res_0x7f040da4});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 10);
        this.g = typedArrayObtainStyledAttributes.getColor(1, -1);
        this.h = typedArrayObtainStyledAttributes.getColor(0, 0);
        int i = typedArrayObtainStyledAttributes.getInt(2, 0);
        if (i != 1) {
            if (i != 2) {
                cap = Paint.Cap.BUTT;
            } else {
                cap = Paint.Cap.SQUARE;
            }
        } else {
            cap = Paint.Cap.ROUND;
        }
        this.i = cap;
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        this.a = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        this.b = paint2;
        this.c = new RectF();
        this.f = 10.0f;
        this.g = -1;
        this.i = Paint.Cap.BUTT;
        LIZ(context, attributeSet);
        LIZIZ();
    }
}
