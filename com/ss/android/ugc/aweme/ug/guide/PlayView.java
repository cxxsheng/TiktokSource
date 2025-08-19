package com.ss.android.ugc.aweme.ug.guide;

import X.C0XNL;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class PlayView extends View {
    public Paint a;
    public int b;
    public int c;
    public Path d;
    public float e;
    public float f;
    public float g;
    public float h;
    public final float i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public ValueAnimator f13664m;
    public float n;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug.gu.PlayView", "com_ss_android_ugc_aweme_ug_guide_PlayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.a.setColor(this.b);
        canvas.translate(this.j, 0.0f);
        LIZ(canvas);
        canvas.translate(0.0f, this.f);
        LIZ(canvas);
        canvas.translate(-this.j, -this.f);
        this.a.setColor(this.c);
        this.a.setStrokeWidth(this.k);
        float f = this.n;
        float f2 = this.f;
        if (f > (-f2)) {
            float f3 = this.l;
            if (f > (-f2) + f3) {
                canvas.drawLine(0.0f, f2 + f, this.e, f2 + f, this.a);
            } else {
                canvas.drawLine(f3, f2 + f, this.e - f3, f2 + f, this.a);
            }
        }
    }

    public final void LIZ(Canvas canvas) {
        this.d.reset();
        Path path = this.d;
        float f = this.e / 2.0f;
        float f2 = this.h;
        path.moveTo(f - ((this.i * f2) / 2.0f), (((this.f / 2.0f) + f2) - this.g) + this.n);
        Path path2 = this.d;
        float f3 = this.e;
        float f4 = this.h;
        float f5 = this.i;
        float f6 = this.f;
        float f7 = this.n;
        float f8 = this.g;
        path2.quadTo((f3 / 2.0f) - ((f4 * f5) / 2.0f), (f6 / 2.0f) + f4 + f7, ((f3 / 2.0f) - ((f4 * f5) / 2.0f)) + (f5 * f8), (((f6 / 2.0f) + f4) - f8) + f7);
        Path path3 = this.d;
        float f9 = this.e / 2.0f;
        float f10 = this.h;
        float f11 = this.i;
        float f12 = f9 + ((f10 * f11) / 2.0f);
        float f13 = this.g;
        path3.lineTo(f12 - ((f11 * f13) / 2.0f), (this.f / 2.0f) + (f13 / 2.0f) + this.n);
        Path path4 = this.d;
        float f14 = this.e;
        float f15 = this.h;
        float f16 = this.i;
        float f17 = this.f;
        float f18 = this.n;
        float f19 = this.g;
        path4.quadTo((f14 / 2.0f) + ((f15 * f16) / 2.0f), (f17 / 2.0f) + f18, ((f14 / 2.0f) + ((f15 * f16) / 2.0f)) - ((f16 * f19) / 2.0f), ((f17 / 2.0f) - (f19 / 2.0f)) + f18);
        Path path5 = this.d;
        float f20 = this.e / 2.0f;
        float f21 = this.h;
        float f22 = this.i;
        float f23 = this.g;
        path5.lineTo((f20 - ((f21 * f22) / 2.0f)) + (f22 * f23), ((this.f / 2.0f) - f21) + f23 + this.n);
        Path path6 = this.d;
        float f24 = this.e;
        float f25 = this.h;
        float f26 = this.i;
        float f27 = this.f;
        float f28 = this.n;
        path6.quadTo((f24 / 2.0f) - ((f25 * f26) / 2.0f), ((f27 / 2.0f) - f25) + f28, (f24 / 2.0f) - ((f26 * f25) / 2.0f), ((f27 / 2.0f) - f25) + this.g + f28);
        canvas.drawPath(this.d, this.a);
    }

    public PlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.i = 1.5f;
        this.a = new Paint();
        this.b = Color.argb(191, 255, 255, 255);
        this.c = Color.argb(30, 100, 100, 100);
        this.d = new Path();
        this.k = (int) TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
        this.h = (int) TypedValue.applyDimension(1, 25.0f, context.getResources().getDisplayMetrics());
        float f = this.k;
        this.l = 3.0f * f;
        this.g = 10.0f * f;
        this.j = f * 8.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f13664m = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1000L);
        this.f13664m.setInterpolator(new DecelerateInterpolator(1.5f));
        this.f13664m.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 267));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.e = i;
        this.f = i2;
    }
}
