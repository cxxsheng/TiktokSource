package com.ss.android.ugc.aweme.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class BorderLayout extends LinearLayout {
    public float a;
    public float b;
    public Paint c;
    public int d;
    public final Rect e;
    public final RectF f;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.BorderLayout", "com_ss_android_ugc_aweme_widget_BorderLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.a != 0.0f && this.b != 0.0f) {
            this.e.setEmpty();
            this.f.setEmpty();
            getDrawingRect(this.e);
            RectF rectF = this.f;
            float f = this.e.left;
            float f2 = this.a;
            rectF.left = f + f2;
            rectF.right = r2.right - f2;
            rectF.top = r2.top + f2;
            rectF.bottom = r2.bottom - f2;
            this.c.setColor(this.d);
            this.c.setStrokeWidth(this.a);
            RectF rectF2 = this.f;
            float f3 = this.b;
            canvas.drawRoundRect(rectF2, f3, f3, this.c);
        }
    }

    public BorderLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.d = ViewCompat.MEASURED_STATE_MASK;
        this.e = new Rect();
        this.f = new RectF();
        setWillNotDraw(false);
        if (this.c == null) {
            Paint paint = new Paint(1);
            this.c = paint;
            paint.setColor(this.d);
        }
        this.c.setStyle(Paint.Style.STROKE);
        this.c.setStrokeWidth(this.a);
    }
}
