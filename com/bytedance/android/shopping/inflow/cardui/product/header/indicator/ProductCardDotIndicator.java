package com.bytedance.android.shopping.inflow.cardui.product.header.indicator;

import X.C0XNL;
import X.C357840Dtj;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ProductCardDotIndicator extends View {
    public final Drawable a;
    public final Drawable b;
    public final Drawable c;
    public final Drawable d;
    public final Drawable e;
    public final Drawable f;
    public final List<Drawable> g;
    public final int h;
    public final int i;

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.cardui.pro14.he.ind1.ProductCardDotIndicator", "com_bytedance_android_shopping_inflow_cardui_product_header_indicator_ProductCardDotIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setup(int i) {
        int i2;
        if (i < 1) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        setVisibility(i2);
        ((ArrayList) this.g).clear();
        for (int i3 = 0; i3 < i; i3++) {
            ((ArrayList) this.g).add(this.b);
        }
        requestLayout();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int iSave = canvas.save();
        float f = this.i;
        float f2 = this.h;
        canvas.translate(getPaddingLeft(), (getHeight() / 2) - (f2 / 2));
        for (Drawable drawable : this.g) {
            if (drawable != null) {
                drawable.draw(canvas);
            }
            canvas.translate(f + f2, 0.0f);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int paddingTop = this.h + getPaddingTop() + getPaddingBottom();
        int size = ((ArrayList) this.g).size();
        setMeasuredDimension((this.h * size) + (this.i * (size - 1)) + getPaddingLeft() + getPaddingRight(), paddingTop);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCardDotIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Drawable drawable = companion.getDrawable(context, R.drawable.__res_0x7f08114f);
        this.a = drawable;
        Drawable drawable2 = companion.getDrawable(context, R.drawable.__res_0x7f08115a);
        this.b = drawable2;
        Drawable drawable3 = companion.getDrawable(context, R.drawable.__res_0x7f08111f);
        this.c = drawable3;
        Drawable drawable4 = companion.getDrawable(context, R.drawable.__res_0x7f081120);
        this.d = drawable4;
        Drawable drawable5 = companion.getDrawable(context, R.drawable.__res_0x7f081149);
        this.e = drawable5;
        Drawable drawable6 = companion.getDrawable(context, R.drawable.__res_0x7f08114a);
        this.f = drawable6;
        this.g = new ArrayList();
        int iLIZIZ = C357840Dtj.LIZIZ(5);
        this.h = iLIZIZ;
        this.i = C357840Dtj.LIZIZ(4);
        if (drawable != null) {
            drawable.setBounds(0, 0, iLIZIZ, iLIZIZ);
        }
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, iLIZIZ, iLIZIZ);
        }
        if (drawable3 != null) {
            drawable3.setBounds(0, 0, iLIZIZ, iLIZIZ);
        }
        if (drawable4 != null) {
            drawable4.setBounds(0, 0, iLIZIZ, iLIZIZ);
        }
        if (drawable5 != null) {
            drawable5.setBounds(0, 0, iLIZIZ, iLIZIZ);
        }
        if (drawable6 != null) {
            drawable6.setBounds(0, 0, iLIZIZ, iLIZIZ);
        }
    }

    public final void LIZ(int i, int i2) {
        if (i >= 0 && i < i2) {
            int i3 = 0;
            if (i2 > 5) {
                if (i < 4) {
                    int i4 = i2 - 2;
                    while (i3 < i4) {
                        ((ArrayList) this.g).set(i3, this.b);
                        i3++;
                    }
                    ((ArrayList) this.g).set(i4, this.f);
                    ((ArrayList) this.g).set(i2 - 1, this.e);
                } else if (i < i2 - 2) {
                    ((ArrayList) this.g).set(0, this.c);
                    int i5 = i2 - 1;
                    for (int i6 = 1; i6 < i5; i6++) {
                        ((ArrayList) this.g).set(i6, this.b);
                    }
                    ((ArrayList) this.g).set(i5, this.e);
                } else {
                    ((ArrayList) this.g).set(0, this.c);
                    ((ArrayList) this.g).set(1, this.d);
                    int i7 = 2;
                    do {
                        ((ArrayList) this.g).set(i7, this.b);
                        i7++;
                    } while (i7 < i2);
                }
            } else {
                do {
                    ((ArrayList) this.g).set(i3, this.b);
                    i3++;
                } while (i3 < i2);
            }
            ((ArrayList) this.g).set(i, this.a);
            invalidate();
        }
    }
}
