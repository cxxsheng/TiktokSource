package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.ripple.RippleUtils;

/* loaded from: classes43.dex */
public class MaterialButtonHelper {
    public static final boolean IS_LOLLIPOP = true;
    public GradientDrawable backgroundDrawableLollipop;
    public ColorStateList backgroundTint;
    public PorterDuff.Mode backgroundTintMode;
    public GradientDrawable colorableBackgroundDrawableCompat;
    public int cornerRadius;
    public int insetBottom;
    public int insetLeft;
    public int insetRight;
    public int insetTop;
    public GradientDrawable maskDrawableLollipop;
    public final MaterialButton materialButton;
    public ColorStateList rippleColor;
    public GradientDrawable rippleDrawableCompat;
    public ColorStateList strokeColor;
    public GradientDrawable strokeDrawableLollipop;
    public int strokeWidth;
    public Drawable tintableBackgroundDrawableCompat;
    public Drawable tintableRippleDrawableCompat;
    public final Paint buttonStrokePaint = new Paint(1);
    public final Rect bounds = new Rect();
    public final RectF rectF = new RectF();
    public boolean backgroundOverwritten = false;

    public int getCornerRadius() {
        return this.cornerRadius;
    }

    public ColorStateList getRippleColor() {
        return this.rippleColor;
    }

    public ColorStateList getStrokeColor() {
        return this.strokeColor;
    }

    public int getStrokeWidth() {
        return this.strokeWidth;
    }

    public ColorStateList getSupportBackgroundTintList() {
        return this.backgroundTint;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return this.backgroundTintMode;
    }

    public boolean isBackgroundOverwritten() {
        return this.backgroundOverwritten;
    }

    private void updateStroke() {
        if (IS_LOLLIPOP) {
            if (this.strokeDrawableLollipop != null) {
                this.materialButton.setInternalBackground(createBackgroundLollipop());
                return;
            }
            return;
        }
        this.materialButton.invalidate();
    }

    private void updateTintAndTintModeLollipop() {
        GradientDrawable gradientDrawable = this.backgroundDrawableLollipop;
        if (gradientDrawable != null) {
            DrawableCompat.setTintList(gradientDrawable, this.backgroundTint);
            PorterDuff.Mode mode = this.backgroundTintMode;
            if (mode != null) {
                DrawableCompat.setTintMode(this.backgroundDrawableLollipop, mode);
            }
        }
    }

    public void setBackgroundOverwritten() {
        this.backgroundOverwritten = true;
        this.materialButton.setSupportBackgroundTintList(this.backgroundTint);
        this.materialButton.setSupportBackgroundTintMode(this.backgroundTintMode);
    }

    private GradientDrawable unwrapBackgroundDrawable() {
        if (IS_LOLLIPOP && this.materialButton.getBackground() != null) {
            return (GradientDrawable) ((LayerDrawable) ((DrawableWrapper) ((LayerDrawable) this.materialButton.getBackground()).getDrawable(0)).getDrawable()).getDrawable(0);
        }
        return null;
    }

    private GradientDrawable unwrapStrokeDrawable() {
        if (IS_LOLLIPOP && this.materialButton.getBackground() != null) {
            return (GradientDrawable) ((LayerDrawable) ((DrawableWrapper) ((LayerDrawable) this.materialButton.getBackground()).getDrawable(0)).getDrawable()).getDrawable(1);
        }
        return null;
    }

    private Drawable createBackgroundCompat() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.colorableBackgroundDrawableCompat = gradientDrawable;
        gradientDrawable.setCornerRadius(this.cornerRadius + 1.0E-5f);
        this.colorableBackgroundDrawableCompat.setColor(-1);
        GradientDrawable gradientDrawable2 = this.colorableBackgroundDrawableCompat;
        DrawableCompat.wrap(gradientDrawable2);
        this.tintableBackgroundDrawableCompat = gradientDrawable2;
        DrawableCompat.setTintList(gradientDrawable2, this.backgroundTint);
        PorterDuff.Mode mode = this.backgroundTintMode;
        if (mode != null) {
            DrawableCompat.setTintMode(this.tintableBackgroundDrawableCompat, mode);
        }
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        this.rippleDrawableCompat = gradientDrawable3;
        gradientDrawable3.setCornerRadius(this.cornerRadius + 1.0E-5f);
        this.rippleDrawableCompat.setColor(-1);
        GradientDrawable gradientDrawable4 = this.rippleDrawableCompat;
        DrawableCompat.wrap(gradientDrawable4);
        this.tintableRippleDrawableCompat = gradientDrawable4;
        DrawableCompat.setTintList(gradientDrawable4, this.rippleColor);
        return wrapDrawableWithInset(new LayerDrawable(new Drawable[]{this.tintableBackgroundDrawableCompat, this.tintableRippleDrawableCompat}));
    }

    private Drawable createBackgroundLollipop() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.backgroundDrawableLollipop = gradientDrawable;
        gradientDrawable.setCornerRadius(this.cornerRadius + 1.0E-5f);
        this.backgroundDrawableLollipop.setColor(-1);
        updateTintAndTintModeLollipop();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.strokeDrawableLollipop = gradientDrawable2;
        gradientDrawable2.setCornerRadius(this.cornerRadius + 1.0E-5f);
        this.strokeDrawableLollipop.setColor(0);
        this.strokeDrawableLollipop.setStroke(this.strokeWidth, this.strokeColor);
        InsetDrawable insetDrawableWrapDrawableWithInset = wrapDrawableWithInset(new LayerDrawable(new Drawable[]{this.backgroundDrawableLollipop, this.strokeDrawableLollipop}));
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        this.maskDrawableLollipop = gradientDrawable3;
        gradientDrawable3.setCornerRadius(this.cornerRadius + 1.0E-5f);
        this.maskDrawableLollipop.setColor(-1);
        return new MaterialButtonBackgroundDrawable(RippleUtils.convertToRippleDrawableColor(this.rippleColor), insetDrawableWrapDrawableWithInset, this.maskDrawableLollipop);
    }

    private InsetDrawable wrapDrawableWithInset(Drawable drawable) {
        return new InsetDrawable(drawable, this.insetLeft, this.insetTop, this.insetRight, this.insetBottom);
    }

    public void setStrokeWidth(int i) {
        if (this.strokeWidth != i) {
            this.strokeWidth = i;
            this.buttonStrokePaint.setStrokeWidth(i);
            updateStroke();
        }
    }

    public MaterialButtonHelper(MaterialButton materialButton) {
        this.materialButton = materialButton;
    }

    public void setBackgroundColor(int i) {
        if (IS_LOLLIPOP) {
            GradientDrawable gradientDrawable = this.backgroundDrawableLollipop;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(i);
                return;
            }
            return;
        }
        GradientDrawable gradientDrawable2 = this.colorableBackgroundDrawableCompat;
        if (gradientDrawable2 == null) {
            return;
        }
        gradientDrawable2.setColor(i);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (this.strokeColor != colorStateList) {
            this.strokeColor = colorStateList;
            Paint paint = this.buttonStrokePaint;
            int colorForState = 0;
            if (colorStateList != null) {
                colorForState = colorStateList.getColorForState(this.materialButton.getDrawableState(), 0);
            }
            paint.setColor(colorForState);
            updateStroke();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (this.backgroundTint != colorStateList) {
            this.backgroundTint = colorStateList;
            if (IS_LOLLIPOP) {
                updateTintAndTintModeLollipop();
                return;
            }
            Drawable drawable = this.tintableBackgroundDrawableCompat;
            if (drawable == null) {
                return;
            }
            DrawableCompat.setTintList(drawable, colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.backgroundTintMode != mode) {
            this.backgroundTintMode = mode;
            if (IS_LOLLIPOP) {
                updateTintAndTintModeLollipop();
                return;
            }
            Drawable drawable = this.tintableBackgroundDrawableCompat;
            if (drawable == null || mode == null) {
                return;
            }
            DrawableCompat.setTintMode(drawable, mode);
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.rippleColor != colorStateList) {
            this.rippleColor = colorStateList;
            if (IS_LOLLIPOP) {
                if (this.materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) this.materialButton.getBackground()).setColor(colorStateList);
                }
            } else {
                Drawable drawable = this.tintableRippleDrawableCompat;
                if (drawable == null) {
                    return;
                }
                DrawableCompat.setTintList(drawable, colorStateList);
            }
        }
    }

    public void drawStroke(Canvas canvas) {
        if (canvas != null && this.strokeColor != null && this.strokeWidth > 0) {
            this.bounds.set(this.materialButton.getBackground().getBounds());
            RectF rectF = this.rectF;
            float f = this.bounds.left;
            int i = this.strokeWidth;
            rectF.set(f + (i / 2.0f) + this.insetLeft, r1.top + (i / 2.0f) + this.insetTop, (r1.right - (i / 2.0f)) - this.insetRight, (r1.bottom - (i / 2.0f)) - this.insetBottom);
            float f2 = this.cornerRadius - (this.strokeWidth / 2.0f);
            canvas.drawRoundRect(this.rectF, f2, f2, this.buttonStrokePaint);
        }
    }

    public void setCornerRadius(int i) {
        if (this.cornerRadius != i) {
            this.cornerRadius = i;
            if (IS_LOLLIPOP) {
                GradientDrawable gradientDrawable = this.backgroundDrawableLollipop;
                if (gradientDrawable != null && this.strokeDrawableLollipop != null && this.maskDrawableLollipop != null) {
                    float f = i + 1.0E-5f;
                    gradientDrawable.setCornerRadius(f);
                    this.strokeDrawableLollipop.setCornerRadius(f);
                    this.maskDrawableLollipop.setCornerRadius(f);
                    return;
                }
                return;
            }
            GradientDrawable gradientDrawable2 = this.colorableBackgroundDrawableCompat;
            if (gradientDrawable2 == null || this.rippleDrawableCompat == null) {
                return;
            }
            float f2 = i + 1.0E-5f;
            gradientDrawable2.setCornerRadius(f2);
            this.rippleDrawableCompat.setCornerRadius(f2);
            this.materialButton.invalidate();
        }
    }

    public void loadFromAttributes(TypedArray typedArray) {
        Drawable drawableCreateBackgroundCompat;
        int colorForState = 0;
        this.insetLeft = typedArray.getDimensionPixelOffset(0, 0);
        this.insetRight = typedArray.getDimensionPixelOffset(1, 0);
        this.insetTop = typedArray.getDimensionPixelOffset(2, 0);
        this.insetBottom = typedArray.getDimensionPixelOffset(3, 0);
        this.cornerRadius = typedArray.getDimensionPixelSize(6, 0);
        this.strokeWidth = typedArray.getDimensionPixelSize(15, 0);
        this.backgroundTintMode = ViewUtils.parseTintMode(typedArray.getInt(5, -1), PorterDuff.Mode.SRC_IN);
        this.backgroundTint = MaterialResources.getColorStateList(this.materialButton.getContext(), typedArray, 4);
        this.strokeColor = MaterialResources.getColorStateList(this.materialButton.getContext(), typedArray, 14);
        this.rippleColor = MaterialResources.getColorStateList(this.materialButton.getContext(), typedArray, 13);
        this.buttonStrokePaint.setStyle(Paint.Style.STROKE);
        this.buttonStrokePaint.setStrokeWidth(this.strokeWidth);
        Paint paint = this.buttonStrokePaint;
        ColorStateList colorStateList = this.strokeColor;
        if (colorStateList != null) {
            colorForState = colorStateList.getColorForState(this.materialButton.getDrawableState(), 0);
        }
        paint.setColor(colorForState);
        int paddingStart = ViewCompat.getPaddingStart(this.materialButton);
        int paddingTop = this.materialButton.getPaddingTop();
        int paddingEnd = ViewCompat.getPaddingEnd(this.materialButton);
        int paddingBottom = this.materialButton.getPaddingBottom();
        MaterialButton materialButton = this.materialButton;
        if (IS_LOLLIPOP) {
            drawableCreateBackgroundCompat = createBackgroundLollipop();
        } else {
            drawableCreateBackgroundCompat = createBackgroundCompat();
        }
        materialButton.setInternalBackground(drawableCreateBackgroundCompat);
        ViewCompat.setPaddingRelative(this.materialButton, paddingStart + this.insetLeft, paddingTop + this.insetTop, paddingEnd + this.insetRight, paddingBottom + this.insetBottom);
    }

    public void updateMaskBounds(int i, int i2) {
        GradientDrawable gradientDrawable = this.maskDrawableLollipop;
        if (gradientDrawable != null) {
            gradientDrawable.setBounds(this.insetLeft, this.insetTop, i2 - this.insetRight, i - this.insetBottom);
        }
    }
}
