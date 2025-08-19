package com.ss.android.ugc.tools.view.widget;

import X.C0XNL;
import X.C2314321Fbf;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes8.dex */
public class DoubleColorBallAnimationView extends View {
    public int a;
    public int b;
    public Paint c;
    public final PorterDuffXfermode d;
    public boolean e;
    public long f;
    public int g;
    public float h;
    public float i;
    public float j;
    public float k;

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 0) {
            LIZIZ();
        }
    }

    public final void LIZIZ() {
        this.f = -1L;
        if (this.g <= 0) {
            setProgressBarInfo(getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070ac2));
        }
        int iMin = Math.min(getMeasuredHeight(), getMeasuredWidth());
        if (this.g > iMin && iMin > 0) {
            setProgressBarInfo(iMin);
        }
        if (this.c == null) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setDither(true);
            paint.setStyle(Paint.Style.FILL);
            this.c = paint;
        }
        this.e = true;
        postInvalidate();
    }

    public DoubleColorBallAnimationView(Context context) {
        this(context, null);
        LIZ(context);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            LIZIZ();
        } else {
            this.e = false;
        }
    }

    public final void LIZ(Context context) {
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061b83);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061b84);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.DoubleColorBallAnimationView", "com_ss_android_ugc_tools_view_widget_DoubleColorBallAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setProgressBarInfo(int i) {
        if (i > 0) {
            this.g = i;
            this.h = i / 2.0f;
            float f = (i >> 1) * 0.32f;
            this.i = f;
            float f2 = (i * 0.16f) + f;
            this.j = f2;
            this.k = i - (f2 * 2.0f);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        int i2;
        super.onDraw(canvas);
        if (!this.e) {
            return;
        }
        long jNanoTime = System.nanoTime() / 1000000;
        if (this.f < 0) {
            this.f = jNanoTime;
        }
        float f3 = (jNanoTime - this.f) / 400.0f;
        int i3 = (int) f3;
        boolean z = true;
        if ((i3 & 1) != 1) {
            z = false;
        }
        float f4 = f3 - i3;
        if (f4 < 0.5d) {
            f = f4 * 2.0f * f4;
        } else {
            f = ((f4 * 2.0f) * (2.0f - f4)) - 1.0f;
        }
        int i4 = this.g;
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, i4, i4, this.c, 31);
        float f5 = (this.k * f) + this.j;
        if (f < 0.5d) {
            f2 = f * 2.0f;
        } else {
            f2 = 2.0f - (f * 2.0f);
        }
        float f6 = this.i;
        float f7 = (0.25f * f2 * f6) + f6;
        Paint paint = this.c;
        if (z) {
            i = this.b;
        } else {
            i = this.a;
        }
        paint.setColor(i);
        canvas.drawCircle(f5, this.h, f7, this.c);
        float f8 = this.g - f5;
        float f9 = this.i;
        float f10 = f9 - ((f2 * 0.375f) * f9);
        Paint paint2 = this.c;
        if (z) {
            i2 = this.a;
        } else {
            i2 = this.b;
        }
        paint2.setColor(i2);
        this.c.setXfermode(this.d);
        canvas.drawCircle(f8, this.h, f10, this.c);
        this.c.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
        C2314321Fbf c2314321Fbf = C2314321Fbf.LIZIZ;
        if (c2314321Fbf.LIZ() > 0) {
            postInvalidateDelayed(c2314321Fbf.LIZ());
        } else {
            postInvalidateDelayed(17L);
        }
    }

    public DoubleColorBallAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        LIZ(context);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iMin = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        if (this.g > iMin && iMin > 0) {
            setProgressBarInfo(iMin);
        }
    }

    public DoubleColorBallAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new PorterDuffXfermode(PorterDuff.Mode.DARKEN);
        this.e = false;
        this.f = -1L;
        this.g = -1;
        LIZ(context);
    }
}
