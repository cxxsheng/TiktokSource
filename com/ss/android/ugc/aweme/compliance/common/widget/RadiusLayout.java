package com.ss.android.ugc.aweme.compliance.common.widget;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RadiusLayout extends FrameLayout {
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public Paint f;
    public boolean g;

    public final void setStrokeVisible(boolean z) {
        this.e = z;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        LIZ(canvas);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.com.w.RadiusLayout", "com_ss_android_ugc_aweme_compliance_common_widget_RadiusLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(Canvas canvas) {
        Path path = new Path();
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        int i = this.a;
        int i2 = this.b;
        int i3 = this.d;
        int i4 = this.c;
        path.addRoundRect(rectF, new float[]{i, i, i2, i2, i3, i3, i4, i4}, Path.Direction.CW);
        canvas.clipPath(path);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        LIZ(canvas);
        super.dispatchDraw(canvas);
        if (this.g && this.e && this.f != null) {
            Path path = new Path();
            RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
            float f = this.a;
            float f2 = this.b;
            float f3 = this.d;
            float f4 = this.c;
            path.addRoundRect(rectF, new float[]{f, f, f2, f2, f3, f3, f4, f4}, Path.Direction.CW);
            Paint paint = this.f;
            Intrinsics.checkNotNull(paint);
            canvas.drawPath(path, paint);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadiusLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        this.e = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04034b, R.attr.__res_0x7f040443, R.attr.__res_0x7f040444, R.attr.__res_0x7f040445, R.attr.__res_0x7f040446, R.attr.__res_0x7f0407ec, R.attr.__res_0x7f0407ee, R.attr.__res_0x7f0407ef, R.attr.__res_0x7f0407f0, R.attr.__res_0x7f0407f2, R.attr.__res_0x7f04093b, R.attr.__res_0x7f040a90, R.attr.__res_0x7f040a94, R.attr.__res_0x7f040a95, R.attr.__res_0x7f040a96, R.attr.__res_0x7f040a99, R.attr.__res_0x7f040a9a, R.attr.__res_0x7f040a9b, R.attr.__res_0x7f040a9d, R.attr.__res_0x7f040c12, R.attr.__res_0x7f040c16, R.attr.__res_0x7f040c17, R.attr.__res_0x7f040c1c}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
        int dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(7, dimensionPixelOffset);
        int dimensionPixelOffset3 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(9, dimensionPixelOffset);
        int dimensionPixelOffset4 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, dimensionPixelOffset);
        int dimensionPixelOffset5 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(8, dimensionPixelOffset);
        int color = typedArrayObtainStyledAttributes.getColor(15, ViewCompat.MEASURED_STATE_MASK);
        int dimensionPixelOffset6 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(18, 0);
        int dimensionPixelOffset7 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(17, 0);
        int dimensionPixelOffset8 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(16, 0);
        this.a = dimensionPixelOffset2;
        this.b = dimensionPixelOffset3;
        this.c = dimensionPixelOffset4;
        this.d = dimensionPixelOffset5;
        Paint paint = new Paint();
        this.f = paint;
        Intrinsics.checkNotNull(paint);
        paint.setAntiAlias(true);
        Paint paint2 = this.f;
        Intrinsics.checkNotNull(paint2);
        paint2.setColor(color);
        Paint paint3 = this.f;
        Intrinsics.checkNotNull(paint3);
        paint3.setStyle(Paint.Style.STROKE);
        if (dimensionPixelOffset7 != 0 && dimensionPixelOffset8 != 0) {
            Paint paint4 = this.f;
            Intrinsics.checkNotNull(paint4);
            paint4.setPathEffect(new DashPathEffect(new float[]{dimensionPixelOffset7, dimensionPixelOffset8}, 0.0f));
        }
        Paint paint5 = this.f;
        Intrinsics.checkNotNull(paint5);
        paint5.setStrokeWidth(dimensionPixelOffset6);
        if ((color & ViewCompat.MEASURED_STATE_MASK) != 0 && dimensionPixelOffset6 != 0) {
            z = true;
        }
        this.g = z;
        typedArrayObtainStyledAttributes.recycle();
    }
}
