package com.ss.android.ugc.aweme.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class RoundedCornerMaskView extends View {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public boolean h;
    public int i;
    public boolean j;
    public final PorterDuffXfermode k;
    public final Paint l;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundedCornerMaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final float getDisplayWidth() {
        return this.d;
    }

    public final float getMaskHeight() {
        return this.e;
    }

    public final float getMaskLeftWidth() {
        return this.c;
    }

    public final float getMaskTopHeight() {
        return this.b;
    }

    public final float getRadius() {
        return this.a;
    }

    public final void setMaxDisplayWidth(int i) {
        this.i = i;
    }

    public final void setRadius(float f) {
        this.a = f;
        invalidate();
    }

    public final void setColor(int i) {
        this.l.setColor(i);
        invalidate();
    }

    public final void setMaskHorizontalWidth(float f) {
        this.h = false;
        this.c = f;
        this.d = 0.0f;
        invalidate();
    }

    public final void setMaskVerticalHeight(int i) {
        this.h = false;
        this.b = i;
        this.e = 0;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width;
        float f;
        float height;
        float width2;
        float f2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f3 = this.d;
        if (f3 == 0.0f) {
            if (this.i < getWidth() && this.i != 0) {
                width = ((getWidth() - this.i) / 2) + this.c;
                width2 = getWidth() - ((getWidth() - this.i) / 2);
                f2 = this.c;
            } else {
                width = this.c;
                width2 = getWidth();
                f2 = this.c;
            }
            f = width2 - f2;
        } else {
            width = this.c;
            f = f3 + width;
        }
        float f4 = this.e;
        if (f4 == 0.0f) {
            height = getHeight() - this.b;
        } else {
            height = this.b + f4;
        }
        float f5 = this.b;
        float f6 = this.a;
        canvas.drawRoundRect(width, f5, f, height, f6, f6, this.l);
        this.l.setXfermode(this.k);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.l);
        this.l.setXfermode(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r1 = 0
            if (r7 == 0) goto L4c
            boolean r0 = r6.j
            if (r0 == 0) goto L4c
            float r2 = r6.e
            r3 = 0
            int r0 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r0 != 0) goto L5d
            int r0 = r6.getHeight()
            float r2 = (float) r0
            float r0 = r6.b
            float r2 = r2 - r0
        L16:
            float r1 = r7.getY()
            float r0 = r6.b
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L5b
            float r0 = r7.getY()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L5b
            float r1 = r6.d
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L57
            int r0 = r6.getWidth()
            float r2 = (float) r0
            float r0 = r6.c
            float r2 = r2 - r0
        L36:
            float r1 = r7.getX()
            float r0 = r6.c
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L5b
            float r0 = r7.getX()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L5b
            boolean r1 = super.onTouchEvent(r7)
        L4c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            if (r0 == 0) goto L85
            boolean r5 = r0.booleanValue()
            goto L61
        L57:
            float r2 = r6.c
            float r2 = r2 + r1
            goto L36
        L5b:
            r1 = 1
            goto L4c
        L5d:
            float r0 = r6.b
            float r2 = r2 + r0
            goto L16
        L61:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L78
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L84
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L78
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L78
            if (r0 == 0) goto L84
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L78
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L78
            return r5
        L78:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.v.RoundedCornerMaskView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_view_RoundedCornerMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L84:
            return r5
        L85:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.view.RoundedCornerMaskView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LIZ(float f, int i, int i2) {
        this.a = f;
        this.b = i;
        this.e = i2;
        invalidate();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RoundedCornerMaskView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.k = new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT);
        Paint paint = new Paint(1);
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.l = paint;
        setLayerType(1, null);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iMin;
        super.onLayout(z, i, i2, i3, i4);
        if (this.h) {
            this.d = 0.0f;
            int i5 = this.i;
            if (i5 <= 0) {
                iMin = getWidth();
            } else {
                iMin = Math.min(i5, getWidth());
            }
            this.b = (getHeight() - (iMin / this.f)) / 2;
            this.a = getWidth() * this.g;
        }
    }
}
