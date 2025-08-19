package com.ss.android.ugc.aweme.commerce.sdk.widget;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;

/* loaded from: classes53.dex */
public class PriceTypefaceSpan extends TypefaceSpan {
    public final Typeface a;
    public final boolean b;

    @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        LIZ(textPaint, this.a, this.b);
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        LIZ(textPaint, this.a, this.b);
    }

    public PriceTypefaceSpan(Typeface typeface, boolean z) {
        super("");
        this.a = typeface;
        this.b = z;
    }

    public static void LIZ(Paint paint, Typeface typeface, boolean z) {
        int style;
        Typeface typeface2 = paint.getTypeface();
        if (typeface2 == null) {
            style = 0;
        } else {
            style = typeface2.getStyle();
        }
        int i = style & (~typeface.getStyle());
        if ((i & 1) != 0 && z) {
            paint.setFakeBoldText(true);
        }
        if ((i & 2) != 0) {
            paint.setTextSkewX(-0.25f);
        }
        paint.getShader();
        paint.setTypeface(typeface);
    }
}
