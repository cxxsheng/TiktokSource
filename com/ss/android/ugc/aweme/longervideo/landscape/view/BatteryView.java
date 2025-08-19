package com.ss.android.ugc.aweme.longervideo.landscape.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes30.dex */
public final class BatteryView extends View {
    public static final float q = (float) Math.sqrt(2.0f);
    public float a;
    public float b;
    public boolean c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public float j;
    public float k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public float f11112m;
    public final Lazy n;
    public float o;
    public float p;

    private final RectF getBorderRectF() {
        return (RectF) this.i.getValue();
    }

    private final RectF getCapRectF() {
        return (RectF) this.l.getValue();
    }

    private final Bitmap getChargingBitmap() {
        return (Bitmap) this.g.getValue();
    }

    private final Matrix getChargingMatrix() {
        return (Matrix) this.h.getValue();
    }

    private final Paint getContentPaint() {
        return (Paint) this.f.getValue();
    }

    private final RectF getContentRectF() {
        return (RectF) this.n.getValue();
    }

    public final Paint getBorderPaint() {
        return (Paint) this.d.getValue();
    }

    public final Paint getCapPaint() {
        return (Paint) this.e.getValue();
    }

    public final void LIZ() {
        int i;
        getBorderPaint().setStrokeWidth(TypedValue.applyDimension(1, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a);
        Paint contentPaint = getContentPaint();
        if (this.c) {
            i = -16711936;
        } else {
            i = -1;
        }
        contentPaint.setColor(i);
        contentPaint.setAlpha(255);
        Matrix chargingMatrix = getChargingMatrix();
        float f = 12;
        float fApplyDimension = (TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a) - (TypedValue.applyDimension(1, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a);
        int height = getChargingBitmap().getHeight();
        float f2 = 20;
        float f3 = 2;
        chargingMatrix.setTranslate(((TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a) / f3) - (TypedValue.applyDimension(1, 3.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a), TypedValue.applyDimension(1, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a);
        float f4 = fApplyDimension / height;
        chargingMatrix.preScale(f4, f4);
        float fApplyDimension2 = (TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a) - (TypedValue.applyDimension(1, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a);
        float fApplyDimension3 = (TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a) - (TypedValue.applyDimension(1, 3.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a);
        float fApplyDimension4 = TypedValue.applyDimension(1, 0.77f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a;
        float fApplyDimension5 = TypedValue.applyDimension(1, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a;
        float f5 = fApplyDimension4 + fApplyDimension3;
        getBorderRectF().set((getBorderPaint().getStrokeWidth() / f3) + fApplyDimension4, (getBorderPaint().getStrokeWidth() / f3) + fApplyDimension5, f5 - (getBorderPaint().getStrokeWidth() / f3), (fApplyDimension5 + fApplyDimension2) - (getBorderPaint().getStrokeWidth() / f3));
        float fApplyDimension6 = TypedValue.applyDimension(1, 2.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a;
        float f6 = q;
        this.j = fApplyDimension6 / f6;
        this.k = (TypedValue.applyDimension(1, 2.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a) / f6;
        float fApplyDimension7 = (TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a) + f5;
        float fApplyDimension8 = TypedValue.applyDimension(1, 0.96f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a;
        float fApplyDimension9 = TypedValue.applyDimension(1, 2.89f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a;
        float fApplyDimension10 = ((TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a) / f3) - (fApplyDimension9 / f3);
        this.f11112m = (((float) Math.atan((r1 / TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / this.a)) * 180) / 3.1415927f;
        getCapRectF().set((f5 - (TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a)) - fApplyDimension8, fApplyDimension10, fApplyDimension7 + fApplyDimension8, fApplyDimension9 + fApplyDimension10);
        float fApplyDimension11 = TypedValue.applyDimension(1, 2.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a;
        float fApplyDimension12 = TypedValue.applyDimension(1, 2.27f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a;
        getContentRectF().set(fApplyDimension12, fApplyDimension11, (((TypedValue.applyDimension(1, 17.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a) - (TypedValue.applyDimension(1, 3.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a)) * this.b) + fApplyDimension12, (fApplyDimension2 - (TypedValue.applyDimension(1, 3.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a)) + fApplyDimension11);
        this.o = (TypedValue.applyDimension(1, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a) / f6;
        this.p = (TypedValue.applyDimension(1, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * this.a) / f6;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.v.BatteryView", "com_ss_android_ugc_aweme_longervideo_landscape_view_BatteryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawRoundRect(getBorderRectF(), this.j, this.k, getBorderPaint());
        RectF capRectF = getCapRectF();
        float f = this.f11112m;
        canvas.drawArc(capRectF, -f, f * 2, false, getCapPaint());
        canvas.drawRoundRect(getContentRectF(), this.o, this.p, getContentPaint());
        if (this.c) {
            canvas.drawBitmap(getChargingBitmap(), getChargingMatrix(), null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatteryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 1.0f;
        this.b = 1.0f;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(698));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 265));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 267));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 266));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(169));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(167));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(168));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(170));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 1073741824) {
                iRoundToInt = size;
            }
        } else {
            iRoundToInt = Math.min(size, iRoundToInt);
        }
        float f = 12;
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 1073741824) {
                iRoundToInt2 = size2;
            }
        } else {
            iRoundToInt2 = Math.min(size2, iRoundToInt2);
        }
        float f2 = iRoundToInt;
        float f3 = iRoundToInt2;
        if (f2 / 20.0f < f3 / f) {
            this.a = f2 / TypedValue.applyDimension(1, 20.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            setMeasuredDimension(iRoundToInt, MathKt__MathJVMKt.roundToInt(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * this.a));
        } else {
            this.a = f3 / TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            setMeasuredDimension(MathKt__MathJVMKt.roundToInt(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * this.a), iRoundToInt2);
        }
        LIZ();
    }
}
