package com.ss.android.ugc.aweme.dsp.minibar;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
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
public final class PieProgressBar extends View {
    public final Paint a;
    public final Paint b;
    public int c;
    public float d;
    public int e;
    public float f;
    public int g;
    public int h;
    public float i;
    public int j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public RectF f9600m;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = this.k;
        canvas.drawCircle(f, f, this.l, this.a);
        float f2 = (this.j * 360.0f) / this.g;
        RectF rectF = this.f9600m;
        if (rectF == null) {
            return;
        }
        int i = this.h;
        if (i != 0) {
            if (i == 1) {
                canvas.drawArc(rectF, this.i, f2, true, this.b);
                return;
            }
            return;
        }
        canvas.drawArc(rectF, this.i, f2, false, this.b);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.min122.PieProgressBar", "com_ss_android_ugc_aweme_dsp_minibar_PieProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PieProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.a = paint;
        Paint paint2 = new Paint();
        this.b = paint2;
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060da1);
        this.d = 10.0f;
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060ceb);
        this.f = 6.0f;
        this.g = 1000;
        this.i = 270.0f;
        this.j = 45;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0408e1, R.attr.__res_0x7f040a3c, R.attr.__res_0x7f040a3d, R.attr.__res_0x7f040a3e, R.attr.__res_0x7f040a42, R.attr.__res_0x7f040a43, R.attr.__res_0x7f040a45});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.c = typedArrayObtainStyledAttributes.getColor(1, this.c);
        this.d = typedArrayObtainStyledAttributes.getDimension(2, this.d);
        this.e = typedArrayObtainStyledAttributes.getColor(3, this.e);
        this.f = typedArrayObtainStyledAttributes.getDimension(6, this.f);
        this.g = typedArrayObtainStyledAttributes.getInteger(0, this.g);
        this.h = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.i = typedArrayObtainStyledAttributes.getFloat(4, this.i);
        typedArrayObtainStyledAttributes.recycle();
        paint.setStrokeWidth(this.d);
        paint.setColor(this.c);
        paint.setAntiAlias(true);
        int i = this.h;
        if (i != 0) {
            if (i == 1) {
                paint.setStyle(Paint.Style.FILL_AND_STROKE);
            }
        } else {
            paint.setStyle(Paint.Style.STROKE);
        }
        paint2.setStrokeWidth(this.f);
        paint2.setColor(this.e);
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(this.f);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        int i2 = this.h;
        if (i2 != 0) {
            if (i2 == 1) {
                paint2.setStyle(Paint.Style.FILL_AND_STROKE);
                return;
            }
            return;
        }
        paint2.setStyle(Paint.Style.STROKE);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        float f = i / 2.0f;
        this.k = f;
        float f2 = this.d;
        this.l = f - (f2 / 2.0f);
        float f3 = (f - (f2 / 2.0f)) + ((f2 - this.f) / 2);
        float f4 = this.k;
        this.f9600m = new RectF(f4 - f3, f4 - f3, f4 + f3, f4 + f3);
    }
}
