package com.ixigua.commonui.uikit.basic;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.drawable.AutoRotateDrawable;
import com.ixigua.utility.UtilityKotlinExtentionsKt;
import com.ixigua.utility.XGContextCompat;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes32.dex */
public final class XGButton extends XGTextView {
    public Drawable b;
    public int c;
    public int d;
    public int e;
    public int f;
    public AutoRotateDrawable g;
    public final int h;
    public final int i;
    public final int j;
    public int k;
    public final int l;

    public final int getButtonSize() {
        return this.d;
    }

    public final int getButtonStyle() {
        return this.e;
    }

    private final AutoRotateDrawable getLoadingDrawable() {
        Drawable drawable;
        if (this.g == null && (drawable = XGContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0873cb)) != null) {
            drawable.mutate();
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), this.f));
            this.g = new AutoRotateDrawable(drawable, 1000);
        }
        return this.g;
    }

    public final void setButtonSize(int i) {
        if (this.d == i) {
            return;
        }
        setActualButtonSize(i);
    }

    public final void setIconLeft(int i) {
        setIconLeft(XGContextCompat.getDrawable(getContext(), i));
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        float f;
        super.setEnabled(z);
        if (isEnabled()) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        setAlpha(f);
    }

    public final void setIconLeft(Drawable drawable) {
        int i;
        if (drawable != null) {
            this.b = drawable;
            if (this.d == 3) {
                i = this.i;
            } else {
                i = this.h;
            }
            this.k = i;
            setButtonStyle(this.e);
        }
    }

    @Override // com.ixigua.commonui.uikit.basic.XGTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void LJIJJ(AttributeSet attributeSet) {
        Drawable drawable;
        int resourceId;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040305, R.attr.__res_0x7f04069c, R.attr.__res_0x7f040f47, R.attr.__res_0x7f040f48});
            typedArrayObtainStyledAttributes.getInt(2, 0);
            this.d = typedArrayObtainStyledAttributes.getInt(3, this.d);
            this.e = typedArrayObtainStyledAttributes.getInt(0, this.e);
            Context context = getContext();
            if (context == null) {
                drawable = null;
            } else if (!typedArrayObtainStyledAttributes.hasValue(1) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0)) == 0 || (drawable = AppCompatResources.getDrawable(context, resourceId)) == null) {
                drawable = typedArrayObtainStyledAttributes.getDrawable(1);
            }
            this.b = drawable;
            typedArrayObtainStyledAttributes.recycle();
        }
        setMaxLines(1);
        setClickable(true);
        setGravity(17);
        setActualButtonSize(this.d);
        setButtonStyle(this.e);
    }

    public XGButton(Context context) {
        super(context);
        this.d = 2;
        this.e = 101;
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 4.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 16.0f);
        this.h = iDip2Px2;
        this.i = (int) UIUtils.dip2Px(getContext(), 20.0f);
        this.j = (int) UIUtils.dip2Px(getContext(), 24.0f);
        this.k = iDip2Px2;
        this.l = iDip2Px;
        LJIJJ(null);
    }

    private final void setActualButtonSize(int i) {
        this.d = i;
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 8.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 12.0f);
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    setHeight((int) UIUtils.dip2Px(getContext(), 44.0f));
                    setFontType(3);
                    if (this.b == null) {
                        int i2 = this.j;
                        setPadding(i2, 0, i2, 0);
                        return;
                    } else {
                        int i3 = this.i;
                        this.k = i3;
                        setPadding(i3, 0, i3, 0);
                        return;
                    }
                }
                return;
            }
            setHeight((int) UIUtils.dip2Px(getContext(), 32.0f));
            setFontType(4);
            if (this.b == null) {
                int i4 = this.h;
                setPadding(i4, 0, i4, 0);
                return;
            } else {
                setPadding(iDip2Px2, 0, iDip2Px2, 0);
                return;
            }
        }
        setHeight((int) UIUtils.dip2Px(getContext(), 28.0f));
        setFontType(5);
        if (this.b == null) {
            setPadding(iDip2Px2, 0, iDip2Px2, 0);
        } else {
            setPadding(iDip2Px, 0, iDip2Px, 0);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.view.View, android.widget.TextView, androidx.appcompat.widget.AppCompatTextView, com.ixigua.commonui.uikit.basic.XGButton] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.graphics.drawable.LayerDrawable] */
    public final void setButtonStyle(int i) {
        int i2;
        this.e = i;
        if (this.d == 3) {
            i2 = R.dimen.__res_0x7f070323;
        } else {
            i2 = R.dimen.__res_0x7f070e8a;
        }
        int i3 = R.color.transparent;
        int i4 = R.color.__res_0x7f060950;
        int i5 = R.color.__res_0x7f06152d;
        int i6 = R.color.__res_0x7f061537;
        switch (i) {
            case 101:
                this.f = R.color.__res_0x7f060954;
                i4 = R.color.__res_0x7f060954;
                i3 = R.color.__res_0x7f0605b5;
                i5 = R.color.__res_0x7f061537;
                i6 = 0;
                break;
            case 102:
                this.f = R.color.__res_0x7f0612b4;
                i3 = R.color.__res_0x7f06152d;
                i5 = R.color.__res_0x7f061537;
                i6 = 0;
                break;
            case 103:
                this.f = R.color.__res_0x7f0605b5;
                i5 = R.color.__res_0x7f062404;
                i4 = R.color.__res_0x7f0605b5;
                i6 = R.color.__res_0x7f0605b5;
                break;
            case 104:
                this.f = R.color.__res_0x7f0612b4;
                break;
            default:
                i4 = R.color.__res_0x7f060954;
                i3 = R.color.__res_0x7f0605b5;
                i5 = R.color.__res_0x7f061537;
                i6 = 0;
                break;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(getResources().getDimension(i2));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i5));
        if (i6 != 0) {
            gradientDrawable.setStroke(UtilityKotlinExtentionsKt.getDpInt(1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i6));
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(getResources().getDimension(i2));
        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i3));
        if (i6 != 0) {
            gradientDrawable2.setStroke(UtilityKotlinExtentionsKt.getDpInt(1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i6));
        }
        if (i == 101) {
            gradientDrawable.mutate();
            gradientDrawable = new LayerDrawable(new Drawable[]{gradientDrawable2, gradientDrawable});
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable);
        stateListDrawable.addState(new int[0], gradientDrawable2);
        setBackgroundDrawable(stateListDrawable);
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i4));
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.mutate();
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i4));
            drawable.setAlpha(204);
            Drawable drawable2 = this.b;
            if (drawable2 != null) {
                int i7 = this.c;
                int i8 = this.k;
                drawable2.setBounds(i7, 0, i7 + i8, i8);
                setCompoundDrawables(drawable2, null, null, null);
            }
        }
    }

    public XGButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 2;
        this.e = 101;
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 4.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 16.0f);
        this.h = iDip2Px2;
        this.i = (int) UIUtils.dip2Px(getContext(), 20.0f);
        this.j = (int) UIUtils.dip2Px(getContext(), 24.0f);
        this.k = iDip2Px2;
        this.l = iDip2Px;
        LJIJJ(attributeSet);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.b != null) {
            int measuredWidth = (((((getMeasuredWidth() - ((int) getPaint().measureText(getText().toString()))) - getPaddingRight()) - this.k) - this.l) - getPaddingLeft()) / 2;
            if (this.c != measuredWidth) {
                this.c = measuredWidth;
                Drawable drawable = this.b;
                if (drawable != null) {
                    int i3 = this.k;
                    drawable.setBounds(measuredWidth, 0, measuredWidth + i3, i3);
                    setCompoundDrawables(drawable, null, null, null);
                }
            }
        }
    }
}
