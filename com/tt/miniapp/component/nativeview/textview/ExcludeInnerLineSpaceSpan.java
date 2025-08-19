package com.tt.miniapp.component.nativeview.textview;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* loaded from: classes12.dex */
public class ExcludeInnerLineSpaceSpan implements LineHeightSpan {
    public final int mHeight;

    public ExcludeInnerLineSpaceSpan(int i) {
        this.mHeight = i;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5 = fontMetricsInt.descent;
        int i6 = i5 - fontMetricsInt.ascent;
        if (i6 <= 0) {
            return;
        }
        int iRound = Math.round(i5 * ((this.mHeight * 1.0f) / i6));
        fontMetricsInt.descent = iRound;
        fontMetricsInt.ascent = iRound - this.mHeight;
    }
}
