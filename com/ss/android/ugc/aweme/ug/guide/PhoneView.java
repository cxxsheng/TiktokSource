package com.ss.android.ugc.aweme.ug.guide;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class PhoneView extends View {
    public Paint a;
    public int b;
    public int c;
    public int d;
    public float e;
    public float f;
    public float g;
    public float h;
    public RectF i;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug.gu.PhoneView", "com_ss_android_ugc_aweme_ug_guide_PhoneView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.a.setColor(this.d);
        this.i.set(0.0f, 0.0f, this.e, this.f);
        RectF rectF = this.i;
        float f = this.h;
        canvas.drawRoundRect(rectF, f, f, this.a);
        this.a.setColor(this.b);
        RectF rectF2 = this.i;
        float f2 = this.g;
        rectF2.set(f2 * 4.0f, 14.0f * f2, this.e - (4.0f * f2), this.f - (f2 * 20.0f));
        RectF rectF3 = this.i;
        float f3 = this.h;
        canvas.drawRoundRect(rectF3, f3, f3, this.a);
        this.a.setColor(this.c);
        float f4 = this.g;
        float f5 = 27.0f * f4;
        float f6 = 9.0f * f4;
        RectF rectF4 = this.i;
        float f7 = this.e;
        float f8 = this.f;
        rectF4.set((f7 - f5) / 2.0f, f8 - (((f4 * 20.0f) + f6) / 2.0f), (f7 + f5) / 2.0f, f8 - (((f4 * 20.0f) - f6) / 2.0f));
        float f9 = f6 / 2.0f;
        canvas.drawRoundRect(this.i, f9, f9, this.a);
    }

    public PhoneView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new Paint();
        this.d = Color.argb(191, 255, 255, 255);
        this.b = Color.argb(51, 0, 0, 0);
        this.c = Color.argb(38, 0, 0, 0);
        new Path();
        float fApplyDimension = TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
        this.g = fApplyDimension;
        this.h = fApplyDimension * 3.0f;
        this.i = new RectF();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.e = i;
        this.f = i2;
    }
}
