package com.bytedance.android.ui.ec.widget.button;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.graphics.drawable.DrawableCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.base.widget.button.CornersButton;
import com.bytedance.android.ui.base.widget.round.BackgroundDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ECButton extends CornersButton {
    public Drawable k;
    public final Float l;

    /* renamed from: m, reason: collision with root package name */
    public final Float f7311m;
    public boolean n;

    public final boolean getHasAdjust() {
        return this.n;
    }

    @Override // android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // X.C839550Wpq, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        Drawable drawable;
        super.drawableStateChanged();
        Drawable drawable2 = this.k;
        if (drawable2 != null && drawable2.isStateful() && (drawable = this.k) != null) {
            drawable.setState(getDrawableState());
        }
    }

    public final void setHasAdjust(boolean z) {
        this.n = z;
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            Float f = this.l;
            if (f != null) {
                setAlpha(f.floatValue());
                return;
            }
            return;
        }
        Float f2 = this.f7311m;
        if (f2 == null) {
            return;
        }
        setAlpha(f2.floatValue());
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable who) {
        Intrinsics.checkNotNullParameter(who, "who");
        if (!super.verifyDrawable(who) && !Intrinsics.areEqual(who, this.k)) {
            return false;
        }
        return true;
    }

    private final void setForegroundDrawable(Drawable drawable) {
        if (Intrinsics.areEqual(this.k, drawable)) {
            return;
        }
        Drawable drawable2 = this.k;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(drawable2);
        }
        this.k = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (drawable.isStateful()) {
                drawable.setState(getDrawableState());
            }
        }
        requestLayout();
        invalidate();
    }

    @Override // com.bytedance.android.ui.base.widget.button.CornersButton, X.C839550Wpq, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.ui.e.w.but.ECButton", "com_bytedance_android_ui_ec_widget_button_ECButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Drawable[] compoundDrawables = getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
        Drawable drawable = compoundDrawables[0];
        Drawable drawable2 = compoundDrawables[2];
        if (drawable != null) {
            if (drawable2 == null) {
                float width = (getWidth() - ((getPaint().measureText(getText().toString()) + getCompoundDrawablePadding()) + drawable.getBounds().width())) / 2;
                this.n = true;
                int i = (int) width;
                if (getPaddingLeft() != i || getPaddingRight() != i) {
                    setPadding(i, getPaddingTop(), i, getPaddingBottom());
                }
            } else {
                float measuredWidth = (getMeasuredWidth() - (((getPaint().measureText(getText().toString()) + (getCompoundDrawablePadding() * 2)) + drawable.getBounds().width()) + drawable2.getBounds().width())) / 2;
                this.n = true;
                int i2 = (int) measuredWidth;
                if (getPaddingLeft() != i2 || getPaddingRight() != i2) {
                    setPadding(i2, getPaddingTop(), i2, getPaddingBottom());
                }
            }
        } else if (drawable2 != null) {
            float width2 = (getWidth() - ((getPaint().measureText(getText().toString()) + getCompoundDrawablePadding()) + drawable2.getBounds().width())) / 2;
            this.n = true;
            int i3 = (int) width2;
            if (getPaddingLeft() != i3 || getPaddingRight() != i3) {
                setPadding(i3, getPaddingTop(), i3, getPaddingBottom());
            }
        }
        super.draw(canvas);
        Drawable drawable3 = this.k;
        if (drawable3 != null) {
            drawable3.draw(canvas);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Drawable drawable = this.k;
        if (drawable != null) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            invalidate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECButton(Context context, AttributeSet attributeSet, int i) {
        BackgroundDrawable backgroundDrawable;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.enabled, R.attr.foreground, com.ss.android.ugc.aweme.R.attr.__res_0x7f0405fa, com.ss.android.ugc.aweme.R.attr.__res_0x7f04069f, com.ss.android.ugc.aweme.R.attr.__res_0x7f0406a0, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d05, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d06});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(2);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
            if (typedArrayObtainStyledAttributes.hasValue(6)) {
                this.l = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(6, 1.0f));
            }
            if (typedArrayObtainStyledAttributes.hasValue(5)) {
                this.f7311m = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(5, 0.34f));
            }
            typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
            typedArrayObtainStyledAttributes.getColorStateList(3);
            setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
            typedArrayObtainStyledAttributes.recycle();
            if (drawable == null && colorStateList != null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                Drawable background = getBackground();
                if ((background instanceof BackgroundDrawable) && (backgroundDrawable = (BackgroundDrawable) background) != null) {
                    gradientDrawable.setCornerRadius(backgroundDrawable.q);
                }
                DrawableCompat.setTintList(gradientDrawable, colorStateList);
                setForegroundDrawable(new InsetDrawable((Drawable) gradientDrawable, 0, 0, 0, 0));
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.k;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
            invalidate();
        }
    }
}
