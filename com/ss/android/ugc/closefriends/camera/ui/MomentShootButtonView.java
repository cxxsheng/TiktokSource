package com.ss.android.ugc.closefriends.camera.ui;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MomentShootButtonView extends View {
    public final Paint a;
    public final Paint b;
    public float c;
    public int d;
    public float e;
    public final float f;

    public final int getBorderRadius() {
        return this.d;
    }

    public final float getCenterRadius() {
        return this.e;
    }

    public final float getMCenterMinRadius() {
        return this.c;
    }

    public final void setBorderRadius(int i) {
        this.d = i;
    }

    public final void setCenterRadius(float f) {
        this.e = f;
    }

    public final void setMCenterMinRadius(float f) {
        this.c = f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.d > 0) {
            canvas.drawCircle(getMeasuredWidth() >> 1, getMeasuredHeight() >> 1, this.d, this.b);
        }
        canvas.drawCircle(getMeasuredWidth() >> 1, getMeasuredHeight() >> 1, this.e, this.a);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.clo.cam1.ui.MomentShootButtonView", "com_ss_android_ugc_closefriends_camera_ui_MomentShootButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentShootButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.a = paint;
        Paint paint2 = new Paint();
        this.b = paint2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060bd2);
        this.f = 0.775f;
        this.c = UIUtils.dip2Px(context, 40.0f);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        paint.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(UIUtils.dip2Px(context, 4.0f));
        int i = (int) (this.c * 0.95f);
        this.d = i;
        this.d = i - ((int) (paint2.getStrokeWidth() / 2));
        this.e = this.c * 0.8f;
    }
}
