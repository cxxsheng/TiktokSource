package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* loaded from: classes32.dex */
public abstract class AbsBaselineShiftCalculatorSpan extends ReplacementSpan {
    public BaselineShiftCalculator mBaselineShiftCalculator;
    public int mCalcAscent;
    public boolean mEnableTextRefactor;
    public int mValign;
    public float mValignLength;

    public abstract int getIncludeMarginHeight();

    public int getVerticalAlign() {
        return this.mValign;
    }

    public void setBaselineShiftCalculator(BaselineShiftCalculator baselineShiftCalculator) {
        this.mBaselineShiftCalculator = baselineShiftCalculator;
    }

    public void setEnableTextRefactor(boolean z) {
        this.mEnableTextRefactor = z;
    }

    public void AdjustFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        int i = fontMetricsInt.ascent;
        int i2 = this.mCalcAscent;
        if (i > i2) {
            fontMetricsInt.ascent = i2;
        }
        if (fontMetricsInt.top > i2) {
            fontMetricsInt.top = i2;
        }
        int includeMarginHeight = i2 + getIncludeMarginHeight();
        if (fontMetricsInt.descent < includeMarginHeight) {
            fontMetricsInt.descent = includeMarginHeight;
        }
        if (fontMetricsInt.bottom < includeMarginHeight) {
            fontMetricsInt.bottom = includeMarginHeight;
        }
    }

    public void setVerticalAlign(int i, float f) {
        this.mValign = i;
        this.mValignLength = f;
    }

    public float calcBaselineShiftAscender(float f, float f2) {
        BaselineShiftCalculator baselineShiftCalculator = this.mBaselineShiftCalculator;
        if (baselineShiftCalculator != null) {
            return baselineShiftCalculator.calcBaselineShiftAscender(this.mValign, this.mValignLength, f, f2);
        }
        return f;
    }
}
