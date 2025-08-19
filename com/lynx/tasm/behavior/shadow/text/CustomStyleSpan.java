package com.lynx.tasm.behavior.shadow.text;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import java.util.Objects;

/* loaded from: classes46.dex */
public class CustomStyleSpan extends MetricAffectingSpan {
    public String mFontFamily;
    public final int mStyle;
    public final int mWeight;

    public int getStyle() {
        return this.mStyle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mStyle), Integer.valueOf(this.mWeight));
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        apply(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        apply(textPaint);
    }

    private void apply(TextPaint textPaint) {
        TextHelper.updateTextPaintTypeFace(textPaint, this.mFontFamily, this.mStyle, this.mWeight);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CustomStyleSpan customStyleSpan = (CustomStyleSpan) obj;
        if (this.mStyle == customStyleSpan.mStyle && this.mWeight == customStyleSpan.mWeight) {
            return true;
        }
        return false;
    }

    public CustomStyleSpan(int i, int i2, String str) {
        this.mStyle = i;
        this.mWeight = i2;
        this.mFontFamily = str;
    }
}
