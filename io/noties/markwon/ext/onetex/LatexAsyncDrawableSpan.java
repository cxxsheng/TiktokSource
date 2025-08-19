package io.noties.markwon.ext.onetex;

import X.AbstractC2295861Emz;
import X.C2220171BoC;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.core.spans.MarkdownSpanInfo;
import io.noties.markwon.custom.TypingFreeSpan;
import io.noties.markwon.image.AsyncDrawableSpan;

/* loaded from: classes46.dex */
public class LatexAsyncDrawableSpan extends AsyncDrawableSpan implements TypingFreeSpan {
    public final LatexAsyncDrawable d;
    public final Paint e;
    public int f;

    public LatexAsyncDrawable drawable() {
        return this.d;
    }

    public void setBackgroundSelectedColor(int i) {
        this.f = i;
    }

    @Override // io.noties.markwon.image.AsyncDrawableSpan
    public final void LIZ(float f) {
        Drawable result = this.d.getResult();
        if (result instanceof C2220171BoC) {
            ((C2220171BoC) result).LIZLLL = f;
        }
    }

    public LatexAsyncDrawableSpan(MarkwonTheme markwonTheme, LatexAsyncDrawable latexAsyncDrawable) {
        super(markwonTheme, latexAsyncDrawable, 2, false);
        this.e = new Paint(1);
        this.f = 0;
        this.d = latexAsyncDrawable;
    }

    @Override // io.noties.markwon.image.AsyncDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (this.d.LIZ()) {
            Rect bounds = this.d.getBounds();
            if (fontMetricsInt != null) {
                Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                int iHeight = bounds.height();
                int i3 = fontMetricsInt2.descent;
                int i4 = i3 + ((iHeight - (i3 - fontMetricsInt2.ascent)) / 2);
                fontMetricsInt.descent = i4;
                int iHeight2 = i4 - bounds.height();
                fontMetricsInt.ascent = iHeight2;
                fontMetricsInt.top = iHeight2;
                fontMetricsInt.bottom = fontMetricsInt.descent;
            }
            return bounds.right;
        }
        return (int) (paint.measureText(charSequence, i, i2) + 0.5f);
    }

    @Override // io.noties.markwon.image.AsyncDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        this.d.LIZJ(paint.getTextSize(), AbstractC2295861Emz.LIZ(canvas, charSequence));
        LatexAsyncDrawable latexAsyncDrawable = this.d;
        MarkdownSpanInfo[] markdownSpanInfoArr = (MarkdownSpanInfo[]) ((Spanned) charSequence).getSpans(i, i2, MarkdownSpanInfo.class);
        int width = 0;
        if (markdownSpanInfoArr.length > 0) {
            latexAsyncDrawable.setAlpha(markdownSpanInfoArr[0].getAlpha());
        } else {
            latexAsyncDrawable.setAlpha(255);
        }
        if (latexAsyncDrawable.LIZ()) {
            LIZ(Math.max(latexAsyncDrawable.getLastKnownCanvasWidth() - f, 0.0f));
            int iSave = canvas.save();
            float f2 = i4;
            try {
                float fAscent = ((paint.ascent() + f2) + (f2 + paint.descent())) / 2.0f;
                float fCenterY = latexAsyncDrawable.getBounds().centerY();
                Drawable result = latexAsyncDrawable.getResult();
                if (result instanceof C2220171BoC) {
                    width = ((C2220171BoC) result).LJII.getWidth();
                }
                this.e.setColor(this.f);
                canvas.drawRect(f, i3, f + width, i5, this.e);
                canvas.translate(f, (int) (fAscent - fCenterY));
                latexAsyncDrawable.draw(canvas);
                return;
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
        canvas.drawText(charSequence, i, i2, f, (int) ((i3 + ((i5 - i3) / 2)) - (((paint.descent() + paint.ascent()) / 2.0f) + 0.5f)), paint);
    }
}
