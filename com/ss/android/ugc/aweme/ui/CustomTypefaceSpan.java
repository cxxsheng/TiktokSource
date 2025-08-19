package com.ss.android.ugc.aweme.ui;

import X.C1874180ylJ;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class CustomTypefaceSpan extends TypefaceSpan {
    public final Typeface a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTypefaceSpan(Typeface newType) {
        super("");
        Intrinsics.checkNotNullParameter(newType, "newType");
        this.a = newType;
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        C1874180ylJ.LIZ(ds, this.a);
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint paint) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        C1874180ylJ.LIZ(paint, this.a);
    }
}
