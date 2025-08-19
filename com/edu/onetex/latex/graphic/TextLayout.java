package com.edu.onetex.latex.graphic;

import X.C1CNL;
import android.graphics.Typeface;
import android.text.TextPaint;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class TextLayout {
    public static final C1CNL Companion = new Object() { // from class: X.1CNL
    };
    public static final TextPaint PAINT = new TextPaint();
    public static final android.graphics.Rect TEXT_BOUNDS = new android.graphics.Rect();

    @JvmStatic
    public static final Rect getBounds(String txt, Font font) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(txt, "txt");
        Intrinsics.checkNotNullParameter(font, "font");
        TextPaint textPaint = PAINT;
        Typeface typeface = textPaint.getTypeface();
        textPaint.setTypeface(font.getTypeface());
        textPaint.setTextSize(font.getSize());
        textPaint.getTextBounds(txt, 0, txt.length(), TEXT_BOUNDS);
        Rect rect = new Rect(0.0f, textPaint.getFontMetricsInt().ascent, textPaint.measureText(txt), textPaint.getFontMetricsInt().descent - textPaint.getFontMetricsInt().ascent);
        textPaint.setTypeface(typeface);
        return rect;
    }
}
