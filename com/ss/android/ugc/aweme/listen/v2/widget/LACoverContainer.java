package com.ss.android.ugc.aweme.listen.v2.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class LACoverContainer extends FrameLayout {
    public static final float j = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final float k = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public Float a;
    public final Path b;
    public final Path c;
    public final Path d;
    public final int[] e;
    public final int[] f;
    public final Paint g;
    public final Paint h;
    public final Paint i;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawPath(this.b, this.g);
        canvas.drawPath(this.c, this.h);
        canvas.drawPath(this.d, this.i);
        super.dispatchDraw(canvas);
    }

    public final void setExpectedContentRatio(Float f) {
        if (f == null || f.floatValue() <= 0.0f) {
            f = null;
        }
        this.a = f;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.w.LACoverContainer", "com_ss_android_ugc_aweme_listen_v2_widget_LACoverContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LACoverContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new Path();
        this.c = new Path();
        this.d = new Path();
        this.e = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0DFFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1FFFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0AFFFFFF")};
        this.f = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#32FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#08FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#03FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00FFFFFF")};
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(4.0f);
        this.g = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        float f = j;
        paint2.setStrokeWidth(f);
        this.h = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(2.0f);
        this.i = paint3;
        int i = (int) (f + 4.0f + 2.0f);
        setPadding(i, i, i, i);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Pair pair;
        Float f;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == 1073741824 && mode2 == 1073741824 && (f = this.a) != null) {
            float fFloatValue = f.floatValue();
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            Integer numValueOf = Integer.valueOf((size2 - getPaddingTop()) - getPaddingBottom());
            if (numValueOf.intValue() > 0 && 1 != 0) {
                int iIntValue = numValueOf.intValue();
                Float fValueOf = Float.valueOf(((size - getPaddingLeft()) - getPaddingRight()) / fFloatValue);
                if (fValueOf.floatValue() > 0.0f) {
                    float fFloatValue2 = fValueOf.floatValue();
                    float f2 = iIntValue;
                    if (fFloatValue2 < f2) {
                        size2 = ((int) fFloatValue2) + getPaddingTop() + getPaddingBottom();
                    } else if (fFloatValue2 > f2) {
                        size = ((int) (f2 * fFloatValue)) + getPaddingLeft() + getPaddingRight();
                    }
                    pair = TuplesKt.to(Integer.valueOf(View.MeasureSpec.makeMeasureSpec(size, mode)), Integer.valueOf(View.MeasureSpec.makeMeasureSpec(size2, mode2)));
                } else {
                    pair = TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
                }
            } else {
                pair = TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
            }
        } else {
            pair = TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
        }
        super.onMeasure(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i;
        float f2 = f - 2.0f;
        float f3 = i2;
        float f4 = f3 - 2.0f;
        this.g.setShader(new LinearGradient(2.0f, 2.0f, f2, f4, this.f, (float[]) null, Shader.TileMode.CLAMP));
        this.b.reset();
        Path path = this.b;
        float f5 = k;
        path.addRoundRect(2.0f, 2.0f, f2, f4, f5, f5, Path.Direction.CW);
        float f6 = j;
        float f7 = 2;
        float f8 = (f6 / f7) + 4.0f;
        float f9 = f - f8;
        float f10 = f3 - f8;
        this.h.setShader(new LinearGradient(f8, f8, f9, f10, this.e, (float[]) null, Shader.TileMode.CLAMP));
        float f11 = (f5 - 2.0f) - (f6 / f7);
        this.c.reset();
        this.c.addRoundRect(f8, f8, f9, f10, f11, f11, Path.Direction.CW);
        float f12 = 5.0f + f6;
        float f13 = f - f12;
        float f14 = f3 - f12;
        this.i.setShader(new LinearGradient(f12, f12, f13, f14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#29FFFFFF"), Shader.TileMode.CLAMP));
        float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.d.reset();
        this.d.addRoundRect(f12, f12, f13, f14, fRoundToInt, fRoundToInt, Path.Direction.CW);
    }
}
