package com.ss.android.ugc.aweme.pad_impl.channel.widget;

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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RadiusConstraintLayout extends ConstraintLayout {
    public final boolean a;
    public Paint b;
    public boolean c;
    public float[] d;
    public final RectF e;
    public final Path f;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        D1(canvas);
        super.draw(canvas);
    }

    public final void D1(Canvas canvas) {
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

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.w.RadiusConstraintLayout", "com_ss_android_ugc_aweme_pad_impl_channel_widget_RadiusConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setRadius(float f) {
        this.d = new float[]{f, f, f, f, f, f, f, f};
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) throws NumberFormatException {
        Paint paint;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        D1(canvas);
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RadiusConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadiusConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.e = new RectF();
        this.f = new Path();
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
        this.d = new float[]{dimension2, dimension2, dimension3, dimension3, dimension5, dimension5, dimension4, dimension4};
        invalidate();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(color);
        paint.setStyle(Paint.Style.STROKE);
        if (dimensionPixelOffset2 != 0 && dimensionPixelOffset3 != 0) {
            paint.setPathEffect(new DashPathEffect(new float[]{dimensionPixelOffset2, dimensionPixelOffset3}, 0.0f));
        }
        paint.setStrokeWidth(dimensionPixelOffset);
        this.b = paint;
        this.c = (((-16777216) & color) == 0 || dimensionPixelOffset == 0) ? false : true;
        invalidate();
        typedArrayObtainStyledAttributes.recycle();
    }
}
