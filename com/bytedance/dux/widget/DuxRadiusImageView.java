package com.bytedance.dux.widget;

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
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class DuxRadiusImageView extends AppCompatImageView {
    public final boolean a;
    public Paint b;
    public boolean c;
    public float[] d;
    public final RectF e;
    public final Path f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxRadiusImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        LIZJ(canvas);
        super.draw(canvas);
    }

    public final void LIZJ(Canvas canvas) {
        this.e.set(0.0f, 0.0f, getWidth(), getHeight());
        this.f.reset();
        Path path = this.f;
        RectF rectF = this.e;
        float[] fArr = this.d;
        if (fArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("radiusArray");
            fArr = null;
        }
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.clipPath(this.f);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.w.DuxRadiusImageView", "com_bytedance_dux_widget_DuxRadiusImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setRadius(float f) {
        this.d = new float[]{f, f, f, f, f, f, f, f};
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        LIZJ(canvas);
        super.dispatchDraw(canvas);
        if (this.c && this.a && (paint = this.b) != null) {
            this.e.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f.reset();
            Path path = this.f;
            RectF rectF = this.e;
            float[] fArr = this.d;
            if (fArr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("radiusArray");
                fArr = null;
            }
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.drawPath(this.f, paint);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxRadiusImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.e = new RectF();
        this.f = new Path();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04034b, R.attr.__res_0x7f040443, R.attr.__res_0x7f040444, R.attr.__res_0x7f040445, R.attr.__res_0x7f040446, R.attr.__res_0x7f040a90, R.attr.__res_0x7f040a94, R.attr.__res_0x7f040a95, R.attr.__res_0x7f040a96}, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(2, dimension);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(4, dimension);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(1, dimension);
        float dimension5 = typedArrayObtainStyledAttributes.getDimension(3, dimension);
        int color = typedArrayObtainStyledAttributes.getColor(5, ViewCompat.MEASURED_STATE_MASK);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(8, 0);
        int dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(7, 0);
        int dimensionPixelOffset3 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, 0);
        LJ(dimension2, dimension3, dimension4, dimension5);
        LJIIIIZZ(color, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ DuxRadiusImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    public final void LJ(float f, float f2, float f3, float f4) {
        this.d = new float[]{f, f, f2, f2, f4, f4, f3, f3};
        invalidate();
    }

    public final void LJIIIIZZ(int i, int i2, int i3, int i4) {
        Paint paint = new Paint();
        boolean z = true;
        paint.setAntiAlias(true);
        paint.setColor(i);
        paint.setStyle(Paint.Style.STROKE);
        if (i3 != 0 && i4 != 0) {
            paint.setPathEffect(new DashPathEffect(new float[]{i3, i4}, 0.0f));
        }
        paint.setStrokeWidth(i2);
        this.b = paint;
        if ((i & ViewCompat.MEASURED_STATE_MASK) == 0 || i2 == 0) {
            z = false;
        }
        this.c = z;
        invalidate();
    }
}
