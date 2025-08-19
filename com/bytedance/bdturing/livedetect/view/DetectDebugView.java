package com.bytedance.bdturing.livedetect.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;

/* loaded from: classes12.dex */
public class DetectDebugView extends View {
    public Paint a;
    public Paint b;
    public List<List<PointF>> c;
    public List<RectF> d;
    public int e;
    public int f;
    public float g;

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
                CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.v.DetectDebugView", "com_bytedance_bdturing_livedetect_view_DetectDebugView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        List<List<PointF>> list = this.c;
        if (list != null && list.size() > 0) {
            for (int i = 0; i < this.c.size(); i++) {
                List<PointF> list2 = this.c.get(i);
                for (int i2 = 0; i2 < list2.size(); i2++) {
                    PointF pointF = list2.get(i2);
                    canvas.drawCircle(pointF.x * this.e, pointF.y * this.f, this.g, this.b);
                }
            }
        }
        List<RectF> list3 = this.d;
        if (list3 != null && list3.size() > 0) {
            for (int i3 = 0; i3 < this.d.size(); i3++) {
                RectF rectF = this.d.get(i3);
                float f = rectF.left;
                float f2 = this.e;
                float f3 = rectF.top;
                float f4 = this.f;
                canvas.drawRect(f * f2, f3 * f4, rectF.right * f2, rectF.bottom * f4, this.a);
            }
        }
    }

    public DetectDebugView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setColor(-16711936);
        this.a.setStrokeWidth(3.0f);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.b.setColor(-65536);
        this.b.setAntiAlias(true);
        this.g = 3.0f;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.e != i || this.f != i2) {
            this.e = i;
            this.f = i2;
        }
    }
}
