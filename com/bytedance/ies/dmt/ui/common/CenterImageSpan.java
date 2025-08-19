package com.bytedance.ies.dmt.ui.common;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;

/* loaded from: classes45.dex */
public class CenterImageSpan extends ImageSpan {
    public int a;
    public final Integer b;
    public boolean c;

    public CenterImageSpan(Drawable drawable) {
        this(drawable, (Integer) null);
    }

    public CenterImageSpan(Context context, int i) {
        super(context, i);
    }

    public CenterImageSpan(Drawable drawable, Integer num) {
        super(drawable);
        this.b = num;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Integer num = this.b;
        if (num != null && num.intValue() != i2 - i && this.c) {
            return 0;
        }
        Rect bounds = getDrawable().getBounds();
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            int i3 = fontMetricsInt2.bottom - fontMetricsInt2.top;
            int i4 = (bounds.bottom - bounds.top) / 2;
            int i5 = i3 / 4;
            int i6 = i4 - i5;
            int i7 = -(i4 + i5);
            fontMetricsInt.ascent = i7;
            fontMetricsInt.top = i7;
            fontMetricsInt.bottom = i6;
            fontMetricsInt.descent = i6;
        }
        return bounds.right + this.a;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Integer num = this.b;
        if (num != null && num.intValue() != i2 - i && this.c) {
            this.c = false;
            return;
        }
        Drawable drawable = getDrawable();
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        int i6 = ((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - (drawable.getBounds().bottom / 2);
        canvas.save();
        canvas.translate(f + this.a, i6);
        drawable.draw(canvas);
        canvas.restore();
        Integer num2 = this.b;
        if (num2 != null && num2.intValue() != i2 - i) {
            this.c = true;
        }
    }
}
