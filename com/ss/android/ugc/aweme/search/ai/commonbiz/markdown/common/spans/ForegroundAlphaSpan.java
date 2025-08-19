package com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.common.spans;

import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import io.noties.markwon.core.spans.MarkdownSpanInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ForegroundAlphaSpan extends ForegroundColorSpan implements MarkdownSpanInfo {
    public final int a;

    @Override // io.noties.markwon.core.spans.MarkdownSpanInfo
    public final int getAlpha() {
        return this.a;
    }

    @Override // android.text.style.ForegroundColorSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        textPaint.setAlpha(Math.round((textPaint.getAlpha() / 255.0f) * this.a));
    }

    public ForegroundAlphaSpan(int i, int i2) {
        super(i);
        this.a = i2;
    }
}
