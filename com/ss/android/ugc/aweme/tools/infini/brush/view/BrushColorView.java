package com.ss.android.ugc.aweme.tools.infini.brush.view;

import X.C0SOF;
import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BrushColorView extends View {
    public Paint a;
    public Paint b;
    public int c;
    public int d;
    public int e;
    public final int[] f;
    public final float[] g;
    public SweepGradient h;

    public final void setNewStyle(boolean z) {
    }

    public final void setSelect(boolean z) {
    }

    public final int getColor() {
        return this.e;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.bru.v.BrushColorView", "com_ss_android_ugc_aweme_tools_infini_brush_view_BrushColorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int width = getWidth() / 2;
        if (this.h == null) {
            float f = width;
            this.h = new SweepGradient(f, f, this.f, this.g);
        }
        Paint paint = this.b;
        Intrinsics.checkNotNull(paint);
        paint.setShader(this.h);
        Paint paint2 = this.b;
        Intrinsics.checkNotNull(paint2);
        paint2.setAlpha(255);
        Paint paint3 = this.b;
        Intrinsics.checkNotNull(paint3);
        paint3.setStrokeWidth(this.d);
        float f2 = width;
        float f3 = width - (this.c * 2);
        Paint paint4 = this.b;
        Intrinsics.checkNotNull(paint4);
        canvas.drawCircle(f2, f2, f3, paint4);
        float f4 = (width - this.d) - (this.c * 2);
        Paint paint5 = this.a;
        Intrinsics.checkNotNull(paint5);
        canvas.drawCircle(f2, f2, f4, paint5);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.getDefaultSize(getSuggestedMinimumWidth(), i), View.getDefaultSize(getSuggestedMinimumHeight(), i2));
    }

    public BrushColorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int iLIZ = C0SOF.LIZ(3);
        this.c = 6;
        this.d = 6;
        this.e = -1;
        this.f = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF0000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#D11865"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1A75B7"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0EB934"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFE600"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF0000")};
        this.g = new float[]{-0.16f, 0.0f, 0.166f, 0.33f, 0.5f, 0.66f};
        this.c = (int) UIUtils.dip2Px(1.0f);
        this.d = (int) UIUtils.dip2Px(3.0f);
        Paint paint = new Paint();
        this.b = paint;
        Intrinsics.checkNotNull(paint);
        paint.setAntiAlias(true);
        Paint paint2 = this.b;
        Intrinsics.checkNotNull(paint2);
        paint2.setStyle(Paint.Style.STROKE);
        Paint paint3 = this.b;
        Intrinsics.checkNotNull(paint3);
        float f = iLIZ;
        paint3.setStrokeWidth(f);
        Paint paint4 = new Paint();
        this.a = paint4;
        Intrinsics.checkNotNull(paint4);
        paint4.setColor(this.e);
        Paint paint5 = this.a;
        Intrinsics.checkNotNull(paint5);
        paint5.setAntiAlias(true);
        Paint paint6 = this.a;
        Intrinsics.checkNotNull(paint6);
        paint6.setStyle(Paint.Style.FILL);
        Paint paint7 = this.a;
        Intrinsics.checkNotNull(paint7);
        paint7.setStrokeWidth(f);
    }
}
