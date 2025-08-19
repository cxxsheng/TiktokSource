package com.lynx.tasm.behavior.ui.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import com.lynx.tasm.behavior.shadow.text.AbsBaselineShiftCalculatorSpan;
import com.lynx.tasm.behavior.ui.utils.LynxBackground;

/* loaded from: classes32.dex */
public abstract class AbsInlineImageSpan extends AbsBaselineShiftCalculatorSpan {
    public int mBackgroundColor;
    public Drawable.Callback mCallback;
    public LynxBackground mComplexBackground;
    public int mHeight;
    public int mHorizontalMargin;
    public int mMarginLeft;
    public int mMarginTop;
    public int mVerticalMargin;
    public float mVerticalShift;
    public int mWidth;

    public abstract Drawable getDrawable();

    public abstract void onAttachedToWindow();

    public abstract void onDetachedFromWindow();

    public abstract void onFinishTemporaryDetach();

    public abstract void onStartTemporaryDetach();

    public Drawable.Callback getCallback() {
        return this.mCallback;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getWidth() {
        return this.mWidth;
    }

    @Override // com.lynx.tasm.behavior.shadow.text.AbsBaselineShiftCalculatorSpan
    public int getIncludeMarginHeight() {
        return this.mHeight + this.mVerticalMargin;
    }

    public void setBackgroundColor(int i) {
        this.mBackgroundColor = i;
    }

    public void setCallback(Drawable.Callback callback) {
        this.mCallback = callback;
    }

    public void setComplexBackground(LynxBackground lynxBackground) {
        this.mComplexBackground = lynxBackground;
    }

    public void setVerticalShift(float f) {
        this.mVerticalShift = f;
    }

    private int caYOffset(Paint.FontMetricsInt fontMetricsInt) {
        int i;
        float f;
        int i2 = fontMetricsInt.descent;
        int i3 = fontMetricsInt.ascent;
        int i4 = i2 - i3;
        int i5 = this.mHeight + this.mVerticalMargin;
        switch (this.mValign) {
            case 1:
                return -i5;
            case 2:
                return (i2 - i5) - ((int) (i4 * 0.1f));
            case 3:
                return i3 + ((int) (i4 * 0.1f));
            case 4:
            case 5:
                return i3;
            case 6:
            default:
                return i3 + ((i4 - i5) / 2);
            case 7:
            case 8:
                return i2 - i5;
            case 9:
                i = -i5;
                f = this.mValignLength;
                break;
            case 10:
                i = -i5;
                f = (this.mValignLength * i4) / 100.0f;
                break;
        }
        return i - ((int) f);
    }

    public static void possiblyUpdateInlineImageSpans(Spanned spanned, Drawable.Callback callback) {
        for (AbsInlineImageSpan absInlineImageSpan : (AbsInlineImageSpan[]) spanned.getSpans(0, spanned.length(), AbsInlineImageSpan.class)) {
            absInlineImageSpan.onAttachedToWindow();
            absInlineImageSpan.setCallback(callback);
        }
    }

    public AbsInlineImageSpan(int i, int i2, int[] iArr) {
        this.mWidth = i;
        this.mHeight = i2;
        int i3 = iArr[0];
        this.mMarginLeft = i3;
        int i4 = iArr[1];
        this.mMarginTop = i4;
        this.mHorizontalMargin = i3 + iArr[2];
        this.mVerticalMargin = i4 + iArr[3];
    }

    private boolean isTruncated(CharSequence charSequence, int i, int i2) {
        if ((charSequence instanceof SpannableStringBuilder) || charSequence.charAt(i) == "I".charAt(0)) {
            return false;
        }
        return true;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (isTruncated(charSequence, i, i2)) {
            return 0;
        }
        if (fontMetricsInt != null) {
            if (fontMetricsInt.descent == fontMetricsInt.ascent) {
                fontMetricsInt.ascent = paint.getFontMetricsInt().ascent;
                fontMetricsInt.descent = paint.getFontMetricsInt().descent;
            }
            if (this.mEnableTextRefactor) {
                this.mCalcAscent = (int) calcBaselineShiftAscender(-(this.mHeight + this.mVerticalMargin), 0.0f);
            } else {
                this.mCalcAscent = caYOffset(fontMetricsInt);
            }
            int i3 = fontMetricsInt.ascent;
            int i4 = this.mCalcAscent;
            if (i3 > i4) {
                fontMetricsInt.ascent = i4;
            }
            int i5 = fontMetricsInt.descent;
            int i6 = this.mHeight;
            int i7 = this.mVerticalMargin;
            if (i5 < i4 + i6 + i7) {
                fontMetricsInt.descent = i4 + i6 + i7;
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
        return this.mWidth + this.mHorizontalMargin;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int i6;
        int iCaYOffset;
        if (isTruncated(charSequence, i, i2) || getDrawable() == null) {
            return;
        }
        Drawable drawable = getDrawable();
        canvas.save();
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        int i7 = this.mValign;
        if (i7 != 4) {
            if (i7 != 7) {
                if (i7 != 11) {
                    if (this.mEnableTextRefactor) {
                        iCaYOffset = this.mCalcAscent;
                    } else if (i7 == 6) {
                        i6 = (((i5 + i3) - this.mHeight) - this.mVerticalMargin) / 2;
                    } else {
                        iCaYOffset = caYOffset(fontMetricsInt);
                    }
                    i6 = i4 + iCaYOffset;
                } else {
                    i6 = (((i5 + i3) - this.mHeight) - this.mVerticalMargin) / 2;
                }
            } else {
                i6 = (i5 - this.mHeight) - this.mVerticalMargin;
            }
        } else {
            i6 = i3;
        }
        if (this.mBackgroundColor != 0) {
            Rect rect = new Rect(Math.round(f), Math.round(i3 + this.mVerticalShift), Math.round(drawable.getBounds().width() + f), Math.round(i5 + this.mVerticalShift));
            Paint paint2 = new Paint();
            paint2.setStyle(Paint.Style.FILL);
            paint2.setColor(this.mBackgroundColor);
            canvas.drawRect(rect, paint2);
        }
        canvas.translate(f + this.mMarginLeft, i6 + this.mMarginTop + this.mVerticalShift);
        LynxBackground lynxBackground = this.mComplexBackground;
        if (lynxBackground != null && lynxBackground.getDrawable() != null) {
            this.mComplexBackground.getDrawable().draw(canvas);
            if (this.mComplexBackground.getDrawable().getInnerClipPathForBorderRadius() != null) {
                canvas.clipPath(this.mComplexBackground.getDrawable().getInnerClipPathForBorderRadius());
            }
        }
        drawable.draw(canvas);
        canvas.restore();
    }
}
