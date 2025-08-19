package com.bytedance.android.shopping.inflow.cardui.product.header.indicator;

import X.C0XNL;
import X.C357840Dtj;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ProductCardProgressIndicator extends View {
    public final Paint a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    public final int f;
    public float g;
    public int h;
    public int i;
    public float j;
    public boolean k;

    public final void LIZ() {
        if (this.h == 0) {
            return;
        }
        this.c.set(0.0f, getPaddingTop(), (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - (this.f * (r0 - 1))) / this.h, getMeasuredHeight() - getPaddingBottom());
        this.g = this.c.height() / 2.0f;
    }

    public final void LIZJ(float f) {
        this.j = f;
        invalidate();
    }

    public final void setFillCurrent(boolean z) {
        this.k = z;
        invalidate();
    }

    public final void setup(int i) {
        if (i == 0) {
            return;
        }
        this.h = i;
        LIZ();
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.cardui.pro14.he.ind1.ProductCardProgressIndicator", "com_bytedance_android_shopping_inflow_cardui_product_header_indicator_ProductCardProgressIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.d.set(this.c);
        this.e.set(this.c);
        int i = this.h;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.i;
            if (i2 < i3 || (i2 == i3 && this.k)) {
                RectF rectF = this.e;
                float f = this.g;
                canvas.drawRoundRect(rectF, f, f, this.b);
            } else if (i2 > i3) {
                RectF rectF2 = this.d;
                float f2 = this.g;
                canvas.drawRoundRect(rectF2, f2, f2, this.a);
            } else {
                RectF rectF3 = this.d;
                float f3 = this.g;
                canvas.drawRoundRect(rectF3, f3, f3, this.a);
                RectF rectF4 = this.e;
                rectF4.right -= rectF4.width() * (1 - this.j);
                RectF rectF5 = this.e;
                float f4 = this.g;
                canvas.drawRoundRect(rectF5, f4, f4, this.b);
            }
            float fWidth = this.c.width();
            RectF rectF6 = this.d;
            float f5 = rectF6.right + this.f;
            rectF6.left = f5;
            rectF6.right = f5 + fWidth;
            this.e.set(rectF6);
        }
    }

    public final void LIZIZ(float f, int i) {
        this.i = i;
        this.j = f;
        invalidate();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.h != 0) {
            LIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCardProgressIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.a = paint;
        Paint paint2 = new Paint();
        this.b = paint2;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = C357840Dtj.LIZIZ(2);
        paint.setAntiAlias(true);
        paint.setColor(Color.argb(122, 255, 255, 255));
        paint2.setAntiAlias(true);
        paint2.setColor(Color.argb(255, 255, 255, 255));
    }
}
