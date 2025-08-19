package com.ss.android.ugc.aweme.views;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class RoundShadowLayout extends FrameLayout {
    public float[] a;
    public Paint b;
    public RectF c;
    public Path d;
    public float e;
    public int f;
    public float g;
    public float h;

    public float getShadowDx() {
        return this.g;
    }

    public float getShadowDy() {
        return this.h;
    }

    public float getShadowRadius() {
        return this.e;
    }

    public void setShadowDx(float f) {
        this.g = f;
    }

    public void setShadowDy(float f) {
        this.h = f;
        int width = getWidth();
        int height = getHeight();
        onSizeChanged(width, height, width, height);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.RoundShadowLayout", "com_ss_android_ugc_aweme_views_RoundShadowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public RoundShadowLayout(Context context, AttributeSet attributeSet) {
        float dimension;
        float dimension2;
        float dimension3;
        super(context, attributeSet, 0);
        float f = 0.0f;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0402ae, R.attr.__res_0x7f0402b3, R.attr.__res_0x7f04093b, R.attr.__res_0x7f040c12, R.attr.__res_0x7f040c1c, R.attr.__res_0x7f040c21, R.attr.__res_0x7f040c22, R.attr.__res_0x7f040e0b, R.attr.__res_0x7f040e0e});
            float dimension4 = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
            float dimension5 = typedArrayObtainStyledAttributes.getDimension(7, dimension4);
            dimension2 = typedArrayObtainStyledAttributes.getDimension(8, dimension4);
            dimension3 = typedArrayObtainStyledAttributes.getDimension(0, dimension4);
            dimension = typedArrayObtainStyledAttributes.getDimension(1, dimension4);
            this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
            this.f = typedArrayObtainStyledAttributes.getColor(3, -2005568139);
            this.g = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
            this.h = typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            f = dimension5;
        } else {
            dimension = 0.0f;
            dimension2 = 0.0f;
            dimension3 = 0.0f;
        }
        this.a = new float[]{f, f, dimension2, dimension2, dimension, dimension, dimension3, dimension3};
        this.c = new RectF();
        this.d = new Path();
        this.b = new Paint();
        int iAbs = (int) (this.e + Math.abs(this.g));
        int iAbs2 = (int) (this.e + Math.abs(this.h));
        setPadding(iAbs, iAbs2, iAbs, iAbs2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i > 0 && i2 > 0) {
            float f = this.e;
            if (f > 0.0f) {
                float f2 = this.g;
                float f3 = this.h;
                int i5 = this.f;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getResources().getDisplayMetrics(), i, i2, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                this.c.set(f, f, i - f, i2 - f);
                if (f3 > 0.0f) {
                    RectF rectF = this.c;
                    rectF.top += f3;
                    rectF.bottom -= f3;
                } else if (f3 < 0.0f) {
                    this.c.top += Math.abs(f3);
                    this.c.bottom -= Math.abs(f3);
                }
                if (f2 > 0.0f) {
                    RectF rectF2 = this.c;
                    rectF2.left += f2;
                    rectF2.right -= f2;
                } else if (f2 < 0.0f) {
                    this.c.left += Math.abs(f2);
                    this.c.right -= Math.abs(f2);
                }
                this.b.setAntiAlias(true);
                this.b.setStyle(Paint.Style.FILL);
                this.b.setColor(i5);
                if (!isInEditMode()) {
                    this.b.setShadowLayer(f, f2, f3, i5);
                }
                this.d.reset();
                this.d.addRoundRect(this.c, this.a, Path.Direction.CW);
                canvas.drawPath(this.d, this.b);
                setBackground(new BitmapDrawable(getResources(), bitmapCreateBitmap));
            }
        }
    }
}
