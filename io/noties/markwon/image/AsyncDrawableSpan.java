package io.noties.markwon.image;

import X.AbstractC2295861Emz;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import io.noties.markwon.core.MarkwonTheme;

/* loaded from: classes46.dex */
public class AsyncDrawableSpan extends ReplacementSpan {
    public final MarkwonTheme a;
    public final int b;
    public final boolean c;
    public final AsyncDrawable drawable;

    public void LIZ(float f) {
    }

    public AsyncDrawable getDrawable() {
        return this.drawable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AsyncDrawableSpan(MarkwonTheme markwonTheme, AsyncDrawable asyncDrawable, int i, boolean z) {
        Drawable drawablePlaceholder;
        this.a = markwonTheme;
        this.drawable = asyncDrawable;
        this.b = i;
        this.c = z;
        if (TextUtils.isEmpty(asyncDrawable.getDestination()) && markwonTheme.LJJIFFI) {
            asyncDrawable.LJFF = true;
        }
        if (!asyncDrawable.LIZ() && (drawablePlaceholder = asyncDrawable.LIZ.placeholder(asyncDrawable)) != 0) {
            asyncDrawable.setPlaceholderResult(drawablePlaceholder);
            if (drawablePlaceholder instanceof Animatable) {
                ((Animatable) drawablePlaceholder).start();
            }
        }
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (this.drawable.LIZ()) {
            Rect bounds = this.drawable.getBounds();
            if (fontMetricsInt != null) {
                int i3 = -bounds.bottom;
                fontMetricsInt.ascent = i3;
                fontMetricsInt.descent = 0;
                fontMetricsInt.top = i3;
                fontMetricsInt.bottom = 0;
            }
            return bounds.width();
        }
        if (this.c) {
            MarkwonTheme markwonTheme = this.a;
            paint.setUnderlineText(markwonTheme.LIZIZ);
            int i4 = markwonTheme.LIZ;
            if (i4 != 0) {
                paint.setColor(i4);
            } else if (paint instanceof TextPaint) {
                paint.setColor(((TextPaint) paint).linkColor);
            }
        }
        return (int) (paint.measureText(charSequence, i, i2) + 0.5f);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        this.drawable.LIZJ(paint.getTextSize(), AbstractC2295861Emz.LIZ(canvas, charSequence));
        AsyncDrawable asyncDrawable = this.drawable;
        if (asyncDrawable.LIZ()) {
            int iHeight = i5 - asyncDrawable.getBounds().bottom;
            LIZ(Math.max(asyncDrawable.canvasWidth - f, 0.0f));
            int iSave = canvas.save();
            try {
                int i6 = this.b;
                if (2 == i6) {
                    iHeight -= ((i5 - i3) - asyncDrawable.getBounds().height()) / 2;
                } else if (1 == i6) {
                    iHeight -= paint.getFontMetricsInt().descent;
                }
                canvas.translate(f, iHeight);
                asyncDrawable.draw(canvas);
                return;
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
        float fDescent = (int) ((((i5 - i3) / 2) + i3) - (((paint.descent() + paint.ascent()) / 2.0f) + 0.5f));
        if (this.c) {
            MarkwonTheme markwonTheme = this.a;
            paint.setUnderlineText(markwonTheme.LIZIZ);
            int i7 = markwonTheme.LIZ;
            if (i7 != 0) {
                paint.setColor(i7);
            } else if (paint instanceof TextPaint) {
                paint.setColor(((TextPaint) paint).linkColor);
            }
        }
        canvas.drawText(charSequence, i, i2, f, fDescent, paint);
    }
}
