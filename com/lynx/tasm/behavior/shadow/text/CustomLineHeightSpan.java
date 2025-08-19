package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;

/* loaded from: classes32.dex */
public class CustomLineHeightSpan implements LineHeightSpan.WithDensity {
    public final boolean mEnableTextRefactor;
    public final int mHeight;
    public final boolean mIsSingLineAndOverflowClip;
    public final int mTextSingleLineVerticalAlign;

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
    }

    public int hashCode() {
        return this.mHeight + 31;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CustomLineHeightSpan) || this.mHeight != ((CustomLineHeightSpan) obj).mHeight) {
            return false;
        }
        return true;
    }

    public CustomLineHeightSpan(float f, boolean z, int i, boolean z2) {
        if (f == 1.0E21f) {
            this.mHeight = 0;
        } else {
            this.mHeight = (int) Math.ceil(f);
        }
        this.mEnableTextRefactor = z;
        this.mTextSingleLineVerticalAlign = i;
        this.mIsSingLineAndOverflowClip = z2;
    }

    @Override // android.text.style.LineHeightSpan.WithDensity
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt, TextPaint textPaint) {
        Rect rect;
        if (this.mEnableTextRefactor) {
            if (this.mTextSingleLineVerticalAlign != 0 && (charSequence.length() == i2 - i || this.mIsSingLineAndOverflowClip)) {
                rect = new Rect();
                if (Build.VERSION.SDK_INT >= 29) {
                    textPaint.getTextBounds(charSequence, 0, charSequence.toString().length(), rect);
                } else {
                    textPaint.getTextBounds(charSequence.toString(), 0, charSequence.toString().length(), rect);
                }
            } else {
                rect = null;
            }
            int i5 = this.mHeight;
            if (i5 != 0) {
                if (rect == null) {
                    TextHelper.calcTextTranslateTopOffsetAndAdjustFontMetric(i5, fontMetricsInt, false);
                    for (AbsBaselineShiftCalculatorSpan absBaselineShiftCalculatorSpan : (AbsBaselineShiftCalculatorSpan[]) ((SpannableStringBuilder) charSequence).getSpans(i, i2, AbsBaselineShiftCalculatorSpan.class)) {
                        absBaselineShiftCalculatorSpan.AdjustFontMetrics(fontMetricsInt);
                    }
                    return;
                }
            } else if (rect != null) {
                if (i5 == 0) {
                    i5 = fontMetricsInt.bottom - fontMetricsInt.top;
                }
            } else {
                return;
            }
            int i6 = this.mTextSingleLineVerticalAlign;
            if (i6 == 4) {
                int i7 = rect.top;
                fontMetricsInt.ascent = i7;
                fontMetricsInt.top = i7;
                int i8 = i5 + i7;
                fontMetricsInt.descent = i8;
                fontMetricsInt.bottom = i8;
                return;
            }
            if (i6 == 7) {
                int i9 = rect.bottom;
                fontMetricsInt.descent = i9;
                fontMetricsInt.bottom = i9;
                int i10 = i9 - i5;
                fontMetricsInt.ascent = i10;
                fontMetricsInt.top = i10;
                return;
            }
            if (i6 == 11) {
                int iHeight = rect.top - ((i5 - rect.height()) / 2);
                fontMetricsInt.top = iHeight;
                fontMetricsInt.ascent = iHeight;
                int i11 = iHeight + i5;
                fontMetricsInt.bottom = i11;
                fontMetricsInt.descent = i11;
                return;
            }
            return;
        }
        int i12 = this.mHeight;
        if (i12 != 0) {
            int i13 = fontMetricsInt.descent;
            if (i13 > i12) {
                int iMin = Math.min(i12, i13);
                fontMetricsInt.descent = iMin;
                fontMetricsInt.bottom = iMin;
                fontMetricsInt.ascent = 0;
                fontMetricsInt.top = 0;
                return;
            }
            int i14 = fontMetricsInt.ascent;
            if ((-i14) + i13 > i12) {
                fontMetricsInt.bottom = i13;
                int i15 = (-i12) + i13;
                fontMetricsInt.ascent = i15;
                fontMetricsInt.top = i15;
                return;
            }
            int i16 = fontMetricsInt.bottom;
            if ((-i14) + i16 > i12) {
                fontMetricsInt.top = i14;
                fontMetricsInt.bottom = i14 + i12;
                return;
            }
            if ((-fontMetricsInt.top) + i16 > i12) {
                fontMetricsInt.top = i16 - i12;
                return;
            }
            int iRound = Math.round((i12 - ((-r1) + i16)) / 2.0f);
            int iRound2 = Math.round((this.mHeight - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2.0f);
            fontMetricsInt.top -= iRound;
            fontMetricsInt.bottom += iRound;
            fontMetricsInt.ascent -= iRound2;
            fontMetricsInt.descent += iRound2;
        }
    }
}
