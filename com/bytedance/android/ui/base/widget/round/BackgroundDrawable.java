package com.bytedance.android.ui.base.widget.round;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BackgroundDrawable extends StateListDrawable {
    public final GradientDrawable a;
    public final GradientDrawable b;
    public final GradientDrawable c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f7309m;
    public int n;
    public int o;
    public int p;
    public float q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f7310t;
    public float u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;

    public final void invalidate() {
        LIZLLL();
        invalidateSelf();
    }

    public final boolean LIZ() {
        float f = this.r;
        if (f == this.s && f == this.u && f == this.f7310t) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (this.r <= 0.0f && this.s <= 0.0f && this.u <= 0.0f && this.f7310t <= 0.0f) {
            return false;
        }
        return true;
    }

    public final GradientDrawable.Orientation LIZIZ() {
        int i = this.p;
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            return GradientDrawable.Orientation.TOP_BOTTOM;
                        }
                        return GradientDrawable.Orientation.BL_TR;
                    }
                    return GradientDrawable.Orientation.TR_BL;
                }
                return GradientDrawable.Orientation.BR_TL;
            }
            return GradientDrawable.Orientation.TL_BR;
        }
        return GradientDrawable.Orientation.LEFT_RIGHT;
    }

    public final void LIZLLL() {
        boolean z;
        int i;
        int i2;
        int i3 = this.e;
        if (i3 != 0 && this.f != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.a.setColors(new int[]{i3, this.f});
            this.a.setOrientation(LIZIZ());
            if (LIZJ()) {
                if (LIZ()) {
                    this.a.setCornerRadius(this.r);
                } else {
                    GradientDrawable gradientDrawable = this.a;
                    float f = this.r;
                    float f2 = this.s;
                    float f3 = this.u;
                    float f4 = this.f7310t;
                    gradientDrawable.setCornerRadii(new float[]{f, f, f2, f2, f3, f3, f4, f4});
                }
            }
            int i4 = this.v;
            if (i4 >= 0 && (i2 = this.f7309m) != 0) {
                this.a.setStroke(i4, i2);
            }
            if (!this.w) {
                this.w = true;
                addState(new int[]{-16842919, -16842912}, this.a);
            }
        }
        int i5 = this.e;
        if (i5 != 0 && this.f != 0 && (((i = this.h) != 0 && this.i != 0) || this.n != 0)) {
            GradientDrawable gradientDrawable2 = this.b;
            int[] iArr = new int[2];
            if (i != 0) {
                i5 = i;
            }
            iArr[0] = i5;
            int i6 = this.i;
            if (i6 == 0) {
                i6 = this.f;
            }
            iArr[1] = i6;
            gradientDrawable2.setColors(iArr);
            this.b.setOrientation(LIZIZ());
            if (LIZJ()) {
                if (LIZ()) {
                    this.b.setCornerRadius(this.r);
                } else {
                    GradientDrawable gradientDrawable3 = this.b;
                    float f5 = this.r;
                    float f6 = this.s;
                    float f7 = this.u;
                    float f8 = this.f7310t;
                    gradientDrawable3.setCornerRadii(new float[]{f5, f5, f6, f6, f7, f7, f8, f8});
                }
            }
            int i7 = this.n;
            if (i7 == 0) {
                i7 = this.f7309m;
            }
            int i8 = this.v;
            if (i8 >= 0 && i7 != 0) {
                this.b.setStroke(i8, i7);
            }
            if (!this.x) {
                this.x = true;
                addState(new int[]{R.attr.state_pressed}, this.b);
            }
        }
        int i9 = this.e;
        if (i9 != 0 && this.f != 0) {
            int i10 = this.k;
            if ((i10 != 0 && this.l != 0) || this.o != 0) {
                GradientDrawable gradientDrawable4 = this.c;
                int[] iArr2 = new int[2];
                if (i10 != 0) {
                    i9 = i10;
                }
                iArr2[0] = i9;
                int i11 = this.l;
                if (i11 == 0) {
                    i11 = this.f;
                }
                iArr2[1] = i11;
                gradientDrawable4.setColors(iArr2);
                this.c.setOrientation(LIZIZ());
                if (LIZJ()) {
                    if (LIZ()) {
                        this.c.setCornerRadius(this.r);
                    } else {
                        GradientDrawable gradientDrawable5 = this.c;
                        float f9 = this.r;
                        float f10 = this.s;
                        float f11 = this.u;
                        float f12 = this.f7310t;
                        gradientDrawable5.setCornerRadii(new float[]{f9, f9, f10, f10, f11, f11, f12, f12});
                    }
                }
                int i12 = this.o;
                if (i12 == 0) {
                    i12 = this.f7309m;
                }
                int i13 = this.v;
                if (i13 >= 0 && i12 != 0) {
                    this.c.setStroke(i13, i12);
                }
                if (!this.y) {
                    this.y = true;
                    addState(new int[]{R.attr.state_checked}, this.c);
                }
            }
        }
    }

    public final BackgroundDrawable setCornerRadiusBL(float f) {
        this.f7310t = f;
        return this;
    }

    public final BackgroundDrawable setCornerRadiusBR(float f) {
        this.u = f;
        return this;
    }

    public final BackgroundDrawable setCornerRadiusTL(float f) {
        this.r = f;
        return this;
    }

    public final BackgroundDrawable setCornerRadiusTR(float f) {
        this.s = f;
        return this;
    }

    public final BackgroundDrawable setStrokeColor(int i) {
        this.f7309m = i;
        return this;
    }

    public final BackgroundDrawable setStrokeWidth(int i) {
        this.v = i;
        return this;
    }

    public final BackgroundDrawable setBgColor(int i) {
        this.d = i;
        this.e = i;
        this.f = i;
        return this;
    }

    public final BackgroundDrawable setCornerRadius(float f) {
        this.q = f;
        this.r = f;
        this.s = f;
        this.f7310t = f;
        this.u = f;
        return this;
    }

    public BackgroundDrawable(Context context, AttributeSet attributeSet, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new GradientDrawable();
        this.b = new GradientDrawable();
        this.c = new GradientDrawable();
        this.p = 2;
        float f = this.q;
        this.r = f;
        this.s = f;
        this.f7310t = f;
        this.u = f;
        this.v = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f040166, com.ss.android.ugc.aweme.R.attr.__res_0x7f040167, com.ss.android.ugc.aweme.R.attr.__res_0x7f040168, com.ss.android.ugc.aweme.R.attr.__res_0x7f040169, com.ss.android.ugc.aweme.R.attr.__res_0x7f04016a, com.ss.android.ugc.aweme.R.attr.__res_0x7f04016b, com.ss.android.ugc.aweme.R.attr.__res_0x7f04016c, com.ss.android.ugc.aweme.R.attr.__res_0x7f04016f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040175, com.ss.android.ugc.aweme.R.attr.__res_0x7f040177, com.ss.android.ugc.aweme.R.attr.__res_0x7f040179, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401f8, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401f9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401fa, com.ss.android.ugc.aweme.R.attr.__res_0x7f0401ff, com.ss.android.ugc.aweme.R.attr.__res_0x7f040200, com.ss.android.ugc.aweme.R.attr.__res_0x7f040201, com.ss.android.ugc.aweme.R.attr.__res_0x7f040209, com.ss.android.ugc.aweme.R.attr.__res_0x7f04020a});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            int color = typedArrayObtainStyledAttributes.getColor(0, this.d);
            this.d = color;
            this.e = typedArrayObtainStyledAttributes.getColor(8, color);
            this.f = typedArrayObtainStyledAttributes.getColor(7, this.d);
            int color2 = typedArrayObtainStyledAttributes.getColor(14, this.g);
            this.g = color2;
            this.h = typedArrayObtainStyledAttributes.getColor(16, color2);
            this.i = typedArrayObtainStyledAttributes.getColor(15, this.g);
            int color3 = typedArrayObtainStyledAttributes.getColor(11, this.j);
            this.j = color3;
            this.k = typedArrayObtainStyledAttributes.getColor(13, color3);
            this.l = typedArrayObtainStyledAttributes.getColor(12, this.j);
            this.f7309m = typedArrayObtainStyledAttributes.getColor(9, this.f7309m);
            this.n = typedArrayObtainStyledAttributes.getColor(18, this.n);
            this.o = typedArrayObtainStyledAttributes.getColor(17, this.o);
            this.p = typedArrayObtainStyledAttributes.getInt(1, this.p);
            this.v = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, this.v);
            float dimension = typedArrayObtainStyledAttributes.getDimension(2, this.q);
            this.q = dimension;
            this.r = typedArrayObtainStyledAttributes.getDimension(5, dimension);
            this.s = typedArrayObtainStyledAttributes.getDimension(6, this.q);
            this.f7310t = typedArrayObtainStyledAttributes.getDimension(3, this.q);
            this.u = typedArrayObtainStyledAttributes.getDimension(4, this.q);
            typedArrayObtainStyledAttributes.recycle();
            if (z) {
                LIZLLL();
            }
        }
    }
}
