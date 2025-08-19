package com.ss.android.ugc.aweme.tools.infini.brush.view;

import X.C0SOF;
import X.C0XNL;
import X.C1096410eWq;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class BrushZoomCircleView extends View {
    public boolean a;
    public float b;
    public final Paint c;

    public final void setShowCircle(boolean z) {
        this.a = z;
        invalidate();
    }

    public final void setRadius(float f) {
        this.b = f;
        C1096410eWq c1096410eWq = C1096410eWq.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zoom circle radius: ");
        sb.append(this.b);
        c1096410eWq.LIZ(StringBuilderCache.release(sb));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.a && this.b < getWidth() / 2.0f) {
            canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, this.b, this.c);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.bru.v.BrushZoomCircleView", "com_ss_android_ugc_aweme_tools_infini_brush_view_BrushZoomCircleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public BrushZoomCircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(C0SOF.LIZJ() * 1.5f);
        paint.setAntiAlias(true);
        paint.setShadowLayer(C0SOF.LIZJ() * 6.0f, 0.0f, 0.0f, -7829368);
        this.c = paint;
    }
}
