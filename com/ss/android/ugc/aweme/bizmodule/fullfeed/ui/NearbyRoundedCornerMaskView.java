package com.ss.android.ugc.aweme.bizmodule.fullfeed.ui;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NearbyRoundedCornerMaskView extends View {
    public float a;
    public float b;
    public float c;
    public final Paint d;
    public final PorterDuffXfermode e;
    public RectF f;

    public final float getRadius() {
        return this.a;
    }

    public final void setRadius(float f) {
        this.a = f;
    }

    public final void setBottomPadding(float f) {
        this.c = f;
        invalidate();
    }

    public final void setTopPadding(float f) {
        this.b = f;
        invalidate();
    }

    public final void setVisibleRectF(RectF rectF) {
        this.f = rectF;
        invalidate();
    }

    public final void setMaskColor(int i) {
        this.d.setColor(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.ui.NearbyRoundedCornerMaskView", "com_ss_android_ugc_aweme_bizmodule_fullfeed_ui_NearbyRoundedCornerMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.f == null) {
            this.f = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        }
        RectF rectF = this.f;
        if (rectF != null) {
            if (rectF.width() == getWidth() && rectF.height() == getHeight()) {
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.d);
            } else {
                if (this.b > 0.0f) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), this.b, this.d);
                }
                if (this.c > 0.0f) {
                    canvas.drawRect(0.0f, getHeight() - this.c, getWidth(), getHeight(), this.d);
                }
                if (this.f != null) {
                    float f = rectF.left;
                    float f2 = rectF.top;
                    float f3 = rectF.right;
                    float f4 = rectF.bottom;
                    float f5 = this.a;
                    canvas.drawRoundRect(f, f2, f3, f4, f5, f5, this.d);
                }
            }
        }
        this.d.setXfermode(this.e);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.d);
        this.d.setXfermode(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyRoundedCornerMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = UIUtils.dip2Px(context, 12.0f);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.d = paint;
        this.e = new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT);
        setLayerType(1, null);
    }
}
