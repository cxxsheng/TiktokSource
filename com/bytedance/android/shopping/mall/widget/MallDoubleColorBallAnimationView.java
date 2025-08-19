package com.bytedance.android.shopping.mall.widget;

import X.C0XNL;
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
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MallDoubleColorBallAnimationView extends View {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final long f;
    public int g;
    public int h;
    public Paint i;
    public final PorterDuffXfermode j;
    public float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7192m;
    public int n;
    public boolean o;
    public long p;
    public int q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f7193t;
    public float u;
    public final Lazy v;

    private final long getMExpDelay() {
        return ((Number) this.v.getValue()).longValue();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o = false;
        this.f7192m = false;
        this.k = 0.0f;
    }

    public final void LIZ() {
        this.p = -1L;
        if (this.q <= 0) {
            setProgressBarInfo(getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a38));
        }
        int iMin = Math.min(getMeasuredHeight(), getMeasuredWidth());
        if (this.q > iMin && iMin > 0) {
            setProgressBarInfo(iMin);
        }
        if (this.i == null) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setDither(true);
            paint.setStyle(Paint.Style.FILL);
            this.i = paint;
        }
        this.f7192m = true;
    }

    public final void setCycleBias(int i) {
        this.n = i;
    }

    public final void setProgress(float f) {
        if (!this.f7192m) {
            LIZ();
        }
        this.k = f;
        this.o = false;
        this.l = false;
        postInvalidate();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            LIZ();
            this.o = true;
            this.l = true;
            postInvalidate();
            return;
        }
        this.o = false;
        this.f7192m = false;
        this.k = 0.0f;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.w.MallDoubleColorBallAnimationView", "com_bytedance_android_shopping_mall_widget_MallDoubleColorBallAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setProgressBarInfo(int i) {
        if (i > 0) {
            this.q = i;
            this.r = i / 2.0f;
            float f = (i >> 1) * this.d;
            this.s = f;
            float f2 = (this.c * i) + f;
            this.f7193t = f2;
            this.u = i - (f2 * 2);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if ((this.o || !this.l) && this.f7192m) {
            boolean z = false;
            if (this.l) {
                long jNanoTime = System.nanoTime() / 1000000;
                if (this.p < 0) {
                    this.p = jNanoTime;
                }
                float f3 = (jNanoTime - this.p) / this.e;
                this.k = f3;
                int i3 = (int) f3;
                if (((this.n + i3) & 1) == 1) {
                    z = true;
                }
                this.k = f3 - i3;
            }
            float f4 = this.k;
            if (f4 < 0.5d) {
                f = 2 * f4 * f4;
            } else {
                float f5 = 2;
                f = ((f5 * f4) * (f5 - f4)) - 1;
            }
            int i4 = this.q;
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, i4, i4, this.i, 31);
            float f6 = (this.u * f) + this.f7193t;
            if (f < 0.5d) {
                f2 = f * 2.0f;
            } else {
                float f7 = 2;
                f2 = f7 - (f * f7);
            }
            float f8 = this.a * f2;
            float f9 = this.s;
            float f10 = (f8 * f9) + f9;
            Paint paint = this.i;
            Intrinsics.checkNotNull(paint);
            if (z) {
                i = this.h;
            } else {
                i = this.g;
            }
            paint.setColor(i);
            float f11 = this.r;
            Paint paint2 = this.i;
            Intrinsics.checkNotNull(paint2);
            canvas.drawCircle(f6, f11, f10, paint2);
            float f12 = this.q - f6;
            float f13 = this.s;
            float f14 = f13 - ((f2 * this.b) * f13);
            Paint paint3 = this.i;
            Intrinsics.checkNotNull(paint3);
            if (z) {
                i2 = this.g;
            } else {
                i2 = this.h;
            }
            paint3.setColor(i2);
            Paint paint4 = this.i;
            Intrinsics.checkNotNull(paint4);
            paint4.setXfermode(this.j);
            float f15 = this.r;
            Paint paint5 = this.i;
            Intrinsics.checkNotNull(paint5);
            canvas.drawCircle(f12, f15, f14, paint5);
            Paint paint6 = this.i;
            Intrinsics.checkNotNull(paint6);
            paint6.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
            if (getMExpDelay() > 0) {
                postInvalidateDelayed(getMExpDelay());
            } else {
                postInvalidateDelayed(this.f);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iMin = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        if (this.q > iMin && iMin > 0) {
            setProgressBarInfo(iMin);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MallDoubleColorBallAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 0.25f;
        this.b = 0.375f;
        this.c = 0.16f;
        this.d = 0.32f;
        this.e = 400.0f;
        this.f = 17L;
        this.j = new PorterDuffXfermode(PorterDuff.Mode.XOR);
        this.p = -1L;
        this.q = -1;
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(374));
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619ee);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619ef);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619ee);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619ef);
    }
}
