package com.bytedance.ug.sdk.luckycat.impl.popup.roundLayout;

import X.C0XNL;
import X.C834180WhB;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes14.dex */
public class RoundFrameLayout extends FrameLayout {
    public final C834180WhB a;

    public void setMaskColor(int i) {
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
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.po.roundLayout.RoundFrameLayout", "com_bytedance_ug_sdk_luckycat_impl_popup_roundLayout_RoundFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        C834180WhB c834180WhB = this.a;
        if (c834180WhB.LJI > 0.0f) {
            canvas.saveLayer(c834180WhB.LIZIZ, null, 31);
        }
        super.draw(canvas);
        C834180WhB c834180WhB2 = this.a;
        if (c834180WhB2.LJI > 0.0f) {
            c834180WhB2.LIZ.reset();
            c834180WhB2.LIZJ.reset();
            c834180WhB2.LIZ.setAntiAlias(true);
            c834180WhB2.LIZ.setStyle(Paint.Style.FILL);
            c834180WhB2.LIZ.setXfermode(c834180WhB2.LJ);
            c834180WhB2.LIZJ.addRoundRect(c834180WhB2.LIZIZ, c834180WhB2.LJFF, Path.Direction.CCW);
            c834180WhB2.LIZLLL.reset();
            c834180WhB2.LIZLLL.addRect(c834180WhB2.LIZIZ, Path.Direction.CCW);
            c834180WhB2.LIZLLL.op(c834180WhB2.LIZJ, Path.Op.DIFFERENCE);
            canvas.drawPath(c834180WhB2.LIZLLL, c834180WhB2.LIZ);
            c834180WhB2.LIZ.setXfermode(null);
            canvas.restore();
        }
    }

    public RoundFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, -1);
        C834180WhB c834180WhB = new C834180WhB();
        this.a = c834180WhB;
        c834180WhB.LJII = this;
        c834180WhB.LJFF = new float[8];
        c834180WhB.LIZ = new Paint();
        c834180WhB.LIZIZ = new RectF();
        c834180WhB.LIZJ = new Path();
        c834180WhB.LIZLLL = new Path();
        c834180WhB.LJ = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        c834180WhB.LIZ(5.0f, "");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        C834180WhB c834180WhB = this.a;
        RectF rectF = c834180WhB.LIZIZ;
        if (rectF != null && c834180WhB.LJI > 0.0f) {
            rectF.set(0.0f, 0.0f, i, i2);
        }
    }
}
