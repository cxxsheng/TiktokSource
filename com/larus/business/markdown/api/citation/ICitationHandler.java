package com.larus.business.markdown.api.citation;

import android.graphics.Canvas;
import android.graphics.Paint;
import io.noties.markwon.core.MarkwonTheme;

/* loaded from: classes46.dex */
public interface ICitationHandler {
    void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint, Paint paint2, MarkwonTheme markwonTheme, ICitationHandler$Companion$CitationInfo iCitationHandler$Companion$CitationInfo, float f2);

    int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt, ICitationHandler$Companion$CitationInfo iCitationHandler$Companion$CitationInfo);
}
