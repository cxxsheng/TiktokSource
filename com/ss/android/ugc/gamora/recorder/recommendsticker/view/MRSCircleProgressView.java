package com.ss.android.ugc.gamora.recorder.recommendsticker.view;

import X.C04AB;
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
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MRSCircleProgressView extends View {
    public int a;
    public RectF b;
    public Paint c;
    public float d;
    public float e;

    public final int getProcess() {
        return this.a;
    }

    public final Paint getProgressPaint() {
        return this.c;
    }

    public final RectF getRectF() {
        return this.b;
    }

    public final float getSweepAngel() {
        return this.d;
    }

    public final void setProcess(int i) {
        this.a = i;
    }

    public final void setSweepAngel(float f) {
        this.d = f;
    }

    public final void setProgressPaint(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<set-?>");
        this.c = paint;
    }

    public final void setRectF(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.b = rectF;
    }

    public final void setCircleWidth(float f) {
        float fLIZ = C04AB.LIZ(getContext(), f);
        this.e = fLIZ;
        this.c.setStrokeWidth(fLIZ);
        invalidate();
    }

    public final void setProcessValue(int i) {
        this.a = i;
        float f = (i * 360.0f) / 100.0f;
        this.d = f;
        if (f > 355.0f) {
            this.d = 355.0f;
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.rec42.v.MRSCircleProgressView", "com_ss_android_ugc_gamora_recorder_recommendsticker_view_MRSCircleProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        RectF rectF = this.b;
        float f = this.e;
        float f2 = 2;
        rectF.set((f / f2) + 0.0f, (f / f2) + 0.0f, getWidth() - (this.e / f2), getWidth() - (this.e / f2));
        this.c.setAlpha(NitaOptAB.OPEN_ALL);
        canvas.drawArc(this.b, -90.0f, 360.0f, false, this.c);
        this.c.setAlpha(255);
        canvas.drawArc(this.b, -90.0f, this.d, false, this.c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MRSCircleProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        float fLIZ = C04AB.LIZ(context, 2.0f);
        float fLIZ2 = C04AB.LIZ(context, 26.0f);
        this.b = new RectF(fLIZ, fLIZ, fLIZ2, fLIZ2);
        this.c = new Paint();
        this.d = this.a / 360.0f;
        this.e = C04AB.LIZ(context, 4.0f);
        this.c.setAntiAlias(true);
        this.c.setStyle(Paint.Style.STROKE);
        this.c.setStrokeCap(Paint.Cap.ROUND);
        this.c.setStrokeWidth(fLIZ);
        this.c.setColor(-1);
    }
}
