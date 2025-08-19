package com.ss.android.ugc.aweme.feed.autoenter;

import X.C0XNL;
import X.InterfaceC837490WmW;
import X.RunnableC837470WmU;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.autoenter.AutoEnterProgressBar;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class AutoEnterProgressBar extends View {
    public static final /* synthetic */ int v = 0;
    public final Path a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public float e;
    public float f;
    public int g;
    public int h;
    public int i;
    public long j;
    public final float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final long f9797m;
    public boolean n;
    public final TransmitHandler o;
    public InterfaceC837490WmW p;
    public final int q;
    public final int r;
    public final Paint s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9798t;
    public final RunnableC837470WmU u;

    public final float getMaxCount() {
        return this.e;
    }

    public final void LIZ() {
        this.n = false;
        QmiHandler.removeCallbacks2(this.o, this.u);
        this.j = 0L;
        setCurrentCount(0.0f);
        this.p = null;
    }

    public final void setMaxCount(float f) {
        this.e = f;
    }

    public final void setLiveProgressListener(InterfaceC837490WmW liveProgressListener) {
        Intrinsics.checkNotNullParameter(liveProgressListener, "liveProgressListener");
        this.p = liveProgressListener;
    }

    public final void setCurrentCount(float f) {
        float f2 = this.e;
        if (f > f2) {
            f = f2;
        }
        this.f = f;
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.autoenter.AutoEnterProgressBar", "com_ss_android_ugc_aweme_feed_autoenter_AutoEnterProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.f9798t) {
            return;
        }
        RectF rectF = this.b;
        float f = this.k;
        float f2 = this.g;
        float f3 = this.l;
        rectF.set(f, f, f2 - f3, this.h - f3);
        float f4 = this.g / 2;
        this.a.reset();
        this.a.addRoundRect(this.b, f4, f4, Path.Direction.CCW);
        this.s.setColor(this.r);
        this.s.setStyle(Paint.Style.STROKE);
        this.s.setStrokeWidth(UIUtils.dip2Px(getContext(), 1.0f));
        canvas.drawPath(this.a, this.s);
        canvas.save();
        canvas.clipPath(this.a);
        float f5 = this.f / this.e;
        RectF rectF2 = this.c;
        float f6 = this.k;
        rectF2.set(f6, f6, this.g * f5, this.h);
        this.s.setColor(this.r);
        this.s.setStyle(Paint.Style.FILL);
        canvas.drawRect(this.c, this.s);
        canvas.restore();
        canvas.save();
        this.d.set(0.0f, 0.0f, this.c.right, this.h);
        canvas.clipRect(this.d);
        this.s.setColor(this.q);
        this.s.setStyle(Paint.Style.STROKE);
        this.s.setStrokeWidth(UIUtils.dip2Px(getContext(), 1.0f));
        canvas.drawPath(this.a, this.s);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.g = getMeasuredWidth();
        this.h = getMeasuredHeight();
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0WmU] */
    public AutoEnterProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Path();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = 100.0f;
        this.k = 1.0f;
        this.l = 1.0f;
        this.f9797m = 50L;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AutoEnterProgressBar_<init>_mHandler");
        this.o = transmitHandler;
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4DFFFFFF");
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.s = paint;
        this.f9798t = true;
        this.u = new Runnable() { // from class: X.0WmU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC837490WmW interfaceC837490WmW;
                AutoEnterProgressBar autoEnterProgressBar = this.a;
                if (!autoEnterProgressBar.n) {
                    return;
                }
                if (autoEnterProgressBar.j == 0 && (interfaceC837490WmW = autoEnterProgressBar.p) != null) {
                    interfaceC837490WmW.onStart();
                }
                AutoEnterProgressBar autoEnterProgressBar2 = this.a;
                long j = autoEnterProgressBar2.j;
                int i = autoEnterProgressBar2.i;
                if (j > i) {
                    InterfaceC837490WmW interfaceC837490WmW2 = autoEnterProgressBar2.p;
                    if (interfaceC837490WmW2 != null) {
                        interfaceC837490WmW2.onEnd();
                        return;
                    }
                    return;
                }
                autoEnterProgressBar2.setCurrentCount((j / i) * autoEnterProgressBar2.getMaxCount());
                AutoEnterProgressBar autoEnterProgressBar3 = this.a;
                long j2 = autoEnterProgressBar3.j;
                long j3 = autoEnterProgressBar3.f9797m;
                autoEnterProgressBar3.j = j2 + j3;
                autoEnterProgressBar3.o.postDelayed(this, j3);
            }
        };
    }
}
