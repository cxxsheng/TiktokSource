package com.bytedance.ies.xelement.text.emoji;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LynxEmojiSpan extends ImageSpan {
    public boolean hasDrawn;
    public Integer mLength;
    public CharSequence mText;
    public int translateX;

    public final CharSequence getText() {
        CharSequence charSequence = this.mText;
        if (charSequence != null) {
            Intrinsics.checkNotNull(charSequence);
            return charSequence;
        }
        return "";
    }

    public final void setTranslateX(int i) {
        this.translateX = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LynxEmojiSpan(Drawable drawable) {
        this(drawable, null, null);
        Intrinsics.checkNotNullParameter(drawable, "drawable");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LynxEmojiSpan(Drawable drawable, Integer num) {
        this(drawable, num, null);
        Intrinsics.checkNotNullParameter(drawable, "drawable");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxEmojiSpan(Context arg0, int i) {
        super(arg0, i);
        Intrinsics.checkNotNullParameter(arg0, "arg0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxEmojiSpan(Drawable drawable, Integer num, CharSequence charSequence) {
        super(drawable);
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.mLength = num;
        this.mText = charSequence;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Integer num = this.mLength;
        if (num != null) {
            if (num.intValue() != i2 - i && this.hasDrawn) {
                return 0;
            }
        }
        Rect bounds = getDrawable().getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "drawable.bounds");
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
        return bounds.right;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Integer num = this.mLength;
        if (num != null) {
            if (num.intValue() != i2 - i && this.hasDrawn) {
                this.hasDrawn = false;
                return;
            }
        }
        Drawable drawable = getDrawable();
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        int i6 = ((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - (drawable.getBounds().bottom / 2);
        canvas.save();
        canvas.translate(f + this.translateX, i6);
        drawable.draw(canvas);
        canvas.restore();
        Integer num2 = this.mLength;
        if (num2 != null) {
            if (num2.intValue() != i2 - i) {
                this.hasDrawn = true;
            }
        }
    }
}
