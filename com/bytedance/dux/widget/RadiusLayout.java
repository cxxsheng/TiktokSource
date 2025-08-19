package com.bytedance.dux.widget;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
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
public class RadiusLayout extends FrameLayout {
    public final boolean a;
    public Paint b;
    public boolean c;
    public Paint d;
    public float[] e;
    public final RectF f;
    public final Path g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RadiusLayout(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RadiusLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        LJI(canvas);
        super.draw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.b.du.w.RadiusLayout", "com_bytedance_dux_widget_RadiusLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setRadius(float f) {
        this.e = new float[]{f, f, f, f, f, f, f, f};
        invalidate();
    }

    public final void LJI(Canvas canvas) {
        this.f.set(0.0f, 0.0f, getWidth(), getHeight());
        this.g.reset();
        Path path = this.g;
        RectF rectF = this.f;
        float[] fArr = this.e;
        if (fArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("radiusArray");
            fArr = null;
        }
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        Paint paint = this.d;
        if (paint != null) {
            canvas.drawPath(this.g, paint);
        }
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 1));
        canvas.clipPath(this.g);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Paint paint;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        LJI(canvas);
        super.dispatchDraw(canvas);
        if (this.c && this.a && (paint = this.b) != null) {
            this.f.set(0.0f, 0.0f, getWidth(), getHeight());
            this.g.reset();
            Path path = this.g;
            RectF rectF = this.f;
            float[] fArr = this.e;
            if (fArr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("radiusArray");
                fArr = null;
            }
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.drawPath(this.g, paint);
        }
    }

    public final void LJII(float f, float f2) {
        this.e = new float[]{f, f2, f, f2, f, f2, f, f2};
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadiusLayout(Context context, AttributeSet attributeSet, int i) {
        boolean z;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.f = new RectF();
        this.g = new Path();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04034b, R.attr.__res_0x7f040443, R.attr.__res_0x7f040444, R.attr.__res_0x7f040445, R.attr.__res_0x7f040446, R.attr.__res_0x7f0407ec, R.attr.__res_0x7f0407ee, R.attr.__res_0x7f0407ef, R.attr.__res_0x7f0407f0, R.attr.__res_0x7f0407f2, R.attr.__res_0x7f04093b, R.attr.__res_0x7f040a90, R.attr.__res_0x7f040a94, R.attr.__res_0x7f040a95, R.attr.__res_0x7f040a96, R.attr.__res_0x7f040a99, R.attr.__res_0x7f040a9a, R.attr.__res_0x7f040a9b, R.attr.__res_0x7f040a9d, R.attr.__res_0x7f040c12, R.attr.__res_0x7f040c16, R.attr.__res_0x7f040c17, R.attr.__res_0x7f040c1c}, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(2, dimension);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(4, dimension);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(1, dimension);
        float dimension5 = typedArrayObtainStyledAttributes.getDimension(3, dimension);
        int color = typedArrayObtainStyledAttributes.getColor(11, ViewCompat.MEASURED_STATE_MASK);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(14, 0);
        int dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(13, 0);
        int dimensionPixelOffset3 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(12, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(19, 0);
        float dimension6 = typedArrayObtainStyledAttributes.getDimension(22, 0.0f);
        float dimension7 = typedArrayObtainStyledAttributes.getDimension(20, 0.0f);
        float dimension8 = typedArrayObtainStyledAttributes.getDimension(21, 0.0f);
        LJIIIIZZ(dimension2, dimension3, dimension4, dimension5);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(color);
        paint.setStyle(Paint.Style.STROKE);
        if (dimensionPixelOffset2 != 0 && dimensionPixelOffset3 != 0) {
            float f = dimensionPixelOffset2;
            z = false;
            paint.setPathEffect(new DashPathEffect(new float[]{f, dimensionPixelOffset3}, 0.0f));
        } else {
            z = false;
        }
        paint.setStrokeWidth(dimensionPixelOffset);
        this.b = paint;
        if (((-16777216) & color) != 0 && dimensionPixelOffset != 0) {
            z = true;
        }
        this.c = z;
        invalidate();
        if (Build.VERSION.SDK_INT >= 28 && dimension6 > 0.0f && color2 != 0) {
            Paint paint2 = new Paint();
            paint2.setAntiAlias(true);
            paint2.setShadowLayer(dimension6, dimension7, dimension8, color2);
            this.d = paint2;
            invalidate();
        } else {
            this.d = null;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ RadiusLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    public final void LJIIIIZZ(float f, float f2, float f3, float f4) {
        this.e = new float[]{f, f, f2, f2, f4, f4, f3, f3};
        invalidate();
    }
}
