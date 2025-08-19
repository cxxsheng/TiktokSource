package com.ss.android.ugc.campaign.coin.ui;

import X.C04C3;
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
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CircleProgressView extends View implements C04C3 {
    public final Paint a;
    public int b;
    public int c;
    public int d;
    public float e;
    public boolean f;
    public RectF g;
    public float h;
    public final boolean i;
    public boolean j;

    public final int getCircleColor() {
        return this.b;
    }

    public final boolean getDrawProgressBackground() {
        return this.j;
    }

    public final int getProgressBackgroundColor() {
        return this.d;
    }

    public final int getProgressColor() {
        return this.c;
    }

    public final float getProgressStrokeWidth() {
        return this.e;
    }

    public final void setCircleColor(int i) {
        this.b = i;
    }

    public final void setDrawProgressBackground(boolean z) {
        this.j = z;
    }

    public final void setProgressBackgroundColor(int i) {
        this.d = i;
    }

    public final void setProgressColor(int i) {
        this.c = i;
    }

    public final void setProgressStrokeWidth(float f) {
        this.e = f;
    }

    @Override // X.C04C3
    public void setProgress(float f) {
        float f2 = 0.0f;
        if (f <= 0.0f) {
            this.f = true;
        } else {
            f2 = 100.0f;
            if (f >= 100.0f) {
            }
            this.h = f;
            postInvalidate();
        }
        f = f2;
        this.h = f;
        postInvalidate();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ui.CircleProgressView", "com_ss_android_ugc_campaign_coin_ui_CircleProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.g == null) {
            float f = this.e;
            this.g = new RectF((f / 2.0f) + 0.0f, (f / 2.0f) + 0.0f, getWidth() - (this.e / 2.0f), getHeight() - (this.e / 2.0f));
        }
        if (this.f || this.i) {
            this.f = false;
            if (this.j) {
                this.a.setStrokeWidth(this.e);
                this.a.setColor(this.d);
                this.a.setStyle(Paint.Style.STROKE);
                RectF rectF = this.g;
                Intrinsics.checkNotNull(rectF);
                canvas.drawArc(rectF, -90.0f, 360.0f, false, this.a);
            }
        }
        this.a.setStrokeWidth(this.e);
        this.a.setColor(this.c);
        this.a.setStyle(Paint.Style.STROKE);
        RectF rectF2 = this.g;
        Intrinsics.checkNotNull(rectF2);
        canvas.drawArc(rectF2, -90.0f, 360 * this.h, false, this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.a = paint;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57292929");
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFE3A5");
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14FFFFFF");
        this.e = UIUtils.dip2Px(context, 2.0f);
        this.f = true;
        this.i = true;
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
    }
}
