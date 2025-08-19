package com.ss.android.ugc.aweme.shortvideo.payment.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes20.dex */
public final class SlideProgressView extends View {
    public float a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public Paint i;
    public Paint j;
    public Paint k;

    public final int getMSlideLeftProgress() {
        return this.b;
    }

    public final int getMSlideRightProgress() {
        return this.c;
    }

    public final int getMainProgress() {
        return this.d;
    }

    public final int getMainProgressColor() {
        return this.h;
    }

    public final int getMaxProgress() {
        return this.e;
    }

    public final int getProgressBackgroundColor() {
        return this.f;
    }

    public final float getRadius() {
        return this.a;
    }

    public final int getSLideInnerColor() {
        return this.g;
    }

    private final int getMBarHeight() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private final int getMBarWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public final void setMSlideLeftProgress(int i) {
        this.b = i;
    }

    public final void setMSlideRightProgress(int i) {
        this.c = i;
    }

    public final void setMainProgress(int i) {
        this.d = i;
    }

    public final void setMaxProgress(int i) {
        this.e = i;
    }

    public final void setRadius(float f) {
        this.a = f;
    }

    public final void setMainProgressColor(int i) {
        this.h = i;
        Paint paint = new Paint();
        paint.setColor(i);
        this.k = paint;
    }

    public final void setProgressBackgroundColor(int i) {
        this.f = i;
        Paint paint = new Paint();
        paint.setColor(i);
        this.j = paint;
    }

    public final void setSLideInnerColor(int i) {
        this.g = i;
        Paint paint = new Paint();
        paint.setColor(i);
        this.i = paint;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pay.v.SlideProgressView", "com_ss_android_ugc_aweme_shortvideo_payment_view_SlideProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iCoerceIn;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float paddingLeft = getPaddingLeft() * 1.0f;
        float paddingTop = getPaddingTop() + (getMBarHeight() / 2);
        float f = this.a;
        float f2 = paddingTop - f;
        float f3 = f2 + (2 * f);
        canvas.drawRoundRect(paddingLeft, f2, (getMeasuredWidth() - getPaddingRight()) * 1.0f, f3, f, f, this.j);
        int i = this.e;
        float f4 = (this.b * 1.0f) / i;
        float paddingLeft2 = (getPaddingLeft() + (getMBarWidth() * f4)) - this.a;
        float f5 = this.a;
        canvas.drawRoundRect(paddingLeft2, f2, ((((this.c * 1.0f) / i) - f4) * getMBarWidth()) + paddingLeft2 + f5, f3, f5, f5, this.i);
        int i2 = this.b;
        int i3 = this.c;
        if (i3 > i2) {
            iCoerceIn = RangesKt___RangesKt.coerceIn(this.d, i2, i3);
        } else {
            iCoerceIn = i2;
        }
        if (iCoerceIn <= i2) {
            return;
        }
        float f6 = this.a;
        canvas.drawRoundRect(paddingLeft2, f2, ((((iCoerceIn * 1.0f) / this.e) - f4) * getMBarWidth()) + paddingLeft2 + f6, f3, f6, f6, this.k);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.e = 100;
        this.f = 219551779;
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFE2C55");
        this.h = 16749993;
        this.i = new Paint();
        this.j = new Paint();
        this.k = new Paint();
    }
}
