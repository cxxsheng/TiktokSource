package com.larus.business.markdown.api;

import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SpanUtilsKt {
    public static final int getLeadingMargin(Spanned spanned, int i) {
        Intrinsics.checkNotNullParameter(spanned, "<this>");
        Object[] spans = spanned.getSpans(0, spanned.length(), LeadingMarginSpan.class);
        Intrinsics.checkNotNullExpressionValue(spans, "getSpans(0, length, LeadingMarginSpan::class.java)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : spans) {
            if (spanned.getSpanStart(obj) <= i && i <= spanned.getSpanEnd(obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int leadingMargin = 0;
        while (it.hasNext()) {
            leadingMargin += ((LeadingMarginSpan) it.next()).getLeadingMargin(false);
        }
        return leadingMargin;
    }
}
