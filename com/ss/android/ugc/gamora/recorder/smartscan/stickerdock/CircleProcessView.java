package com.ss.android.ugc.gamora.recorder.smartscan.stickerdock;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CircleProcessView extends View {
    public final float a;
    public final float b;
    public final float c;
    public int d;
    public RectF e;
    public Paint f;
    public float g;

    public final float getCenter() {
        return this.c;
    }

    @Override // android.view.View
    public final float getHeight() {
        return this.b;
    }

    public final int getProcess() {
        return this.d;
    }

    public final Paint getProgressPaint() {
        return this.f;
    }

    public final RectF getRectF() {
        return this.e;
    }

    public final float getStart() {
        return this.a;
    }

    public final float getSweepAngel() {
        return this.g;
    }

    public final void setProcess(int i) {
        this.d = i;
    }

    public final void setSweepAngel(float f) {
        this.g = f;
    }

    public final void setProgressPaint(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<set-?>");
        this.f = paint;
    }

    public final void setRectF(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.e = rectF;
    }

    public final void setCircleWidth(int i) {
        Paint paint = this.f;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        paint.setStrokeWidth(UIUtils.dip2Px(context, i));
        invalidate();
    }

    public final void setProcessValue(int i) {
        this.d = i;
        float f = (i * 360.0f) / 100.0f;
        this.g = f;
        if (f > 355.0f) {
            this.g = 355.0f;
        }
        invalidate();
    }

    public final void setRadius(int i) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        float fDip2Px = UIUtils.dip2Px(context, i - 2);
        float f = this.a;
        this.e = new RectF(f, f, fDip2Px, fDip2Px);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.f.setAlpha(NitaOptAB.OPEN_ALL);
        canvas.drawArc(this.e, -90.0f, 360.0f, false, this.f);
        this.f.setAlpha(255);
        canvas.drawArc(this.e, -90.0f, this.g, false, this.f);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.sma34.sti11.CircleProcessView", "com_ss_android_ugc_gamora_recorder_smartscan_stickerdock_CircleProcessView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleProcessView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        float fDip2Px = UIUtils.dip2Px(context, 2.0f);
        this.a = fDip2Px;
        float fDip2Px2 = UIUtils.dip2Px(context, 26.0f);
        this.b = fDip2Px2;
        this.c = (fDip2Px2 / 2) + fDip2Px;
        this.e = new RectF(fDip2Px, fDip2Px, fDip2Px2, fDip2Px2);
        Paint paint = new Paint();
        this.f = paint;
        this.g = this.d / 360.0f;
        paint.setAntiAlias(true);
        this.f.setStyle(Paint.Style.STROKE);
        this.f.setStrokeCap(Paint.Cap.ROUND);
        this.f.setStrokeWidth(fDip2Px);
        this.f.setColor(-1);
    }
}
