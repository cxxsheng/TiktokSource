package com.ss.android.ugc.aweme.discover.commodity.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class BezierView extends View {
    public final float a;
    public final Paint b;
    public final Paint c;
    public Path d;
    public int e;
    public int f;
    public String g;
    public String h;
    public final int i;
    public final float j;
    public LinearGradient k;

    public final float getStartY() {
        return 0.0f;
    }

    public final int getA() {
        return this.f;
    }

    public final float getDensity() {
        return this.a;
    }

    public final String getEndColor() {
        return this.h;
    }

    public final float getEndY() {
        return this.j;
    }

    public final int getGradientHeightPx() {
        return this.i;
    }

    public final int getN() {
        return this.e;
    }

    public final Path getPath() {
        return this.d;
    }

    public final LinearGradient getShader() {
        return this.k;
    }

    public final String getStartColor() {
        return this.g;
    }

    public final void setA(int i) {
        this.f = i;
    }

    public final void setN(int i) {
        this.e = i;
    }

    public final void setEndColor(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.h = value;
    }

    public final void setPath(Path path) {
        Intrinsics.checkNotNullParameter(path, "<set-?>");
        this.d = path;
    }

    public final void setShader(LinearGradient linearGradient) {
        Intrinsics.checkNotNullParameter(linearGradient, "<set-?>");
        this.k = linearGradient;
    }

    public final void setStartColor(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.g = value;
    }

    public final void seta(int i) {
        this.f = i;
        invalidate();
    }

    public final void setn(int i) {
        this.e = i;
        invalidate();
    }

    public final void setStart(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setStartColor(value);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.v.BezierView", "com_ss_android_ugc_aweme_discover_commodity_view_BezierView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setEnd(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setEndColor(value);
        this.k = new LinearGradient(0.0f, 0.0f, 0.0f, this.j, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.g), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.h)}, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.d.reset();
        this.b.setShader(this.k);
        float width = getWidth() - (this.a * 0.5f);
        float height = getHeight();
        float f = this.a;
        float f2 = height - (f * 0.5f);
        int i = this.e;
        int i2 = this.f;
        float f3 = (width / i) * i2;
        float f4 = (width / i) * (i2 - 1);
        float f5 = f * 16.0f;
        float f6 = f * 34.0f;
        float f7 = f * 50.0f;
        float f8 = f * 48.0f;
        float f9 = f * 14.0f;
        if (i2 == 1) {
            Path path = this.d;
            double d = f3;
            double d2 = width;
            double d3 = 0.051d * d2;
            float f10 = (float) (d - d3);
            path.moveTo(f10, (f * 0.5f) + 0.0f);
            float f11 = this.a;
            path.lineTo(f11 * 16.0f, (f11 * 0.5f) + 0.0f);
            float f12 = this.a;
            path.quadTo((f12 * 0.5f) + 0.0f, (f12 * 0.5f) + 0.0f, (f12 * 0.5f) + 0.0f, f12 * 16.0f);
            float f13 = this.a;
            float f14 = 16;
            path.lineTo((f13 * 0.5f) + 0.0f, f2 - (f13 * f14));
            float f15 = this.a;
            path.quadTo((f15 * 0.5f) + 0.0f, f2, f15 * 16.0f, f2);
            path.lineTo(width - (this.a * f14), f2);
            path.quadTo(width, f2, width, f2 - (f14 * this.a));
            path.lineTo(width, this.a * 50.0f);
            float f16 = this.a;
            path.quadTo(width, f16 * 34.0f, width - f9, f16 * 34.0f);
            path.lineTo((float) (d + d3), this.a * 34.0f);
            double d4 = 0.034d * d2;
            float f17 = this.a;
            double d5 = 0.018d * d2;
            double d6 = d2 * 0.011d;
            path.cubicTo((float) (d + d4), f17 * 34.0f, (float) (d5 + d), f17 * 30.576f, (float) (d6 + d), f17 * 25.1554f);
            path.lineTo((float) (d - d6), this.a * 8.84458f);
            float f18 = this.a;
            path.cubicTo((float) (d - d5), f18 * 3.42404f, (float) (d - d4), (f18 * 0.5f) + 0.0f, f10, (f18 * 0.5f) + 0.0f);
            path.close();
            canvas.drawPath(this.d, this.b);
            canvas.drawPath(this.d, this.c);
            return;
        }
        if (i2 == i) {
            Path path2 = this.d;
            double d7 = f4;
            double d8 = width;
            double d9 = 0.051d * d8;
            float f19 = (float) (d7 + d9);
            path2.moveTo(f19, (f * 0.5f) + 0.0f);
            float f20 = 16;
            float f21 = this.a;
            path2.lineTo(width - (f20 * f21), (f21 * 0.5f) + 0.0f);
            float f22 = this.a;
            path2.quadTo(width, (0.5f * f22) + 0.0f, width, f22 * 16.0f);
            path2.lineTo(width, f2 - (this.a * f20));
            path2.quadTo(width, f2, width - (this.a * f20), f2);
            path2.lineTo(this.a * 16.0f, f2);
            float f23 = this.a;
            path2.quadTo((f23 * 0.5f) + 0.0f, f2, (f23 * 0.5f) + 0.0f, f2 - (f20 * f23));
            float f24 = this.a;
            path2.lineTo((f24 * 0.5f) + 0.0f, f24 * 50.0f);
            float f25 = this.a;
            path2.quadTo((f25 * 0.5f) + 0.0f, f25 * 34.0f, f9, f25 * 34.0f);
            path2.lineTo((float) (d7 - d9), this.a * 34.0f);
            double d10 = 0.034d * d8;
            float f26 = this.a;
            path2.cubicTo((float) (d7 - d10), f26 * 34.0f, (float) (((-0.018d) * d8) + d7), f26 * 30.576f, (float) (((-0.011d) * d8) + d7), f26 * 25.1554f);
            path2.lineTo((float) (d7 + (0.011d * d8)), this.a * 8.84458f);
            float f27 = this.a;
            path2.cubicTo((float) ((d8 * 0.018d) + d7), f27 * 3.42404f, (float) (d7 + d10), (f27 * 0.5f) + 0.0f, f19, (f27 * 0.5f) + 0.0f);
            path2.close();
            canvas.drawPath(this.d, this.b);
            canvas.drawPath(this.d, this.c);
            return;
        }
        Path path3 = this.d;
        double d11 = f3;
        double d12 = width;
        double d13 = 0.051d * d12;
        float f28 = (float) (d11 + d13);
        path3.moveTo(f28, f6);
        float f29 = width - f5;
        path3.lineTo(f29, f6);
        path3.quadTo(width, f6, width, f8);
        float f30 = f2 - f5;
        path3.lineTo(width, f30);
        path3.quadTo(width, f2, f29, f2);
        path3.lineTo(f5, f2);
        float f31 = this.a;
        path3.quadTo((f31 * 0.5f) + 0.0f, f2, (f31 * 0.5f) + 0.0f, f30);
        path3.lineTo((this.a * 0.5f) + 0.0f, f7);
        path3.quadTo((this.a * 0.5f) + 0.0f, f6, f9, f6);
        double d14 = f4;
        path3.lineTo((float) (d14 - d13), f6);
        double d15 = d12 * 0.034d;
        double d16 = (-0.018d) * d12;
        float f32 = this.a;
        double d17 = d12 * (-0.011d);
        path3.cubicTo((float) (d14 - d15), f6, (float) (d16 + d14), f32 * 30.576f, (float) (d17 + d14), f32 * 25.1554f);
        double d18 = d12 * 0.011d;
        path3.lineTo((float) (d14 + d18), this.a * 8.84458f);
        double d19 = d12 * 0.018d;
        float f33 = this.a;
        path3.cubicTo((float) (d14 + d19), f33 * 3.42404f, (float) (d14 + d15), (f33 * 0.5f) + 0.0f, (float) (d14 + d13), (f33 * 0.5f) + 0.0f);
        path3.lineTo((float) (d11 - d13), (this.a * 0.5f) + 0.0f);
        float f34 = this.a;
        path3.cubicTo((float) (d11 - d15), (0.5f * f34) + 0.0f, (float) (d16 + d11), f34 * 3.42404f, (float) (d17 + d11), f34 * 8.84458f);
        path3.lineTo((float) (d11 + d18), this.a * 25.1554f);
        float f35 = this.a;
        path3.cubicTo((float) (d11 + d19), f35 * 30.576f, (float) (d11 + d15), f35 * 34.0f, f28, f35 * 34.0f);
        path3.close();
        canvas.drawPath(this.d, this.b);
        canvas.drawPath(this.d, this.c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BezierView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        float f = context.getResources().getDisplayMetrics().density;
        this.a = f;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060140));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f * 1.0f);
        this.c = paint2;
        this.d = new Path();
        this.e = 1;
        this.f = 1;
        this.g = "#FFDADA";
        this.h = "#FFFFFF";
        int iApplyDimension = (int) TypedValue.applyDimension(1, 30.0f, getResources().getDisplayMetrics());
        this.i = iApplyDimension;
        float f2 = iApplyDimension;
        this.j = f2;
        this.k = new LinearGradient(0.0f, 0.0f, 0.0f, f2, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.g), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.h)}, (float[]) null, Shader.TileMode.CLAMP);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        paint.setStyle(Paint.Style.FILL);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040a09, R.attr.__res_0x7f040d37}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.e = typedArrayObtainStyledAttributes.getInt(1, 0);
            this.f = typedArrayObtainStyledAttributes.getInt(0, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
