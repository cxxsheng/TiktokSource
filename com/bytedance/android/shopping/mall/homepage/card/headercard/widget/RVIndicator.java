package com.bytedance.android.shopping.mall.homepage.card.headercard.widget;

import X.C0XNL;
import android.content.Context;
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
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RVIndicator extends View {
    public final Paint a;
    public final RectF b;
    public float c;
    public final Paint d;
    public final RectF e;
    public int f;
    public final int g;
    public long h;
    public float i;
    public float j;

    public final float getProgress() {
        return this.j;
    }

    public final float getRatio() {
        return this.i;
    }

    public final void setProgress(float f) {
        this.j = f;
        invalidate();
    }

    public final void setRatio(float f) {
        this.i = f;
        invalidate();
    }

    public final void setBgColor(int i) {
        this.a.setColor(i);
        invalidate();
    }

    public final void setIndicatorColor(int i) {
        this.d.setColor(i);
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        RectF rectF = this.b;
        float f = this.c;
        canvas.drawRoundRect(rectF, f, f, this.a);
        int i = this.f;
        float f2 = this.i;
        float f3 = i * (1.0f - f2) * this.j;
        RectF rectF2 = this.b;
        float f4 = rectF2.left + f3;
        this.e.set(f4, rectF2.top, (i * f2) + f4, rectF2.bottom);
        RectF rectF3 = this.e;
        float f5 = this.c;
        canvas.drawRoundRect(rectF3, f5, f5, this.d);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.w.RVIndicator", "com_bytedance_android_shopping_mall_homepage_card_headercard_widget_RVIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RVIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new RectF();
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new RectF();
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF161823");
        this.g = 10;
        this.i = 0.4f;
        paint.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        paint.setStyle(Paint.Style.FILL);
        paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
        paint2.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f = i;
        float f = i2;
        this.b.set(0.0f, 0.0f, i * 1.0f, 1.0f * f);
        this.c = f / 2.0f;
    }
}
