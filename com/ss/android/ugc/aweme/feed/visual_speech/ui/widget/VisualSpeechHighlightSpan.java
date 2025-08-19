package com.ss.android.ugc.aweme.feed.visual_speech.ui.widget;

import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class VisualSpeechHighlightSpan extends ForegroundColorSpan {
    @Override // android.text.style.ForegroundColorSpan
    public final int getForegroundColor() {
        return super.getForegroundColor();
    }

    public VisualSpeechHighlightSpan(int i) {
        super(i);
    }

    @Override // android.text.style.ForegroundColorSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        super.updateDrawState(textPaint);
        textPaint.setFakeBoldText(true);
    }
}
