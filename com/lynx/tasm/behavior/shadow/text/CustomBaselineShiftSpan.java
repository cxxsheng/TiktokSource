package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Spannable;
import android.text.style.ReplacementSpan;

/* loaded from: classes14.dex */
public class CustomBaselineShiftSpan extends ReplacementSpan {
    public final int mEnd;
    public final float mShift;
    public final int mStart;
    public final int mTextVerticalAlign;

    public CustomBaselineShiftSpan(int i, int i2, int i3, float f) {
        this.mStart = i;
        this.mEnd = i2;
        this.mTextVerticalAlign = i3;
        this.mShift = f;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return Math.round(paint.measureText(charSequence, i, i2));
    }

    private void drawBackgroundIfNeed(Canvas canvas, Spannable spannable, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        BackgroundColorSpan[] backgroundColorSpanArr = (BackgroundColorSpan[]) spannable.getSpans(i, i2, BackgroundColorSpan.class);
        if (backgroundColorSpanArr != null && backgroundColorSpanArr.length != 0) {
            Paint paint2 = new Paint();
            paint2.setStyle(Paint.Style.FILL);
            paint2.setColor(backgroundColorSpanArr[0].getBackgroundColor());
            Rect rect = new Rect(Math.round(f), i3, Math.round(f + paint.measureText(spannable, i, i2)), i5);
            rect.offset(0, Math.round(this.mShift));
            canvas.drawRect(rect, paint2);
        }
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int iRound;
        float strokeMiter;
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        if (charSequence instanceof Spannable) {
            drawBackgroundIfNeed(canvas, (Spannable) charSequence, i, i2, f, i3, i4, i5, paint);
        }
        int i6 = this.mTextVerticalAlign;
        if (i6 == 0) {
            iRound = -Math.round(fontMetrics.top);
        } else if (i6 == 2) {
            iRound = i5 - Math.round(fontMetrics.leading);
        } else if (i6 == 1) {
            iRound = (int) (i3 + Math.round(Math.abs(fontMetrics.ascent)) + (((i5 - i3) - (fontMetrics.descent - fontMetrics.ascent)) / 2.0f));
            if (fontMetrics.leading == 0.0f) {
                strokeMiter = iRound + ((fontMetrics.descent / 2.0f) - paint.getStrokeMiter());
                iRound = (int) strokeMiter;
            }
        } else if (i6 == 3) {
            strokeMiter = i4 + this.mShift;
            iRound = (int) strokeMiter;
        } else {
            iRound = i4;
        }
        canvas.drawText(charSequence, i, i2, f, iRound, paint);
    }
}
