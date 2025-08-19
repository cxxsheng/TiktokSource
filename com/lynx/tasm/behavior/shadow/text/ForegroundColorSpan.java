package com.lynx.tasm.behavior.shadow.text;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* loaded from: classes46.dex */
public class ForegroundColorSpan extends MetricAffectingSpan {
    public final int mColor;
    public boolean mDrawStroke;
    public int mStrokeColor;
    public float mStrokeWidth;

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
    }

    public int getForegroundColor() {
        return this.mColor;
    }

    public int hashCode() {
        return getForegroundColor() + 31;
    }

    public void setDrawStroke(boolean z) {
        this.mDrawStroke = z;
    }

    public void setStrokeColor(int i) {
        this.mStrokeColor = i;
    }

    public void setStrokeWidth(float f) {
        this.mStrokeWidth = f;
    }

    public ForegroundColorSpan(int i) {
        this.mColor = i;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        TextHelper.updateTextPaintColor(textPaint, this.mDrawStroke, this.mColor, this.mStrokeColor, this.mStrokeWidth);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ForegroundColorSpan) || getForegroundColor() != ((ForegroundColorSpan) obj).getForegroundColor()) {
            return false;
        }
        return true;
    }
}
