package com.bytedance.ies.ugc.aweme.classroom.ui.view.rounded;

import X.C048T;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class RoundChildFrameLayout extends FrameLayout {
    public final RectF a;
    public final Path b;
    public final Rect c;
    public Paint d;
    public boolean e;
    public int f;
    public int g;
    public boolean h;
    public final float[] i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f7647m;
    public int n;
    public boolean o;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ() {
        if (!this.e) {
            return;
        }
        this.b.reset();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0) {
                this.o = false;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(childAt, this.c);
                if (childAt instanceof C048T) {
                    ((C048T) childAt).LIZ();
                }
                Rect rect = this.c;
                rect.left += this.j;
                rect.top += this.k;
                rect.right -= this.l;
                rect.bottom -= this.f7647m;
                this.a.set(rect);
                this.b.addRoundRect(this.a, this.i, Path.Direction.CW);
                return;
            }
        }
        this.o = true;
    }

    public void setEnableRoundCorner(boolean z) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        invalidate();
    }

    public void setRoundType(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        invalidate();
    }

    public void setLeftBottomRadius(int i) {
        float[] fArr = this.i;
        float f = i;
        if (fArr[6] == f && fArr[7] == f) {
            return;
        }
        fArr[6] = f;
        fArr[7] = f;
        this.h = true;
        LIZ();
        invalidate();
    }

    public void setLeftTopRadius(int i) {
        float[] fArr = this.i;
        float f = i;
        if (fArr[0] == f && fArr[1] == f) {
            return;
        }
        fArr[0] = f;
        fArr[1] = f;
        this.h = true;
        LIZ();
        invalidate();
    }

    public void setOverlayColor(int i) {
        if (this.n == i) {
            return;
        }
        this.n = i;
        Paint paint = this.d;
        if (paint != null) {
            paint.setColor(i);
        }
        invalidate();
    }

    public void setRightBottomRadius(int i) {
        float[] fArr = this.i;
        float f = i;
        if (fArr[4] == f && fArr[5] == f) {
            return;
        }
        fArr[4] = f;
        fArr[5] = f;
        this.h = true;
        LIZ();
        invalidate();
    }

    public void setRightTopRadius(int i) {
        float[] fArr = this.i;
        float f = i;
        if (fArr[2] == f && fArr[3] == f) {
            return;
        }
        fArr[2] = f;
        fArr[3] = f;
        this.h = true;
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.ui.v.rou9.rou10", "com_bytedance_ies_ugc_aweme_classroom_ui_view_rounded_RoundChildFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setRoundMargin(int i) {
        boolean z;
        if (this.j != i) {
            this.j = i;
            z = true;
        } else {
            z = false;
        }
        if (this.k != i) {
            this.k = i;
            z = true;
        }
        if (this.l != i) {
            this.l = i;
            z = true;
        }
        if (this.f7647m != i) {
            this.f7647m = i;
        } else if (!z) {
            return;
        }
        LIZ();
        invalidate();
    }

    public void setRoundRadius(int i) {
        if (this.g == i) {
            return;
        }
        this.g = i;
        this.h = true;
        float[] fArr = this.i;
        float f = i;
        fArr[0] = f;
        fArr[1] = f;
        fArr[2] = f;
        fArr[3] = f;
        fArr[4] = f;
        fArr[5] = f;
        fArr[6] = f;
        fArr[7] = f;
        LIZ();
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        try {
            if (this.e && this.h && !this.o) {
                int iSave = canvas.save();
                int i = this.f;
                if (i == 1) {
                    this.b.setFillType(Path.FillType.EVEN_ODD);
                    canvas.clipPath(this.b);
                    super.dispatchDraw(canvas);
                } else if (i == 2) {
                    super.dispatchDraw(canvas);
                    if (this.n != 0) {
                        if (this.d == null) {
                            Paint paint = new Paint(1);
                            this.d = paint;
                            paint.setColor(this.n);
                            this.d.setStyle(Paint.Style.FILL);
                        }
                        this.b.setFillType(Path.FillType.INVERSE_EVEN_ODD);
                        canvas.drawPath(this.b, this.d);
                    }
                }
                canvas.restoreToCount(iSave);
                return;
            }
            super.dispatchDraw(canvas);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.ui.v.rou9.rou10", "dis2dra", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public RoundChildFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new RectF();
        this.b = new Path();
        this.c = new Rect();
        this.e = true;
        this.h = false;
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.i = fArr;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04081b, R.attr.__res_0x7f04082f, R.attr.__res_0x7f040af5, R.attr.__res_0x7f040b0e, R.attr.__res_0x7f040b30, R.attr.__res_0x7f040b31, R.attr.__res_0x7f040b32, R.attr.__res_0x7f040b33, R.attr.__res_0x7f040b34, R.attr.__res_0x7f040b35, R.attr.__res_0x7f040b36, R.attr.__res_0x7f040b38}, 0, 0);
        this.f = typedArrayObtainStyledAttributes.getInt(11, 1);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, Integer.MIN_VALUE);
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            this.g = dimensionPixelSize;
            float f = dimensionPixelSize;
            fArr[0] = f;
            fArr[1] = f;
            fArr[2] = f;
            fArr[3] = f;
            fArr[4] = f;
            fArr[5] = f;
            fArr[6] = f;
            fArr[7] = f;
            this.h = true;
        } else {
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
            int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
            if (dimensionPixelSize4 > 0 || dimensionPixelSize2 > 0 || dimensionPixelSize5 > 0 || dimensionPixelSize3 > 0) {
                this.h = true;
                float f2 = dimensionPixelSize2;
                fArr[0] = f2;
                fArr[1] = f2;
                float f3 = dimensionPixelSize3;
                fArr[2] = f3;
                fArr[3] = f3;
                float f4 = dimensionPixelSize5;
                fArr[4] = f4;
                fArr[5] = f4;
                float f5 = dimensionPixelSize4;
                fArr[6] = f5;
                fArr[7] = f5;
            }
        }
        int dimensionPixelSize6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, Integer.MIN_VALUE);
        if (dimensionPixelSize6 != Integer.MIN_VALUE) {
            this.f7647m = dimensionPixelSize6;
            this.l = dimensionPixelSize6;
            this.k = dimensionPixelSize6;
            this.j = dimensionPixelSize6;
        }
        int dimensionPixelSize7 = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, Integer.MIN_VALUE);
        if (dimensionPixelSize7 != Integer.MIN_VALUE) {
            this.j = dimensionPixelSize7;
        }
        int dimensionPixelSize8 = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, Integer.MIN_VALUE);
        if (dimensionPixelSize8 != Integer.MIN_VALUE) {
            this.k = dimensionPixelSize8;
        }
        int dimensionPixelSize9 = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, Integer.MIN_VALUE);
        if (dimensionPixelSize9 != Integer.MIN_VALUE) {
            this.l = dimensionPixelSize9;
        }
        int dimensionPixelSize10 = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, Integer.MIN_VALUE);
        if (dimensionPixelSize10 != Integer.MIN_VALUE) {
            this.f7647m = dimensionPixelSize10;
        }
        this.n = typedArrayObtainStyledAttributes.getColor(9, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        LIZ();
    }
}
