package com.ss.android.ugc.campaign.coin.alienation.watch_video_experience;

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
public final class WatchCircleProgressView extends View implements C04C3 {
    public final Paint a;
    public int b;
    public int c;
    public int d;
    public float e;
    public float f;
    public boolean g;
    public RectF h;
    public float i;
    public final boolean j;
    public boolean k;

    public final int getCircleColor() {
        return this.b;
    }

    public final boolean getDrawProgressBackground() {
        return this.k;
    }

    public final int getProgressBackgroundColor() {
        return this.d;
    }

    public final int getProgressColor() {
        return this.c;
    }

    public final float getProgressStrokePadding() {
        return this.f;
    }

    public final float getProgressStrokeWidth() {
        return this.e;
    }

    public final void setCircleColor(int i) {
        this.b = i;
    }

    public final void setDrawProgressBackground(boolean z) {
        this.k = z;
    }

    public final void setProgressBackgroundColor(int i) {
        this.d = i;
    }

    public final void setProgressColor(int i) {
        this.c = i;
    }

    public final void setProgressStrokePadding(float f) {
        this.f = f;
    }

    public final void setProgressStrokeWidth(float f) {
        this.e = f;
    }

    @Override // X.C04C3
    public void setProgress(float f) {
        float f2 = 0.0f;
        if (f <= 0.0f) {
            this.g = true;
        } else {
            f2 = 1.0f;
            if (f >= 1.0f) {
            }
            this.i = f;
            postInvalidate();
        }
        f = f2;
        this.i = f;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ali1.watch_video_experience.WatchCircleProgressView", "com_ss_android_ugc_campaign_coin_alienation_watch_video_experience_WatchCircleProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.h == null) {
            float f = this.f;
            this.h = new RectF(f + 0.0f, f + 0.0f, getWidth() - this.f, getHeight() - this.f);
        }
        if (this.g || this.j) {
            this.g = false;
            if (this.k) {
                this.a.setStrokeWidth(this.e);
                this.a.setColor(this.d);
                this.a.setStyle(Paint.Style.STROKE);
                RectF rectF = this.h;
                Intrinsics.checkNotNull(rectF);
                canvas.drawArc(rectF, -90.0f, 360.0f, false, this.a);
            }
        }
        this.a.setStrokeWidth(this.e);
        this.a.setColor(this.c);
        this.a.setStyle(Paint.Style.STROKE);
        RectF rectF2 = this.h;
        Intrinsics.checkNotNull(rectF2);
        canvas.drawArc(rectF2, -90.0f, 360 * this.i, false, this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchCircleProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.a = paint;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57292929");
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFE3A5");
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14FFFFFF");
        this.e = UIUtils.dip2Px(context, 2.0f);
        this.f = UIUtils.dip2Px(context, 0.5f);
        this.g = true;
        this.j = true;
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(true);
    }
}
