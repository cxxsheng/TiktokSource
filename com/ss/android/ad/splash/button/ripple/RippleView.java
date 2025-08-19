package com.ss.android.ad.splash.button.ripple;

import X.C0X7D;
import X.C0XNL;
import X.C2145608Lz;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class RippleView extends View implements Animatable {
    public final float a;
    public final float b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public float f;
    public float g;
    public int h;
    public final Lazy i;
    public final Paint j;

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        start();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stop();
    }

    private final ValueAnimator getMRippleAnimator() {
        return (ValueAnimator) this.i.getValue();
    }

    private final List<C2145608Lz> getMRippleDataList() {
        return (List) this.e.getValue();
    }

    public final List<Integer> getMRippleAlphaStageList() {
        return (List) this.d.getValue();
    }

    public final List<Float> getMRippleStrokeStageList() {
        return (List) this.c.getValue();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return getMRippleAnimator().isRunning();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (!getMRippleAnimator().isStarted()) {
            getMRippleAnimator().start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (getMRippleAnimator().isRunning()) {
            getMRippleAnimator().cancel();
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.but.ripple.RippleView", "com_ss_android_ad_splash_button_ripple_RippleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public RippleView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        this.a = C0X7D.LIZIZ(165.0f - (2.0f / 2), this);
        this.b = C0X7D.LIZIZ(143.0f, this);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 108));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 105));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 107));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 106));
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(0.0f);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        this.j = paint;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int size = getMRippleDataList().size();
        for (int i = 0; i < size; i++) {
            C2145608Lz c2145608Lz = getMRippleDataList().get(i);
            if (c2145608Lz.LIZ == -1) {
                c2145608Lz.LIZ = i;
            }
            this.j.setAlpha(c2145608Lz.LIZLLL);
            this.j.setStrokeWidth(c2145608Lz.LIZJ);
            canvas.drawCircle(this.f, this.g, c2145608Lz.LIZIZ, this.j);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f == 0.0f && this.g == 0.0f) {
            this.f = getMeasuredWidth() / 2;
            this.g = getMeasuredHeight() / 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ad.splash.button.ripple.RippleView r13, android.animation.ValueAnimator r14) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ad.splash.button.ripple.RippleView.LIZ(com.ss.android.ad.splash.button.ripple.RippleView, android.animation.ValueAnimator):void");
    }
}
