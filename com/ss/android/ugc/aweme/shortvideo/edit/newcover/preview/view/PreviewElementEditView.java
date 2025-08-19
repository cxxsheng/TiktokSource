package com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view;

import X.C0XNL;
import X.C2220761Bp9;
import X.C2220771BpA;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.RectF;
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
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes43.dex */
public final class PreviewElementEditView extends View {
    public boolean a;
    public boolean b;
    public boolean c;
    public float[] d;
    public final float[] e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final C2220761Bp9 j;
    public final C2220771BpA k;
    public final int l;

    public final boolean getCanShowEditRect() {
        return this.c;
    }

    public final float[] getElementBounds() {
        return this.e;
    }

    public final float[] getPreviewCenterPoint() {
        return this.d;
    }

    public final boolean getShouldShowRule() {
        return this.a;
    }

    public final boolean getShowingEditRect() {
        return this.b;
    }

    public final void LIZ() {
        float[] fArr = this.e;
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            fArr[i] = 0.0f;
        }
        this.a = false;
        this.b = false;
        postInvalidate();
    }

    public final float getRectHeight() {
        C2220761Bp9 c2220761Bp9 = this.j;
        return Math.abs(c2220761Bp9.LJIIJ.getElementBounds()[5] - c2220761Bp9.LJIIJ.getElementBounds()[1]);
    }

    public final float getRectWidth() {
        C2220761Bp9 c2220761Bp9 = this.j;
        return Math.abs(c2220761Bp9.LJIIJ.getElementBounds()[4] - c2220761Bp9.LJIIJ.getElementBounds()[0]);
    }

    public final Pair<Float, Float> getCenterCoordinate() {
        C2220761Bp9 c2220761Bp9 = this.j;
        return new Pair<>(Float.valueOf((c2220761Bp9.LJIIJ.getElementBounds()[0] + c2220761Bp9.LJIIJ.getElementBounds()[4]) / 2.0f), Float.valueOf((c2220761Bp9.LJIIJ.getElementBounds()[1] + c2220761Bp9.LJIIJ.getElementBounds()[5]) / 2.0f));
    }

    public final float LIZIZ() {
        float[] fArr = this.e;
        float degrees = (float) Math.toDegrees((float) Math.atan((fArr[5] - fArr[3]) / (fArr[4] - fArr[2])));
        float[] fArr2 = this.e;
        float f = fArr2[5];
        float f2 = fArr2[3];
        if ((f - f2 > 0.0f && fArr2[4] - fArr2[2] < 0.0f) || (f - f2 < 0.0f && fArr2[4] - fArr2[2] < 0.0f)) {
            return degrees + 180.0f;
        }
        if (f - f2 < 0.0f && fArr2[4] - fArr2[2] > 0.0f) {
            return degrees + 360.0f;
        }
        if (!this.h || this.i || degrees != 0.0f) {
            return degrees;
        }
        return 180.0f;
    }

    public final float getEditRectAlpha() {
        C2220761Bp9 c2220761Bp9 = this.j;
        double d = 2;
        float f = 2;
        return (float) Math.atan((((float) Math.sqrt(((float) Math.pow(c2220761Bp9.LJIIJ.getElementBounds()[7] - c2220761Bp9.LJIIJ.getElementBounds()[5], d)) + ((float) Math.pow(c2220761Bp9.LJIIJ.getElementBounds()[6] - c2220761Bp9.LJIIJ.getElementBounds()[4], d)))) + (c2220761Bp9.LIZIZ * f)) / (((float) Math.sqrt(((float) Math.pow(c2220761Bp9.LJIIJ.getElementBounds()[4] - c2220761Bp9.LJIIJ.getElementBounds()[2], d)) + ((float) Math.pow(c2220761Bp9.LJIIJ.getElementBounds()[5] - c2220761Bp9.LJIIJ.getElementBounds()[3], d)))) + (c2220761Bp9.LIZ * f)));
    }

    public final RectF getDeleteRectF() {
        C2220761Bp9 c2220761Bp9 = this.j;
        double d = 2;
        float f = 2;
        float fSqrt = ((float) Math.sqrt(((float) Math.pow(c2220761Bp9.LJIIJ.getElementBounds()[4] - c2220761Bp9.LJIIJ.getElementBounds()[2], d)) + ((float) Math.pow(c2220761Bp9.LJIIJ.getElementBounds()[5] - c2220761Bp9.LJIIJ.getElementBounds()[3], d)))) + (c2220761Bp9.LIZ * f);
        float fSqrt2 = ((float) Math.sqrt(((float) Math.pow(c2220761Bp9.LJIIJ.getElementBounds()[7] - c2220761Bp9.LJIIJ.getElementBounds()[5], d)) + ((float) Math.pow(c2220761Bp9.LJIIJ.getElementBounds()[6] - c2220761Bp9.LJIIJ.getElementBounds()[4], d)))) + (c2220761Bp9.LIZIZ * f);
        float f2 = (-fSqrt) / f;
        float f3 = (-fSqrt2) / f;
        double d2 = (c2220761Bp9.LJIIIZ * 3.141592653589793d) / 180.0f;
        double d3 = f2;
        double d4 = f3;
        float fCos = (float) ((Math.cos(d2) * d3) - (Math.sin(d2) * d4));
        float fSin = (float) ((d3 * Math.sin(d2)) + (d4 * Math.cos(d2)));
        float f4 = fCos + ((c2220761Bp9.LJIIJ.getElementBounds()[2] + c2220761Bp9.LJIIJ.getElementBounds()[6]) / 2.0f);
        float f5 = fSin + ((c2220761Bp9.LJIIJ.getElementBounds()[1] + c2220761Bp9.LJIIJ.getElementBounds()[5]) / 2.0f);
        float f6 = 20;
        return new RectF(f4 - TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), f5 - TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), f4 + TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), f5 + TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final RectF getRotateRectF() {
        C2220761Bp9 c2220761Bp9 = this.j;
        double d = 2;
        float f = 2;
        float fSqrt = (((float) Math.sqrt(((float) Math.pow(c2220761Bp9.LJIIJ.getElementBounds()[4] - c2220761Bp9.LJIIJ.getElementBounds()[2], d)) + ((float) Math.pow(c2220761Bp9.LJIIJ.getElementBounds()[5] - c2220761Bp9.LJIIJ.getElementBounds()[3], d)))) + (c2220761Bp9.LIZ * f)) / f;
        float fSqrt2 = (((float) Math.sqrt(((float) Math.pow(c2220761Bp9.LJIIJ.getElementBounds()[7] - c2220761Bp9.LJIIJ.getElementBounds()[5], d)) + ((float) Math.pow(c2220761Bp9.LJIIJ.getElementBounds()[6] - c2220761Bp9.LJIIJ.getElementBounds()[4], d)))) + (c2220761Bp9.LIZIZ * f)) / f;
        double d2 = (c2220761Bp9.LJIIIZ * 3.141592653589793d) / 180.0f;
        double d3 = fSqrt;
        double d4 = fSqrt2;
        float fCos = (float) ((Math.cos(d2) * d3) - (Math.sin(d2) * d4));
        float fSin = (float) ((d3 * Math.sin(d2)) + (d4 * Math.cos(d2)));
        float f2 = fCos + ((c2220761Bp9.LJIIJ.getElementBounds()[2] + c2220761Bp9.LJIIJ.getElementBounds()[6]) / 2.0f);
        float f3 = fSin + ((c2220761Bp9.LJIIJ.getElementBounds()[1] + c2220761Bp9.LJIIJ.getElementBounds()[5]) / 2.0f);
        float f4 = 20;
        return new RectF(f2 - TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), f3 - TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), f2 + TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), f3 + TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void setAuto180(boolean z) {
        this.i = z;
    }

    public final void setAutoRotation(boolean z) {
        this.h = z;
    }

    public final void setCanShowEditRect(boolean z) {
        this.c = z;
    }

    public final void setCloseX(boolean z) {
        this.f = z;
    }

    public final void setCloseY(boolean z) {
        this.g = z;
    }

    public final void setShouldShowRule(boolean z) {
        this.a = z;
    }

    public final void setShowingEditRect(boolean z) {
        this.b = z;
    }

    public final void setPreviewCenterPoint(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<set-?>");
        this.d = fArr;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.pre2.v.PreviewElementEditView", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_preview_view_PreviewElementEditView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.c) {
            C2220761Bp9 c2220761Bp9 = this.j;
            c2220761Bp9.getClass();
            if (c2220761Bp9.LJIIJ.getElementBounds().length == 8) {
                float[] elementBounds = c2220761Bp9.LJIIJ.getElementBounds();
                int length = elementBounds.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    if (Float.compare(elementBounds[i], 0.0f) != 0) {
                        c2220761Bp9.LJIIJ.setShowingEditRect(true);
                        canvas.save();
                        canvas.translate((c2220761Bp9.LJIIJ.getElementBounds()[2] + c2220761Bp9.LJIIJ.getElementBounds()[6]) / 2.0f, (c2220761Bp9.LJIIJ.getElementBounds()[1] + c2220761Bp9.LJIIJ.getElementBounds()[5]) / 2.0f);
                        float fLIZIZ = c2220761Bp9.LJIIJ.LIZIZ();
                        c2220761Bp9.LJIIIZ = fLIZIZ;
                        canvas.rotate(fLIZIZ);
                        double d = 2;
                        float f = 2;
                        float fSqrt = ((float) Math.sqrt(((float) Math.pow(c2220761Bp9.LJIIJ.getElementBounds()[4] - c2220761Bp9.LJIIJ.getElementBounds()[2], d)) + ((float) Math.pow(c2220761Bp9.LJIIJ.getElementBounds()[5] - c2220761Bp9.LJIIJ.getElementBounds()[3], d)))) + (c2220761Bp9.LIZ * f);
                        float fSqrt2 = ((float) Math.sqrt(((float) Math.pow(c2220761Bp9.LJIIJ.getElementBounds()[7] - c2220761Bp9.LJIIJ.getElementBounds()[5], d)) + ((float) Math.pow(c2220761Bp9.LJIIJ.getElementBounds()[6] - c2220761Bp9.LJIIJ.getElementBounds()[4], d)))) + (c2220761Bp9.LIZIZ * f);
                        float f2 = (-fSqrt) / 2.0f;
                        float f3 = (-fSqrt2) / 2.0f;
                        float f4 = fSqrt / 2.0f;
                        float f5 = fSqrt2 / 2.0f;
                        c2220761Bp9.LJFF.set(f2, f3, f4, f5);
                        canvas.drawRect(c2220761Bp9.LJFF, c2220761Bp9.LIZLLL);
                        float f6 = c2220761Bp9.LIZJ * f;
                        float f7 = fSqrt + f6;
                        float f8 = fSqrt2 + f6;
                        c2220761Bp9.LJI.set((-f7) / 2.0f, (-f8) / 2.0f, f7 / 2.0f, f8 / 2.0f);
                        canvas.drawRect(c2220761Bp9.LJI, c2220761Bp9.LJ);
                        float f9 = 10;
                        c2220761Bp9.LJII.set(f2 - TypedValue.applyDimension(1, f9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), f3 - TypedValue.applyDimension(1, f9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), f2 + TypedValue.applyDimension(1, f9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), f3 + TypedValue.applyDimension(1, f9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        canvas.drawBitmap(BitmapFactory.decodeResource(c2220761Bp9.LJIIJ.getResources(), R.drawable.__res_0x7f0832e8), (Rect) null, c2220761Bp9.LJII, (Paint) null);
                        c2220761Bp9.LJIIIIZZ.set(f4 - TypedValue.applyDimension(1, f9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), f5 - TypedValue.applyDimension(1, f9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), f4 + TypedValue.applyDimension(1, f9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), f5 + TypedValue.applyDimension(1, f9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        canvas.drawBitmap(BitmapFactory.decodeResource(c2220761Bp9.LJIIJ.getResources(), R.drawable.__res_0x7f0832e9), (Rect) null, c2220761Bp9.LJIIIIZZ, (Paint) null);
                        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
                        canvas.restore();
                        break;
                    }
                    i++;
                }
            }
        }
        C2220771BpA c2220771BpA = this.k;
        c2220771BpA.getClass();
        if (c2220771BpA.LIZIZ.getShouldShowRule()) {
            canvas.save();
            float width = c2220771BpA.LIZIZ.getWidth();
            float height = c2220771BpA.LIZIZ.getHeight();
            float f10 = 2;
            float f11 = (c2220771BpA.LIZIZ.getElementBounds()[0] + c2220771BpA.LIZIZ.getElementBounds()[4]) / f10;
            float f12 = (c2220771BpA.LIZIZ.getElementBounds()[1] + c2220771BpA.LIZIZ.getElementBounds()[5]) / f10;
            float f13 = c2220771BpA.LIZIZ.getPreviewCenterPoint()[0];
            float f14 = c2220771BpA.LIZIZ.getPreviewCenterPoint()[1];
            if (Math.abs(f13 - f11) < c2220771BpA.LIZIZ.l) {
                canvas.drawLine(f13, 0.0f, f13, height, c2220771BpA.LIZ);
            }
            if (Math.abs(f14 - f12) < c2220771BpA.LIZIZ.l) {
                canvas.drawLine(0.0f, f14, width, f14, c2220771BpA.LIZ);
            }
            canvas.restore();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewElementEditView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = true;
        this.d = new float[2];
        this.e = new float[8];
        this.j = new C2220761Bp9(this);
        this.k = new C2220771BpA(this);
        this.l = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
