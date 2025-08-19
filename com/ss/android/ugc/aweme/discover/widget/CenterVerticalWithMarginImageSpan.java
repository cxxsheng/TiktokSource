package com.ss.android.ugc.aweme.discover.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CenterVerticalWithMarginImageSpan extends ImageSpan {
    public final Drawable a;
    public final int b;
    public final int c;
    public final Lazy d;
    public final Lazy e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CenterVerticalWithMarginImageSpan(Drawable mDrawable, int i, int i2) {
        super(mDrawable);
        Intrinsics.checkNotNullParameter(mDrawable, "mDrawable");
        this.a = mDrawable;
        this.b = i;
        this.c = i2;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 186));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 187));
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        Drawable drawable = getDrawable();
        if (drawable == null) {
            drawable = this.a;
        }
        Rect bounds = drawable.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            int i3 = (fontMetricsInt2.descent + fontMetricsInt2.ascent) / 2;
            int i4 = (bounds.bottom - bounds.top) / 2;
            int i5 = i3 - i4;
            int i6 = i3 + i4;
            fontMetricsInt.ascent = i5;
            fontMetricsInt.top = i5;
            fontMetricsInt.bottom = i6;
            fontMetricsInt.descent = i6;
        }
        return bounds.right + ((Number) this.d.getValue()).intValue() + ((Number) this.e.getValue()).intValue();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Drawable drawable = getDrawable();
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f2 = (i4 + ((fontMetrics.bottom + fontMetrics.top) / 2)) - (drawable.getBounds().bottom / 2);
        canvas.save();
        canvas.translate(f + ((Number) this.d.getValue()).intValue(), f2);
        getDrawable().draw(canvas);
        canvas.restore();
    }
}
