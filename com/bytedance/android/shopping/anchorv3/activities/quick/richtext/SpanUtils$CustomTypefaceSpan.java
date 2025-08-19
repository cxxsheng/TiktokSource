package com.bytedance.android.shopping.anchorv3.activities.quick.richtext;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;

/* loaded from: classes53.dex */
public class SpanUtils$CustomTypefaceSpan extends TypefaceSpan {
    @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        LIZ(textPaint);
        throw null;
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        LIZ(textPaint);
        throw null;
    }

    public static void LIZ(Paint paint) {
        Typeface typeface = paint.getTypeface();
        if (typeface != null) {
            typeface.getStyle();
        }
        throw null;
    }
}
