package com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DmtThreeAngleView extends View {
    public int a;
    public int b;
    public int c;
    public final Paint d;
    public final Path e;

    public final void setOrientation(int i) {
        this.c = i;
    }

    public final void setBgColor(int i) {
        this.d.setColor(i);
    }

    public final void setRoundRadius(int i) {
        this.d.setPathEffect(new CornerPathEffect(i));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.sti2.v.DmtThreeAngleView", "com_ss_android_ugc_aweme_shortvideo_cut_stickingpoint_view_DmtThreeAngleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = this.c;
        if (i == 1) {
            this.e.moveTo(0.0f, this.b);
            this.e.lineTo(this.a / 2, 0.0f);
            this.e.lineTo(this.a, this.b);
            this.e.lineTo(this.a, this.b);
            this.e.lineTo(0.0f, this.b);
            this.e.lineTo(0.0f, this.b);
        } else if (i == 2) {
            this.e.moveTo(0.0f, 0.0f);
            this.e.lineTo(this.a / 2, this.b);
            this.e.lineTo(this.a, this.b);
            this.e.lineTo(0.0f, 0.0f);
        } else if (i == 3) {
            this.e.moveTo(this.a, 0.0f);
            this.e.lineTo(this.a, this.b);
            this.e.lineTo(0.0f, this.b / 2);
            this.e.lineTo(this.a, 0.0f);
        } else if (i == 4) {
            this.e.moveTo(0.0f, 0.0f);
            this.e.lineTo(this.a, this.b / 2);
            this.e.lineTo(0.0f, this.b);
            this.e.lineTo(0.0f, 0.0f);
        }
        canvas.drawPath(this.e, this.d);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a = View.MeasureSpec.getSize(i);
        this.b = View.MeasureSpec.getSize(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DmtThreeAngleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = 1;
        Paint paint = new Paint();
        this.d = paint;
        this.e = new Path();
        paint.setAntiAlias(true);
    }
}
