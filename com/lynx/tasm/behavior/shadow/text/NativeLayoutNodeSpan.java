package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Canvas;
import android.graphics.Paint;

/* loaded from: classes32.dex */
public class NativeLayoutNodeSpan extends AbsBaselineShiftCalculatorSpan {
    public int mBaseline;
    public int mHeight;
    public int mWidth;

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }

    @Override // com.lynx.tasm.behavior.shadow.text.AbsBaselineShiftCalculatorSpan
    public int getIncludeMarginHeight() {
        return this.mHeight;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public NativeLayoutNodeSpan() {
        if (this.mEnableTextRefactor) {
            this.mValign = 1;
        } else {
            this.mValign = 0;
        }
        this.mValignLength = 0.0f;
    }

    private int caYOffset(Paint.FontMetricsInt fontMetricsInt) {
        int i = fontMetricsInt.descent;
        int i2 = fontMetricsInt.ascent;
        int i3 = i - i2;
        int i4 = this.mHeight;
        switch (this.mValign) {
            case 1:
                return -i4;
            case 2:
                return (i - i4) - ((int) (i3 * 0.1f));
            case 3:
                return i2 + ((int) (i3 * 0.1f));
            case 4:
            case 5:
                return i2;
            case 6:
            default:
                return i2 + ((i3 - i4) / 2);
            case 7:
            case 8:
                return i - i4;
            case 9:
                return (-i4) - ((int) this.mValignLength);
        }
    }

    public void updateLayoutNodeSize(int i, int i2, int i3) {
        this.mWidth = i;
        this.mHeight = i2;
        this.mBaseline = i3;
    }

    public int getYOffset(int i, int i2, int i3, int i4) {
        if (!this.mEnableTextRefactor) {
            return (i2 - i4) - this.mHeight;
        }
        int i5 = this.mValign;
        if (i5 != 4) {
            if (i5 != 7) {
                if (i5 != 11) {
                    return (i - i3) + this.mCalcAscent;
                }
                return ((i2 + i) - this.mHeight) / 2;
            }
            return i2 - this.mHeight;
        }
        return i;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        int i3;
        if (fontMetricsInt != null) {
            if (fontMetricsInt.descent == fontMetricsInt.ascent) {
                fontMetricsInt.ascent = paint.getFontMetricsInt().ascent;
                fontMetricsInt.descent = paint.getFontMetricsInt().descent;
            }
            if (this.mEnableTextRefactor) {
                if (getVerticalAlign() == 1 && (i3 = this.mBaseline) != 0) {
                    this.mCalcAscent = -i3;
                } else {
                    this.mCalcAscent = (int) calcBaselineShiftAscender(-this.mHeight, 0.0f);
                }
            } else {
                this.mCalcAscent = caYOffset(fontMetricsInt);
            }
            int i4 = fontMetricsInt.ascent;
            int i5 = this.mCalcAscent;
            if (i4 > i5) {
                fontMetricsInt.ascent = i5;
            }
            int i6 = fontMetricsInt.descent;
            int i7 = this.mHeight;
            if (i6 < i5 + i7) {
                fontMetricsInt.descent = i5 + i7;
            }
            int i8 = fontMetricsInt.top;
            int i9 = fontMetricsInt.ascent;
            if (i8 > i9) {
                fontMetricsInt.top = i9;
            }
            int i10 = fontMetricsInt.bottom;
            int i11 = fontMetricsInt.descent;
            if (i10 < i11) {
                fontMetricsInt.bottom = i11;
            }
        }
        return this.mWidth;
    }
}
