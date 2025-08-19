package com.bytedance.dux.drawable;

import X.C0XNL;
import Y.ARunnableS169S0000000_47;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tool.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes43.dex */
public class DoubleColorBallAnimationViewOld extends View implements IDoubleColorBall {
    public static long s = 32;

    /* renamed from: t, reason: collision with root package name */
    public static final AtomicInteger f7500t = new AtomicInteger(0);
    public static boolean u = false;
    public static final AtomicInteger v = new AtomicInteger(0);
    public int a;
    public int b;
    public Paint c;
    public final PorterDuffXfermode d;
    public float e;
    public boolean f;
    public boolean g;
    public int h;
    public boolean i;
    public long j;
    public int k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f7501m;
    public float n;
    public float o;
    public boolean p;
    public float q;
    public float r;

    @Override // com.bytedance.dux.drawable.IDoubleColorBall
    public final void LIZIZ() {
        this.p = true;
    }

    @Override // com.bytedance.dux.drawable.IDoubleColorBall
    public final boolean isAnimating() {
        return this.i;
    }

    @Override // com.bytedance.dux.drawable.IDoubleColorBall
    public final void startAnimate() {
        LIZ();
        this.i = true;
        this.f = true;
        postInvalidate();
    }

    @Override // com.bytedance.dux.drawable.IDoubleColorBall
    public final void stopAnimate() {
        this.i = false;
        this.g = false;
        this.e = 0.0f;
    }

    public static long getExpDelayTime() {
        AtomicInteger atomicInteger = f7500t;
        if (atomicInteger.get() < 2) {
            DoubleColorBallAnimationView.LIZ(atomicInteger, new ARunnableS169S0000000_47(4));
        }
        return s;
    }

    public static boolean getIsOpenInvalidateDelayExp() {
        AtomicInteger atomicInteger = v;
        if (atomicInteger.get() < 2) {
            DoubleColorBallAnimationView.LIZ(atomicInteger, new ARunnableS169S0000000_47(3));
        }
        return u;
    }

    public final void LIZ() {
        this.j = -1L;
        if (this.k <= 0) {
            setProgressBarInfo(DuxUnitExtensionKt.dp2px(36));
        }
        int iMin = Math.min(getMeasuredHeight(), getMeasuredWidth());
        if (this.k > iMin && iMin > 0) {
            setProgressBarInfo(iMin);
        }
        if (this.c == null) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setDither(true);
            paint.setStyle(Paint.Style.FILL);
            this.c = paint;
        }
        this.g = true;
    }

    public void setCycleBias(int i) {
        this.h = i;
    }

    public static void setExpDelayTime(long j) {
        f7500t.compareAndSet(0, 2);
        s = j;
    }

    public static void setIsOpenInvalidateDelayExp(boolean z) {
        v.compareAndSet(0, 2);
        u = z;
    }

    @Override // com.bytedance.dux.drawable.IDoubleColorBall
    public void setProgress(float f) {
        if (!this.g) {
            LIZ();
        }
        this.e = f;
        this.i = false;
        this.f = false;
        postInvalidate();
    }

    public DoubleColorBallAnimationViewOld(Context context) {
        super(context, null, 0);
        this.d = new PorterDuffXfermode(PorterDuff.Mode.XOR);
        this.f = false;
        this.g = false;
        this.h = 0;
        this.i = false;
        this.j = -1L;
        this.k = -1;
        this.p = false;
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, DoubleColorBallAnimationView.f);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, DoubleColorBallAnimationView.g);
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
                CatcherTrace.reportThrowable(e, "c.b.du.dra12.DoubleColorBallAnimationViewOld", "com_bytedance_dux_drawable_DoubleColorBallAnimationViewOld_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.dux.drawable.IDoubleColorBall
    public void setProgressBarInfo(int i) {
        if (i > 0) {
            this.k = i;
            this.l = i / 2.0f;
            float f = (i >> 1) * 0.32f;
            this.f7501m = f;
            float f2 = (i * 0.16f) + f;
            this.n = f2;
            this.o = i - (f2 * 2.0f);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        int i2;
        long expDelayTime;
        super.onDraw(canvas);
        if ((isAnimating() || !this.f) && this.g) {
            if (this.p) {
                this.q = (getMeasuredWidth() - this.k) / 2.0f;
                this.r = (getMeasuredHeight() - this.k) / 2.0f;
            } else {
                this.q = 0.0f;
                this.r = 0.0f;
            }
            boolean z = false;
            if (this.f) {
                long jNanoTime = System.nanoTime() / 1000000;
                if (this.j < 0) {
                    this.j = jNanoTime;
                }
                float f3 = (jNanoTime - this.j) / 400.0f;
                this.e = f3;
                int i3 = (int) f3;
                if (((this.h + i3) & 1) == 1) {
                    z = true;
                }
                this.e = f3 - i3;
            }
            float f4 = this.e;
            if (f4 < 0.5d) {
                f = f4 * 2.0f * f4;
            } else {
                f = ((f4 * 2.0f) * (2.0f - f4)) - 1.0f;
            }
            float f5 = this.q;
            float f6 = this.r;
            int i4 = this.k;
            int iSaveLayer = canvas.saveLayer(f5, f6, i4 + f5, i4 + f6, this.c, 31);
            float f7 = (this.o * f) + this.n;
            if (f < 0.5d) {
                f2 = f * 2.0f;
            } else {
                f2 = 2.0f - (f * 2.0f);
            }
            float f8 = this.f7501m;
            float f9 = (0.25f * f2 * f8) + f8;
            Paint paint = this.c;
            if (z) {
                i = this.b;
            } else {
                i = this.a;
            }
            paint.setColor(i);
            canvas.drawCircle(this.q + f7, this.l + this.r, f9, this.c);
            float f10 = this.k - f7;
            float f11 = this.f7501m;
            float f12 = f11 - ((f2 * 0.375f) * f11);
            Paint paint2 = this.c;
            if (z) {
                i2 = this.a;
            } else {
                i2 = this.b;
            }
            paint2.setColor(i2);
            this.c.setXfermode(this.d);
            canvas.drawCircle(f10 + this.q, this.l + this.r, f12, this.c);
            this.c.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
            if (getIsOpenInvalidateDelayExp()) {
                expDelayTime = getExpDelayTime();
            } else {
                expDelayTime = 17;
            }
            postInvalidateDelayed(expDelayTime);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iMin = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        if (this.k > iMin && iMin > 0) {
            setProgressBarInfo(iMin);
        }
    }
}
