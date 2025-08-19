package com.ss.android.ugc.aweme.tools.beauty.views;

import X.C0XFG;
import X.C1261570ipE;
import X.C822100W6r;
import X.C839200WpH;
import X.RunnableC839190WpG;
import Y.AUListenerS205S0100000_20;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CompoundButton;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.tools.beauty.views.SwitchButton;

/* loaded from: classes14.dex */
public class SwitchButton extends CompoundButton {
    public static final int[] p1 = {R.attr.state_checked, R.attr.state_enabled, R.attr.state_pressed};
    public static final int[] u1 = {-16842912, R.attr.state_enabled, R.attr.state_pressed};
    public RectF A;
    public Paint B;
    public boolean C;
    public boolean D;
    public boolean E;
    public ValueAnimator F;
    public float G;
    public RectF H;
    public int H0;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public float f13076J;
    public float K;
    public int L;
    public boolean L0;
    public int M;
    public Paint N;

    /* renamed from: O, reason: collision with root package name */
    public CharSequence f13077O;
    public CharSequence P;
    public boolean P0;
    public TextPaint Q;
    public Layout R;
    public Layout S;
    public float T;
    public float U;
    public int V;
    public boolean V0;
    public int W;
    public Drawable a;
    public Drawable b;
    public RunnableC839190WpG b1;
    public ColorStateList c;
    public ColorStateList d;
    public float e;
    public float f;
    public RectF g;
    public CompoundButton.OnCheckedChangeListener g1;
    public float h;
    public long i;
    public boolean j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f13078m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f13079t;
    public Drawable u;
    public Drawable v;
    public RectF w;
    public RectF x;
    public RectF y;
    public RectF z;

    public float getThumbHeight() {
        return this.f13078m;
    }

    public float getThumbWidth() {
        return this.l;
    }

    private float getProgress() {
        return this.G;
    }

    public long getAnimationDuration() {
        return this.i;
    }

    public ColorStateList getBackColor() {
        return this.c;
    }

    public Drawable getBackDrawable() {
        return this.b;
    }

    public float getBackRadius() {
        return this.f;
    }

    public CharSequence getTextOff() {
        return this.P;
    }

    public CharSequence getTextOn() {
        return this.f13077O;
    }

    public ColorStateList getThumbColor() {
        return this.d;
    }

    public Drawable getThumbDrawable() {
        return this.a;
    }

    public RectF getThumbMargin() {
        return this.g;
    }

    public float getThumbRadius() {
        return this.e;
    }

    public float getThumbRangeRatio() {
        return this.h;
    }

    public int getTintColor() {
        return this.k;
    }

    private boolean getStatusBasedOnPos() {
        if (getProgress() > 0.5f) {
            return true;
        }
        return false;
    }

    public PointF getBackSizeF() {
        return new PointF(this.x.width(), this.x.height());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.f13077O;
        savedState.b = this.P;
        return savedState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int[] iArr;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        super.drawableStateChanged();
        if (!this.C && (colorStateList2 = this.d) != null) {
            this.p = colorStateList2.getColorForState(getDrawableState(), this.p);
        } else {
            setDrawableState(this.a);
        }
        boolean zIsChecked = isChecked();
        int[] iArr2 = u1;
        int[] iArr3 = p1;
        if (zIsChecked) {
            iArr = iArr2;
        } else {
            iArr = iArr3;
        }
        ColorStateList textColors = getTextColors();
        if (textColors != null) {
            int defaultColor = textColors.getDefaultColor();
            this.s = textColors.getColorForState(iArr3, defaultColor);
            this.f13079t = textColors.getColorForState(iArr2, defaultColor);
        }
        if (!this.D && (colorStateList = this.c) != null) {
            int colorForState = colorStateList.getColorForState(getDrawableState(), this.q);
            this.q = colorForState;
            this.r = this.c.getColorForState(iArr, colorForState);
            return;
        }
        Drawable drawable = this.b;
        if ((drawable instanceof StateListDrawable) && this.j) {
            drawable.setState(iArr);
            this.v = this.b.getCurrent().mutate();
        } else {
            this.v = null;
        }
        setDrawableState(this.b);
        Drawable drawable2 = this.b;
        if (drawable2 == null) {
            return;
        }
        this.u = drawable2.getCurrent().mutate();
    }

    public final void LJ() {
        int i;
        float paddingTop;
        float paddingLeft;
        if (this.l != 0 && (i = this.f13078m) != 0 && this.n != 0 && this.o != 0) {
            if (this.e == -1.0f) {
                this.e = Math.min(r3, i) / 2.0f;
            }
            if (this.f == -1.0f) {
                this.f = Math.min(this.n, this.o) / 2.0f;
            }
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            int iCeil = (int) Math.ceil((this.n - Math.min(0.0f, this.g.left)) - Math.min(0.0f, this.g.right));
            if (measuredHeight <= ((int) Math.ceil((this.o - Math.min(0.0f, this.g.top)) - Math.min(0.0f, this.g.bottom)))) {
                paddingTop = getPaddingTop() + Math.max(0.0f, this.g.top);
            } else {
                paddingTop = (((measuredHeight - r2) + 1) / 2.0f) + getPaddingTop() + Math.max(0.0f, this.g.top);
            }
            if (measuredWidth <= this.n) {
                paddingLeft = getPaddingLeft() + Math.max(0.0f, this.g.left);
            } else {
                paddingLeft = (((measuredWidth - iCeil) + 1) / 2.0f) + getPaddingLeft() + Math.max(0.0f, this.g.left);
            }
            this.w.set(paddingLeft, paddingTop, this.l + paddingLeft, this.f13078m + paddingTop);
            RectF rectF = this.w;
            float f = rectF.left;
            RectF rectF2 = this.g;
            float f2 = f - rectF2.left;
            RectF rectF3 = this.x;
            float f3 = rectF.top;
            float f4 = rectF2.top;
            rectF3.set(f2, f3 - f4, this.n + f2, (f3 - f4) + this.o);
            RectF rectF4 = this.y;
            RectF rectF5 = this.w;
            rectF4.set(rectF5.left, 0.0f, (this.x.right - this.g.right) - rectF5.width(), 0.0f);
            this.f = Math.min(Math.min(this.x.width(), this.x.height()) / 2.0f, this.f);
            Drawable drawable = this.b;
            if (drawable != null) {
                RectF rectF6 = this.x;
                drawable.setBounds((int) rectF6.left, (int) rectF6.top, (int) Math.ceil(rectF6.right), (int) Math.ceil(this.x.bottom));
            }
            if (this.R != null) {
                RectF rectF7 = this.x;
                float fWidth = (rectF7.left + (((((rectF7.width() + this.V) - this.l) - this.g.right) - this.R.getWidth()) / 2.0f)) - this.H0;
                RectF rectF8 = this.x;
                float fHeight = rectF8.top + ((rectF8.height() - this.R.getHeight()) / 2.0f);
                this.z.set(fWidth, fHeight, this.R.getWidth() + fWidth, this.R.getHeight() + fHeight);
            }
            if (this.S != null) {
                RectF rectF9 = this.x;
                float fWidth2 = ((rectF9.right - (((((rectF9.width() + this.V) - this.l) - this.g.left) - this.S.getWidth()) / 2.0f)) - this.S.getWidth()) + this.H0;
                RectF rectF10 = this.x;
                float fHeight2 = rectF10.top + ((rectF10.height() - this.S.getHeight()) / 2.0f);
                this.A.set(fWidth2, fHeight2, this.S.getWidth() + fWidth2, this.S.getHeight() + fHeight2);
            }
            this.P0 = true;
        }
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.0X3g
            @Override // android.os.Parcelable.Creator
            public final SwitchButton.SavedState[] newArray(int i) {
                return new SwitchButton.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final SwitchButton.SavedState createFromParcel(Parcel parcel) {
                return new SwitchButton.SavedState(parcel);
            }
        };
        public CharSequence a;
        public CharSequence b;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.a, parcel, i);
            TextUtils.writeToParcel(this.b, parcel, i);
        }
    }

    public void setAnimationDuration(long j) {
        this.i = j;
    }

    public void setFadeBack(boolean z) {
        this.j = z;
    }

    public void setDrawDebugRect(boolean z) {
        this.E = z;
        invalidate();
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        LIZIZ(this, onCheckedChangeListener);
        this.g1 = onCheckedChangeListener;
    }

    private void setDrawableState(Drawable drawable) {
        if (drawable != null) {
            drawable.setState(getDrawableState());
            invalidate();
        }
    }

    public void setBackColor(ColorStateList colorStateList) {
        this.c = colorStateList;
        if (colorStateList != null) {
            setBackDrawable(null);
        }
        invalidate();
    }

    public void setBackColorRes(int i) {
        setBackColor(ContextCompat.getColorStateList(getContext(), i));
    }

    public void setBackDrawableRes(int i) {
        setBackDrawable(ContextCompat.getDrawable(getContext(), i));
    }

    public void setBackRadius(float f) {
        this.f = f;
        if (!this.D) {
            invalidate();
        }
    }

    public void setTextAdjust(int i) {
        this.H0 = i;
        this.P0 = false;
        requestLayout();
        invalidate();
    }

    public void setTextExtra(int i) {
        this.W = i;
        this.P0 = false;
        requestLayout();
        invalidate();
    }

    public void setTextThumbInset(int i) {
        this.V = i;
        this.P0 = false;
        requestLayout();
        invalidate();
    }

    public void setThumbColor(ColorStateList colorStateList) {
        this.d = colorStateList;
        if (colorStateList != null) {
            setThumbDrawable(null);
        }
        invalidate();
    }

    public void setThumbColorRes(int i) {
        setThumbColor(ContextCompat.getColorStateList(getContext(), i));
    }

    public void setThumbDrawableRes(int i) {
        setThumbDrawable(ContextCompat.getDrawable(getContext(), i));
    }

    public void setThumbRadius(float f) {
        this.e = f;
        if (!this.C) {
            invalidate();
        }
    }

    public void setThumbRangeRatio(float f) {
        this.h = f;
        this.P0 = false;
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b A[PHI: r1
      0x000b: PHI (r1v1 float) = (r1v0 float), (r1v2 float) binds: [B:3:0x0004, B:5:0x0009] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void setProgress(float r3) {
        /*
            r2 = this;
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto Lb
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto Lc
        Lb:
            r3 = r1
        Lc:
            r2.G = r3
            r2.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.beauty.views.SwitchButton.setProgress(float):void");
    }

    public void setBackDrawable(Drawable drawable) {
        boolean z;
        this.b = drawable;
        if (drawable != null) {
            z = true;
        } else {
            z = false;
        }
        this.D = z;
        refreshDrawableState();
        this.P0 = false;
        requestLayout();
        invalidate();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        if (isChecked() != z) {
            LIZJ(z);
        }
        if (this.L0) {
            setCheckedImmediatelyNoEvent(z);
        } else {
            super.setChecked(z);
        }
    }

    public void setCheckedImmediately(boolean z) {
        float f;
        super.setChecked(z);
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.F.cancel();
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        setProgress(f);
        invalidate();
    }

    public void setCheckedImmediatelyNoEvent(boolean z) {
        if (this.g1 == null) {
            setCheckedImmediately(z);
            return;
        }
        LIZIZ(this, null);
        setCheckedImmediately(z);
        LIZIZ(this, this.g1);
    }

    public void setCheckedNoEvent(boolean z) {
        if (this.g1 == null) {
            setChecked(z);
            return;
        }
        LIZIZ(this, null);
        setChecked(z);
        LIZIZ(this, this.g1);
    }

    public void setThumbDrawable(Drawable drawable) {
        boolean z;
        this.a = drawable;
        if (drawable != null) {
            z = true;
        } else {
            z = false;
        }
        this.C = z;
        refreshDrawableState();
        this.P0 = false;
        requestLayout();
        invalidate();
    }

    public void setTintColor(int i) {
        this.k = i;
        this.d = C839200WpH.LIZIZ(i);
        this.c = C839200WpH.LIZ(this.k);
        this.D = false;
        this.C = false;
        refreshDrawableState();
        invalidate();
    }

    public final void LIZJ(boolean z) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator == null) {
            return;
        }
        if (valueAnimator.isRunning()) {
            this.F.cancel();
        }
        this.F.setDuration(this.i);
        if (z) {
            this.F.setFloatValues(this.G, 1.0f);
        } else {
            this.F.setFloatValues(this.G, 0.0f);
        }
        this.F.start();
    }

    public final Layout LIZLLL(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT > 23) {
            return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.Q, (int) Math.ceil(Layout.getDesiredWidth(charSequence, r4))).setAlignment(Layout.Alignment.ALIGN_CENTER).setLineSpacing(1.1f, 0.0f).setIncludePad(false).build();
        }
        return null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        CharSequence charSequence = savedState.a;
        CharSequence charSequence2 = savedState.b;
        this.f13077O = charSequence;
        this.P = charSequence2;
        this.R = null;
        this.S = null;
        this.P0 = false;
        requestLayout();
        invalidate();
        this.L0 = true;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.L0 = false;
    }

    public void setThumbMargin(RectF rectF) {
        if (rectF == null) {
            this.g.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.P0 = false;
            requestLayout();
            return;
        }
        this.g.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
        this.P0 = false;
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2  */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0WpG] */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.beauty.views.SwitchButton.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        Layout layout;
        RectF rectF;
        RectF rectF2;
        float progress;
        int i3;
        Drawable drawable;
        Drawable drawable2;
        super.onDraw(canvas);
        if (!this.P0) {
            LJ();
        }
        if (!this.P0) {
            return;
        }
        if (this.D) {
            if (this.j && this.u != null && this.v != null) {
                if (isChecked()) {
                    drawable = this.u;
                } else {
                    drawable = this.v;
                }
                if (isChecked()) {
                    drawable2 = this.v;
                } else {
                    drawable2 = this.u;
                }
                int progress2 = (int) (getProgress() * 255.0f);
                drawable.setAlpha(progress2);
                drawable.draw(canvas);
                drawable2.setAlpha(255 - progress2);
                drawable2.draw(canvas);
            } else {
                this.b.setAlpha(255);
                this.b.draw(canvas);
            }
        } else if (this.j) {
            if (isChecked()) {
                i = this.q;
            } else {
                i = this.r;
            }
            if (isChecked()) {
                i2 = this.r;
            } else {
                i2 = this.q;
            }
            int progress3 = (int) (getProgress() * 255.0f);
            this.B.setARGB((Color.alpha(i) * progress3) / 255, Color.red(i), Color.green(i), Color.blue(i));
            RectF rectF3 = this.x;
            float f = this.f;
            canvas.drawRoundRect(rectF3, f, f, this.B);
            this.B.setARGB((Color.alpha(i2) * (255 - progress3)) / 255, Color.red(i2), Color.green(i2), Color.blue(i2));
            RectF rectF4 = this.x;
            float f2 = this.f;
            canvas.drawRoundRect(rectF4, f2, f2, this.B);
            this.B.setAlpha(255);
        } else {
            this.B.setColor(this.q);
            RectF rectF5 = this.x;
            float f3 = this.f;
            canvas.drawRoundRect(rectF5, f3, f3, this.B);
        }
        if (getProgress() > 0.5d) {
            layout = this.R;
        } else {
            layout = this.S;
        }
        if (getProgress() > 0.5d) {
            rectF = this.z;
        } else {
            rectF = this.A;
        }
        if (layout != null && rectF != null) {
            if (getProgress() < 0.25d) {
                progress = 1.0f - (getProgress() * 4.0f);
            } else {
                progress = 0.0f;
            }
            if (getProgress() >= 0.75d) {
                progress = (getProgress() * 4.0f) - 3.0f;
            }
            int i4 = (int) (progress * 255.0f);
            if (getProgress() > 0.5d) {
                i3 = this.s;
            } else {
                i3 = this.f13079t;
            }
            layout.getPaint().setARGB((Color.alpha(i3) * i4) / 255, Color.red(i3), Color.green(i3), Color.blue(i3));
            canvas.save();
            canvas.translate(rectF.left, rectF.top);
            layout.draw(canvas);
            canvas.restore();
        }
        this.H.set(this.w);
        this.H.offset(this.G * this.y.width(), 0.0f);
        if (this.C) {
            Drawable drawable3 = this.a;
            RectF rectF6 = this.H;
            drawable3.setBounds((int) rectF6.left, (int) rectF6.top, (int) Math.ceil(rectF6.right), (int) Math.ceil(this.H.bottom));
            this.a.draw(canvas);
        } else {
            this.B.setColor(this.p);
            RectF rectF7 = this.H;
            float f4 = this.e;
            canvas.drawRoundRect(rectF7, f4, f4, this.B);
        }
        if (this.E) {
            this.N.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#AA0000"));
            canvas.drawRect(this.x, this.N);
            this.N.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0000FF"));
            canvas.drawRect(this.H, this.N);
            this.N.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"));
            RectF rectF8 = this.y;
            float f5 = rectF8.left;
            float f6 = this.w.top;
            canvas.drawLine(f5, f6, rectF8.right, f6, this.N);
            this.N.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00CC00"));
            if (getProgress() > 0.5d) {
                rectF2 = this.z;
            } else {
                rectF2 = this.A;
            }
            canvas.drawRect(rectF2, this.N);
        }
    }

    public static /* synthetic */ void LIZ(SwitchButton switchButton, ValueAnimator valueAnimator) {
        switchButton.getClass();
        switchButton.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static void LIZIZ(CompoundButton compoundButton, CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        if (C1261570ipE.LIZIZ()) {
            onCheckedChangeListener = new C0XFG(onCheckedChangeListener);
        }
        super.setOnCheckedChangeListener(new C822100W6r(onCheckedChangeListener));
    }

    public SwitchButton(Context context, AttributeSet attributeSet) {
        int integer;
        float f;
        float dimension;
        float dimension2;
        String string;
        String string2;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        int color;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        float dimension3;
        Drawable drawable;
        float dimension4;
        float dimension5;
        Drawable drawable2;
        float dimension6;
        boolean z;
        float dimension7;
        float dimension8;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        TypedArray typedArrayObtainStyledAttributes;
        TypedArray typedArrayObtainStyledAttributes2;
        super(context, attributeSet);
        this.L = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.M = ViewConfiguration.getPressedStateDuration() + ViewConfiguration.getTapTimeout();
        this.B = new Paint(1);
        Paint paint = new Paint(1);
        this.N = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.N.setStrokeWidth(getResources().getDisplayMetrics().density);
        this.Q = getPaint();
        this.w = new RectF();
        this.x = new RectF();
        this.y = new RectF();
        this.g = new RectF();
        this.z = new RectF();
        this.A = new RectF();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 0.0f).setDuration(250L);
        this.F = duration;
        duration.setInterpolator(new AccelerateDecelerateInterpolator());
        this.F.addUpdateListener(new AUListenerS205S0100000_20(this, 103));
        this.H = new RectF();
        float f2 = getResources().getDisplayMetrics().density * 2.0f;
        if (attributeSet != null && (typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f0407a6, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407a7, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407a8, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407a9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407aa, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407ab, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407ac, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407ad, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407ae, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407af, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407b0, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407b1, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407b2, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407b3, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407b4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407b5, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407b6, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407b7, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407b8, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407b9, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407ba, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407bb})) != null) {
            drawable2 = typedArrayObtainStyledAttributes2.getDrawable(11);
            colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(10);
            float dimension9 = typedArrayObtainStyledAttributes2.getDimension(13, f2);
            dimension4 = typedArrayObtainStyledAttributes2.getDimension(15, dimension9);
            dimension8 = typedArrayObtainStyledAttributes2.getDimension(16, dimension9);
            dimension3 = typedArrayObtainStyledAttributes2.getDimension(17, dimension9);
            dimension7 = typedArrayObtainStyledAttributes2.getDimension(14, dimension9);
            dimension5 = typedArrayObtainStyledAttributes2.getDimension(20, 0.0f);
            dimension6 = typedArrayObtainStyledAttributes2.getDimension(12, 0.0f);
            dimension2 = typedArrayObtainStyledAttributes2.getDimension(18, -1.0f);
            dimension = typedArrayObtainStyledAttributes2.getDimension(3, -1.0f);
            drawable = typedArrayObtainStyledAttributes2.getDrawable(2);
            colorStateList2 = typedArrayObtainStyledAttributes2.getColorStateList(1);
            f = typedArrayObtainStyledAttributes2.getFloat(19, 1.8f);
            integer = typedArrayObtainStyledAttributes2.getInteger(0, 250);
            z = typedArrayObtainStyledAttributes2.getBoolean(4, true);
            color = typedArrayObtainStyledAttributes2.getColor(21, 0);
            string = typedArrayObtainStyledAttributes2.getString(8);
            string2 = typedArrayObtainStyledAttributes2.getString(7);
            dimensionPixelSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(9, 0);
            dimensionPixelSize2 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(6, 0);
            dimensionPixelSize3 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(5, 0);
            typedArrayObtainStyledAttributes2.recycle();
        } else {
            integer = 250;
            f = 1.8f;
            dimension = -1.0f;
            dimension2 = -1.0f;
            string = null;
            string2 = null;
            dimensionPixelSize = 0;
            dimensionPixelSize2 = 0;
            dimensionPixelSize3 = 0;
            color = 0;
            colorStateList = null;
            colorStateList2 = null;
            dimension3 = 0.0f;
            drawable = null;
            dimension4 = 0.0f;
            dimension5 = 0.0f;
            drawable2 = null;
            dimension6 = 0.0f;
            z = true;
            dimension7 = 0.0f;
            dimension8 = 0.0f;
        }
        if (attributeSet != null && (typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.focusable, R.attr.clickable})) != null) {
            z2 = true;
            boolean z5 = typedArrayObtainStyledAttributes.getBoolean(0, true);
            boolean z6 = typedArrayObtainStyledAttributes.getBoolean(1, z5);
            setFocusable(z5);
            setClickable(z6);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            z2 = true;
            setFocusable(true);
            setClickable(true);
        }
        this.f13077O = string;
        this.P = string2;
        this.V = dimensionPixelSize;
        this.W = dimensionPixelSize2;
        this.H0 = dimensionPixelSize3;
        this.a = drawable2;
        this.d = colorStateList;
        if (drawable2 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.C = z3;
        this.k = color;
        if (color == 0) {
            Context context2 = getContext();
            TypedValue typedValue = new TypedValue();
            if (context2.getTheme().resolveAttribute(R.attr.colorAccent, typedValue, z2)) {
                i = typedValue.data;
            } else {
                i = 3309506;
            }
            this.k = i;
        }
        if (!this.C && this.d == null) {
            ColorStateList colorStateListLIZIZ = C839200WpH.LIZIZ(this.k);
            this.d = colorStateListLIZIZ;
            this.p = colorStateListLIZIZ.getDefaultColor();
        }
        this.l = (int) Math.ceil(dimension5);
        this.f13078m = (int) Math.ceil(dimension6);
        this.b = drawable;
        this.c = colorStateList2;
        if (drawable != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.D = z4;
        if (!z4 && colorStateList2 == null) {
            ColorStateList colorStateListLIZ = C839200WpH.LIZ(this.k);
            this.c = colorStateListLIZ;
            int defaultColor = colorStateListLIZ.getDefaultColor();
            this.q = defaultColor;
            this.r = this.c.getColorForState(p1, defaultColor);
        }
        this.g.set(dimension4, dimension3, dimension8, dimension7);
        this.h = this.g.width() >= 0.0f ? Math.max(f, 1.0f) : f;
        this.e = dimension2;
        this.f = dimension;
        long j = integer;
        this.i = j;
        this.j = z;
        this.F.setDuration(j);
        if (isChecked()) {
            setProgress(1.0f);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        float width;
        float width2;
        float height;
        float height2;
        if (this.R == null && !TextUtils.isEmpty(this.f13077O)) {
            this.R = LIZLLL(this.f13077O);
        }
        if (this.S == null && !TextUtils.isEmpty(this.P)) {
            this.S = LIZLLL(this.P);
        }
        Layout layout = this.R;
        if (layout != null) {
            width = layout.getWidth();
        } else {
            width = 0.0f;
        }
        Layout layout2 = this.S;
        if (layout2 != null) {
            width2 = layout2.getWidth();
        } else {
            width2 = 0.0f;
        }
        if (width == 0.0f && width2 == 0.0f) {
            this.T = 0.0f;
        } else {
            this.T = Math.max(width, width2);
        }
        Layout layout3 = this.R;
        if (layout3 != null) {
            height = layout3.getHeight();
        } else {
            height = 0.0f;
        }
        Layout layout4 = this.S;
        if (layout4 != null) {
            height2 = layout4.getHeight();
        } else {
            height2 = 0.0f;
        }
        if (height == 0.0f && height2 == 0.0f) {
            this.U = 0.0f;
        } else {
            this.U = Math.max(height, height2);
        }
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        if (this.l == 0 && this.C) {
            this.l = this.a.getIntrinsicWidth();
        }
        int iCeil = (int) Math.ceil(this.T);
        if (this.h == 0.0f) {
            this.h = 1.8f;
        }
        if (mode == 1073741824) {
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            if (this.l != 0) {
                int iCeil2 = (int) Math.ceil(r0 * this.h);
                int i3 = this.W + iCeil;
                int i4 = iCeil2 - this.l;
                RectF rectF = this.g;
                int iCeil3 = i3 - (i4 + ((int) Math.ceil(Math.max(rectF.left, rectF.right))));
                float f = iCeil2;
                RectF rectF2 = this.g;
                int iCeil4 = (int) Math.ceil(rectF2.left + f + rectF2.right + Math.max(iCeil3, 0));
                this.n = iCeil4;
                if (iCeil4 < 0) {
                    this.l = 0;
                }
                if (f + Math.max(this.g.left, 0.0f) + Math.max(this.g.right, 0.0f) + Math.max(iCeil3, 0) > paddingLeft) {
                    this.l = 0;
                }
            }
            int iCeil5 = (int) Math.ceil((((size - getPaddingLeft()) - getPaddingRight()) - Math.max(this.g.left, 0.0f)) - Math.max(this.g.right, 0.0f));
            if (iCeil5 < 0) {
                this.l = 0;
                this.n = 0;
            } else {
                float f2 = iCeil5;
                this.l = (int) Math.ceil(f2 / this.h);
                RectF rectF3 = this.g;
                int iCeil6 = (int) Math.ceil(f2 + rectF3.left + rectF3.right);
                this.n = iCeil6;
                if (iCeil6 < 0) {
                    this.l = 0;
                    this.n = 0;
                } else {
                    int i5 = iCeil + this.W;
                    int i6 = iCeil5 - this.l;
                    RectF rectF4 = this.g;
                    int iCeil7 = i5 - (i6 + ((int) Math.ceil(Math.max(rectF4.left, rectF4.right))));
                    if (iCeil7 > 0) {
                        this.l -= iCeil7;
                    }
                    if (this.l < 0) {
                        this.l = 0;
                        this.n = 0;
                    }
                }
            }
        } else {
            if (this.l == 0) {
                this.l = (int) Math.ceil(getResources().getDisplayMetrics().density * 20.0f);
            }
            if (this.h == 0.0f) {
                this.h = 1.8f;
            }
            int iCeil8 = (int) Math.ceil(this.l * this.h);
            float f3 = iCeil + this.W;
            float f4 = iCeil8 - this.l;
            RectF rectF5 = this.g;
            int iCeil9 = (int) Math.ceil(f3 - ((f4 + Math.max(rectF5.left, rectF5.right)) + this.V));
            float f5 = iCeil8;
            RectF rectF6 = this.g;
            int iCeil10 = (int) Math.ceil(rectF6.left + f5 + rectF6.right + Math.max(0, iCeil9));
            this.n = iCeil10;
            if (iCeil10 < 0) {
                this.l = 0;
                this.n = 0;
            } else {
                int iCeil11 = (int) Math.ceil(f5 + Math.max(0.0f, this.g.left) + Math.max(0.0f, this.g.right) + Math.max(0, iCeil9));
                size = Math.max(iCeil11, getPaddingLeft() + iCeil11 + getPaddingRight());
            }
        }
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (this.f13078m == 0 && this.C) {
            this.f13078m = this.a.getIntrinsicHeight();
        }
        if (mode2 == 1073741824) {
            if (this.f13078m != 0) {
                RectF rectF7 = this.g;
                this.o = (int) Math.ceil(r0 + rectF7.top + rectF7.bottom);
                this.o = (int) Math.ceil(Math.max(r2, this.U));
                if ((((r2 + getPaddingTop()) + getPaddingBottom()) - Math.min(0.0f, this.g.top)) - Math.min(0.0f, this.g.bottom) > size2) {
                    this.f13078m = 0;
                }
            }
            int iCeil12 = (int) Math.ceil(((size2 - getPaddingTop()) - getPaddingBottom()) + Math.min(0.0f, this.g.top) + Math.min(0.0f, this.g.bottom));
            this.o = iCeil12;
            if (iCeil12 < 0) {
                this.o = 0;
                this.f13078m = 0;
            } else {
                RectF rectF8 = this.g;
                int iCeil13 = (int) Math.ceil((iCeil12 - rectF8.top) - rectF8.bottom);
                this.f13078m = iCeil13;
                if (iCeil13 < 0) {
                    this.o = 0;
                    this.f13078m = 0;
                }
            }
        } else {
            if (this.f13078m == 0) {
                this.f13078m = (int) Math.ceil(getResources().getDisplayMetrics().density * 20.0f);
            }
            float f6 = this.f13078m;
            RectF rectF9 = this.g;
            int iCeil14 = (int) Math.ceil(f6 + rectF9.top + rectF9.bottom);
            this.o = iCeil14;
            if (iCeil14 < 0) {
                this.o = 0;
                this.f13078m = 0;
            } else {
                int iCeil15 = (int) Math.ceil(this.U - iCeil14);
                if (iCeil15 > 0) {
                    this.o += iCeil15;
                    this.f13078m += iCeil15;
                }
                int iMax = Math.max(this.f13078m, this.o);
                size2 = Math.max(Math.max(iMax, getPaddingTop() + iMax + getPaddingBottom()), getSuggestedMinimumHeight());
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 || i2 != i4) {
            LJ();
        }
    }
}
