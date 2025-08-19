package com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.phoneinfo.battery;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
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
    public float f7625m;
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
        getBorderPaint().setStrokeWidth(DuxUnitExtensionKt.dp2px(1.0f) * this.a);
        Paint contentPaint = getContentPaint();
        if (this.c) {
            i = -16711936;
        } else {
            i = -1;
        }
        contentPaint.setColor(i);
        contentPaint.setAlpha(255);
        Matrix chargingMatrix = getChargingMatrix();
        float fDp2px = (DuxUnitExtensionKt.dp2px(12) * this.a) - (DuxUnitExtensionKt.dp2px(2.0f) * this.a);
        int height = getChargingBitmap().getHeight();
        float f = 2;
        chargingMatrix.setTranslate(((DuxUnitExtensionKt.dp2px(20) * this.a) / f) - (DuxUnitExtensionKt.dp2px(3.0f) * this.a), DuxUnitExtensionKt.dp2px(1.0f) * this.a);
        float f2 = fDp2px / height;
        chargingMatrix.preScale(f2, f2);
        float fDp2px2 = (DuxUnitExtensionKt.dp2px(12) * this.a) - (DuxUnitExtensionKt.dp2px(2.0f) * this.a);
        float fDp2px3 = (DuxUnitExtensionKt.dp2px(20) * this.a) - (DuxUnitExtensionKt.dp2px(3.0f) * this.a);
        float fDp2px4 = DuxUnitExtensionKt.dp2px(0.77f) * this.a;
        float fDp2px5 = DuxUnitExtensionKt.dp2px(1.0f) * this.a;
        float f3 = fDp2px4 + fDp2px3;
        getBorderRectF().set((getBorderPaint().getStrokeWidth() / f) + fDp2px4, (getBorderPaint().getStrokeWidth() / f) + fDp2px5, f3 - (getBorderPaint().getStrokeWidth() / f), (fDp2px5 + fDp2px2) - (getBorderPaint().getStrokeWidth() / f));
        float fDp2px6 = DuxUnitExtensionKt.dp2px(2.5f) * this.a;
        float f4 = q;
        this.j = fDp2px6 / f4;
        this.k = (DuxUnitExtensionKt.dp2px(2.5f) * this.a) / f4;
        float fDp2px7 = (DuxUnitExtensionKt.dp2px(0.5f) * this.a) + f3;
        float fDp2px8 = DuxUnitExtensionKt.dp2px(0.96f) * this.a;
        float fDp2px9 = DuxUnitExtensionKt.dp2px(2.89f) * this.a;
        float fDp2px10 = ((DuxUnitExtensionKt.dp2px(12.0f) * this.a) / f) - (fDp2px9 / f);
        this.f7625m = (((float) Math.atan((r1 / DuxUnitExtensionKt.dp2px(0.5f)) / this.a)) * 180) / 3.1415927f;
        getCapRectF().set((f3 - (DuxUnitExtensionKt.dp2px(0.5f) * this.a)) - fDp2px8, fDp2px10, fDp2px7 + fDp2px8, fDp2px9 + fDp2px10);
        float fDp2px11 = DuxUnitExtensionKt.dp2px(2.5f) * this.a;
        float fDp2px12 = DuxUnitExtensionKt.dp2px(2.27f) * this.a;
        getContentRectF().set(fDp2px12, fDp2px11, (((DuxUnitExtensionKt.dp2px(17.0f) * this.a) - (DuxUnitExtensionKt.dp2px(3.0f) * this.a)) * this.b) + fDp2px12, (fDp2px2 - (DuxUnitExtensionKt.dp2px(3.0f) * this.a)) + fDp2px11);
        this.o = (DuxUnitExtensionKt.dp2px(1.0f) * this.a) / f4;
        this.p = (DuxUnitExtensionKt.dp2px(1.0f) * this.a) / f4;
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.cou6.vi.top2.phoneinfo.bat13.BatteryView", "com_bytedance_ies_ugc_aweme_classroom_course_video_topbar_phoneinfo_battery_BatteryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        float f = this.f7625m;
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
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(110));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 187));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 189));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 188));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(61));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(59));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(60));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(62));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iDp2px = DuxUnitExtensionKt.dp2px(20);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 1073741824) {
                iDp2px = size;
            }
        } else {
            iDp2px = Math.min(size, iDp2px);
        }
        int iDp2px2 = DuxUnitExtensionKt.dp2px(12);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 1073741824) {
                iDp2px2 = size2;
            }
        } else {
            iDp2px2 = Math.min(size2, iDp2px2);
        }
        float f = iDp2px;
        float f2 = iDp2px2;
        if (f / 20.0f < f2 / 12) {
            this.a = f / DuxUnitExtensionKt.dp2px(20.0f);
            setMeasuredDimension(iDp2px, MathKt__MathJVMKt.roundToInt(DuxUnitExtensionKt.dp2px(12) * this.a));
        } else {
            this.a = f2 / DuxUnitExtensionKt.dp2px(12.0f);
            setMeasuredDimension(MathKt__MathJVMKt.roundToInt(DuxUnitExtensionKt.dp2px(20) * this.a), iDp2px2);
        }
        LIZ();
    }
}
