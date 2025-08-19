package com.ss.android.ugc.aweme.im.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GradientLinearLayout extends LinearLayout {
    public final Paint a;
    public RectF b;
    public LinearGradient c;
    public float d;
    public int e;
    public int f;
    public Integer[] g;
    public Float[] h;
    public GradientDrawable.Orientation i;

    public final Integer[] getColors() {
        return this.g;
    }

    public final LinearGradient getLg() {
        return this.c;
    }

    @Override // android.widget.LinearLayout
    public final GradientDrawable.Orientation getOrientation() {
        return this.i;
    }

    public final Float[] getPositions() {
        return this.h;
    }

    public final float getRadius() {
        return this.d;
    }

    public final int getX1() {
        return this.e;
    }

    public final int getY1() {
        return this.f;
    }

    public final void setColors(Integer[] numArr) {
        this.g = numArr;
    }

    public final void setLg(LinearGradient linearGradient) {
        this.c = linearGradient;
    }

    public final void setOrientation(GradientDrawable.Orientation orientation) {
        this.i = orientation;
    }

    public final void setPositions(Float[] fArr) {
        this.h = fArr;
    }

    public final void setRadius(float f) {
        this.d = f;
    }

    public final void setX1(int i) {
        this.e = i;
    }

    public final void setY1(int i) {
        this.f = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.w.GradientLinearLayout", "com_ss_android_ugc_aweme_im_widget_GradientLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.g != null && this.h != null) {
            if (this.e == 0 && this.f == 0) {
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                GradientDrawable.Orientation orientation = this.i;
                if (orientation == GradientDrawable.Orientation.TOP_BOTTOM) {
                    this.f = measuredHeight;
                }
                if (orientation == GradientDrawable.Orientation.LEFT_RIGHT) {
                    this.e = measuredWidth;
                }
            }
            float f = this.e;
            float f2 = this.f;
            Integer[] numArr = this.g;
            Intrinsics.checkNotNull(numArr);
            int[] intArray = ArraysKt___ArraysKt.toIntArray(numArr);
            Float[] fArr = this.h;
            Intrinsics.checkNotNull(fArr);
            this.c = new LinearGradient(0.0f, 0.0f, f, f2, intArray, ArraysKt___ArraysKt.toFloatArray(fArr), Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.c;
        if (linearGradient != null) {
            this.a.setShader(linearGradient);
            RectF rectF = this.b;
            if (rectF != null) {
                float f3 = this.d;
                canvas.drawRoundRect(rectF, f3, f3, this.a);
            }
        }
    }

    public GradientLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Paint(1);
    }

    public final void LIZ(Integer[] colors, Float[] positions, float f, GradientDrawable.Orientation orientation) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(positions, "positions");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        this.g = colors;
        this.h = positions;
        this.d = f;
        this.i = orientation;
        invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == 0 && i2 == 0) {
            return;
        }
        this.b = new RectF(0.0f, 0.0f, i, i2);
        GradientDrawable.Orientation orientation = this.i;
        if (orientation == GradientDrawable.Orientation.TOP_BOTTOM) {
            this.f = i2;
        }
        if (orientation == GradientDrawable.Orientation.LEFT_RIGHT) {
            this.e = i;
        }
    }
}
