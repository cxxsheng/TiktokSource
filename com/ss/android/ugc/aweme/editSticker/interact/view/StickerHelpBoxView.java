package com.ss.android.ugc.aweme.editSticker.interact.view;

import X.C0XNL;
import X.C733580SjJ;
import X.InterfaceC743000SyV;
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
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;

/* loaded from: classes10.dex */
public class StickerHelpBoxView extends View {
    public final RectF a;
    public final RectF b;
    public final Paint c;
    public final RectF d;
    public Paint e;
    public int f;
    public int g;
    public int h;
    public int i;
    public float j;
    public float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9670m;
    public boolean n;
    public final PointF[] o;
    public InterfaceC743000SyV p;

    public PointF[] getFourAnglePoint() {
        return this.o;
    }

    public RectF getHelpBoxRect() {
        return this.b;
    }

    public float getRotateAngle() {
        return this.j;
    }

    public RectF getViewBoxRect() {
        return this.d;
    }

    public final void LIZ() {
        RectF rectF = new RectF(this.a);
        C733580SjJ.LIZLLL(this.k, rectF);
        if (this.f9670m) {
            RectF rectF2 = this.d;
            float f = rectF.left;
            int i = this.g;
            float f2 = rectF.top;
            int i2 = this.h;
            rectF2.set(f - i, f2 - i2, rectF.right + i, rectF.bottom + i2);
        } else {
            this.d.set(rectF);
        }
        RectF rectF3 = this.b;
        RectF rectF4 = this.d;
        float f3 = rectF4.left;
        int i3 = this.f;
        rectF3.set(f3 - i3, rectF4.top - i3, rectF4.right + i3, rectF4.bottom + i3);
        PointF[] pointFArr = this.o;
        PointF pointF = pointFArr[0];
        RectF rectF5 = this.d;
        float f4 = rectF5.left;
        pointF.x = f4;
        float f5 = rectF5.top;
        pointF.y = f5;
        PointF pointF2 = pointFArr[1];
        float f6 = rectF5.right;
        pointF2.x = f6;
        pointF2.y = f5;
        PointF pointF3 = pointFArr[2];
        pointF3.x = f4;
        float f7 = rectF5.bottom;
        pointF3.y = f7;
        PointF pointF4 = pointFArr[3];
        pointF4.x = f6;
        pointF4.y = f7;
        for (PointF pointF5 : pointFArr) {
            C733580SjJ.LIZIZ(this.b.centerX(), this.b.centerY(), (float) Math.toRadians(this.j), pointF5);
        }
    }

    public void setStickerShowHelpboxCallback(InterfaceC743000SyV interfaceC743000SyV) {
        this.p = interfaceC743000SyV;
    }

    public void setShowBg(boolean z) {
        this.f9670m = z;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.int3.v.StickerHelpBoxView", "com_ss_android_ugc_aweme_editSticker_interact_view_StickerHelpBoxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        LIZ();
        if (!this.n) {
            return;
        }
        canvas.save();
        canvas.rotate(this.j, this.a.centerX(), this.a.centerY());
        if (this.f9670m) {
            RectF rectF = this.d;
            int i = this.i;
            canvas.drawRoundRect(rectF, i, i, this.e);
        }
        if (this.l) {
            this.c.setColor(-1);
            canvas.drawRect(this.b, this.c);
        }
        canvas.restore();
    }

    public final void LIZIZ(float f, float f2) {
        this.k = f;
        this.j = f2;
        invalidate();
    }

    public StickerHelpBoxView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new RectF();
        this.b = new RectF();
        Paint paint = new Paint();
        this.c = paint;
        this.d = new RectF();
        this.e = new Paint();
        this.f = 10;
        this.g = 10;
        this.h = 10;
        this.i = 10;
        this.l = false;
        this.f9670m = false;
        this.n = true;
        this.o = new PointF[]{new PointF(), new PointF(), new PointF(), new PointF()};
        paint.setColor(-2130706433);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(2.0f);
        Paint paint2 = new Paint(paint);
        this.e = paint2;
        paint2.setColor(-1);
        this.e.setStyle(Paint.Style.FILL);
        this.f = (int) UIUtils.dip2Px(context, 10.0f);
        this.g = (int) UIUtils.dip2Px(context, 16.0f);
        this.h = (int) UIUtils.dip2Px(context, 8.0f);
        this.i = (int) UIUtils.dip2Px(context, 5.0f);
        new Paint().setColor(-65536);
    }
}
