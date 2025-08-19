package com.google.android.material.resources;

import X.AbstractC2177011A1w;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;

/* loaded from: classes43.dex */
public class TextAppearance {
    public Typeface font;
    public final String fontFamily;
    public final int fontFamilyResourceId;
    public boolean fontResolved;
    public final ColorStateList shadowColor;
    public final float shadowDx;
    public final float shadowDy;
    public final float shadowRadius;
    public final boolean textAllCaps;
    public final ColorStateList textColor;
    public final ColorStateList textColorHint;
    public final ColorStateList textColorLink;
    public final float textSize;
    public final int textStyle;
    public final int typeface;

    public void createFallbackTypeface() {
        if (this.font == null) {
            this.font = Typeface.create(this.fontFamily, this.textStyle);
        }
        if (this.font == null) {
            int i = this.typeface;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        this.font = Typeface.DEFAULT;
                    } else {
                        this.font = Typeface.MONOSPACE;
                    }
                } else {
                    this.font = Typeface.SERIF;
                }
            } else {
                this.font = Typeface.SANS_SERIF;
            }
            Typeface typeface = this.font;
            if (typeface != null) {
                this.font = Typeface.create(typeface, this.textStyle);
            }
        }
    }

    public Typeface getFont(Context context) {
        if (this.fontResolved) {
            return this.font;
        }
        if (!context.isRestricted()) {
            try {
                Typeface font = ResourcesCompat.getFont(context, this.fontFamilyResourceId);
                this.font = font;
                if (font != null) {
                    this.font = Typeface.create(font, this.textStyle);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException | Exception unused) {
            }
        }
        createFallbackTypeface();
        this.fontResolved = true;
        return this.font;
    }

    public void updateTextPaintMeasureState(TextPaint textPaint, Typeface typeface) {
        boolean z;
        float f;
        textPaint.setTypeface(typeface);
        int i = (~typeface.getStyle()) & this.textStyle;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setFakeBoldText(z);
        if ((i & 2) != 0) {
            f = -0.25f;
        } else {
            f = 0.0f;
        }
        textPaint.setTextSkewX(f);
        textPaint.setTextSize(this.textSize);
    }

    public TextAppearance(Context context, int i) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, new int[]{R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.fontFamily, R.attr.textFontWeight, com.ss.android.ugc.aweme.R.attr.__res_0x7f0404ad, com.ss.android.ugc.aweme.R.attr.fontFamily, com.ss.android.ugc.aweme.R.attr.textAllCaps, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b9a});
        this.textSize = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.textColor = MaterialResources.getColorStateList(context, typedArrayObtainStyledAttributes, 3);
        this.textColorHint = MaterialResources.getColorStateList(context, typedArrayObtainStyledAttributes, 4);
        this.textColorLink = MaterialResources.getColorStateList(context, typedArrayObtainStyledAttributes, 5);
        this.textStyle = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.typeface = typedArrayObtainStyledAttributes.getInt(1, 1);
        int indexWithValue = MaterialResources.getIndexWithValue(typedArrayObtainStyledAttributes, 13, 10);
        this.fontFamilyResourceId = typedArrayObtainStyledAttributes.getResourceId(indexWithValue, 0);
        this.fontFamily = typedArrayObtainStyledAttributes.getString(indexWithValue);
        this.textAllCaps = typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.shadowColor = MaterialResources.getColorStateList(context, typedArrayObtainStyledAttributes, 6);
        this.shadowDx = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.shadowDy = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.shadowRadius = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void updateMeasureState(Context context, TextPaint textPaint, AbstractC2177011A1w abstractC2177011A1w) {
        if (TextAppearanceConfig.shouldLoadFontSynchronously()) {
            updateTextPaintMeasureState(textPaint, getFont(context));
            return;
        }
        getFontAsync(context, textPaint, abstractC2177011A1w);
        if (this.fontResolved) {
            return;
        }
        updateTextPaintMeasureState(textPaint, this.font);
    }

    public void getFontAsync(Context context, final TextPaint textPaint, final AbstractC2177011A1w abstractC2177011A1w) {
        if (this.fontResolved) {
            updateTextPaintMeasureState(textPaint, this.font);
            return;
        }
        createFallbackTypeface();
        if (context.isRestricted()) {
            this.fontResolved = true;
            updateTextPaintMeasureState(textPaint, this.font);
        } else {
            try {
                ResourcesCompat.getFont(context, this.fontFamilyResourceId, new AbstractC2177011A1w() { // from class: com.google.android.material.resources.TextAppearance.1
                    @Override // X.AbstractC2177011A1w
                    /* renamed from: onFontRetrievalFailed */
                    public void lambda$callbackFailAsync$1(int i) {
                        TextAppearance.this.createFallbackTypeface();
                        TextAppearance.this.fontResolved = true;
                        abstractC2177011A1w.lambda$callbackFailAsync$1(i);
                    }

                    @Override // X.AbstractC2177011A1w
                    /* renamed from: onFontRetrieved */
                    public void lambda$callbackSuccessAsync$0(Typeface typeface) {
                        TextAppearance textAppearance = TextAppearance.this;
                        textAppearance.font = Typeface.create(typeface, textAppearance.textStyle);
                        TextAppearance.this.updateTextPaintMeasureState(textPaint, typeface);
                        TextAppearance.this.fontResolved = true;
                        abstractC2177011A1w.lambda$callbackSuccessAsync$0(typeface);
                    }
                }, null);
            } catch (Resources.NotFoundException | UnsupportedOperationException | Exception unused) {
            }
        }
    }

    public void updateDrawState(Context context, TextPaint textPaint, AbstractC2177011A1w abstractC2177011A1w) {
        int colorForState;
        int colorForState2;
        updateMeasureState(context, textPaint, abstractC2177011A1w);
        ColorStateList colorStateList = this.textColor;
        if (colorStateList != null) {
            colorForState = colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor());
        } else {
            colorForState = ViewCompat.MEASURED_STATE_MASK;
        }
        textPaint.setColor(colorForState);
        float f = this.shadowRadius;
        float f2 = this.shadowDx;
        float f3 = this.shadowDy;
        ColorStateList colorStateList2 = this.shadowColor;
        if (colorStateList2 != null) {
            colorForState2 = colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor());
        } else {
            colorForState2 = 0;
        }
        textPaint.setShadowLayer(f, f2, f3, colorForState2);
    }
}
