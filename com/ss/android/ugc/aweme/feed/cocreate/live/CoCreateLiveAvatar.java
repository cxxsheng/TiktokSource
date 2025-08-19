package com.ss.android.ugc.aweme.feed.cocreate.live;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoCreateLiveAvatar extends View {
    public Paint a;
    public Paint b;
    public int c;
    public int d;
    public int e;
    public int f;
    public float g;

    public final void setRadiusOffset(int i) {
        this.c = i;
    }

    public final void setStrokeWidthFloat(float f) {
        Paint paint = this.a;
        if (paint != null) {
            paint.setStrokeWidth(f);
        }
        Paint paint2 = this.b;
        if (paint2 != null) {
            paint2.setStrokeWidth(f);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = this.d;
        float f2 = this.e;
        float f3 = this.f;
        Paint paint = this.a;
        Intrinsics.checkNotNull(paint);
        canvas.drawCircle(f, f2, f3, paint);
        float f4 = this.d;
        float f5 = this.e;
        float f6 = this.g;
        Paint paint2 = this.b;
        Intrinsics.checkNotNull(paint2);
        canvas.drawCircle(f4, f5, f6, paint2);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.coc.l.CoCreateLiveAvatar", "com_ss_android_ugc_aweme_feed_cocreate_live_CoCreateLiveAvatar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setColors(int i) {
        Paint paint = this.a;
        if (paint != null) {
            paint.setColor(i);
        }
        Paint paint2 = this.b;
        if (paint2 != null) {
            paint2.setColor(i);
        }
        Paint paint3 = this.a;
        if (paint3 != null) {
            paint3.setShader(null);
        }
        Paint paint4 = this.b;
        if (paint4 != null) {
            paint4.setShader(null);
        }
        invalidate();
    }

    public final void setFraction(float f) {
        this.g = this.f + (this.c * f);
        if (f >= 0.5d) {
            f = Math.abs(f - 1);
        }
        Paint paint = this.a;
        if (paint != null) {
            paint.setAlpha((int) (255 * (f + 0.5d)));
        }
        Paint paint2 = this.b;
        if (paint2 != null) {
            paint2.setAlpha((int) (255 * f));
        }
        postInvalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoCreateLiveAvatar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.a;
        if (paint2 != null) {
            paint2.setDither(true);
        }
        Paint paint3 = this.a;
        if (paint3 != null) {
            paint3.setStyle(Paint.Style.STROKE);
        }
        this.b = new Paint(this.a);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.d = getMeasuredWidth() / 2;
        this.e = getMeasuredHeight() / 2;
        int measuredHeight = (getMeasuredHeight() / 2) - this.c;
        this.f = measuredHeight;
        this.g = measuredHeight;
    }
}
