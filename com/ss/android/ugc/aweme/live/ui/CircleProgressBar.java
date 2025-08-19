package com.ss.android.ugc.aweme.live.ui;

import X.C0XNL;
import X.C1621630sBy;
import X.C1EWD;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class CircleProgressBar extends View {
    public final Paint a;
    public final RectF b;
    public int c;
    public int d;
    public int e;

    public final void setMax(int i) {
        this.d = i;
    }

    public final void setRadius(int i) {
        invalidate();
    }

    public final void setStrokeWidth(int i) {
        this.e = i;
        this.a.setStrokeWidth(i);
        invalidate();
    }

    public final void setProgress(int i) {
        this.c = i;
        invalidate();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("progress:");
        sb.append(i);
        C1EWD.LIZJ(4, "CircleProgressBar", StringBuilderCache.release(sb));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        getWidth();
        getHeight();
        RectF rectF = this.b;
        int i = this.e;
        rectF.set(i, i, getWidth() - this.e, getHeight() - this.e);
        canvas.drawArc(this.b, -90.0f, (this.c * 360) / this.d, false, this.a);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ui.CircleProgressBar", "com_ss_android_ugc_aweme_live_ui_CircleProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CircleProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new RectF();
        this.d = 10;
        this.e = C1621630sBy.LIZJ(2.0f);
        C1EWD.LIZJ(4, "CircleProgressBar", "init");
        paint.setColor(-65536);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.e);
    }
}
