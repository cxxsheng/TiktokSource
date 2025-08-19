package com.ss.android.ugc.aweme.common;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class CustomLineHeightSpan implements LineHeightSpan {
    public final int a;

    public CustomLineHeightSpan(int i) {
        this.a = i;
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fm) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        int i5 = fm.descent;
        int i6 = i5 - fm.ascent;
        if (i6 <= 0) {
            return;
        }
        float f = this.a / i6;
        fm.descent = MathKt__MathJVMKt.roundToInt(i5 * f);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(fm.bottom * f);
        fm.bottom = iRoundToInt;
        int i7 = fm.descent;
        int i8 = this.a;
        fm.ascent = i7 - i8;
        fm.top = iRoundToInt - i8;
    }
}
