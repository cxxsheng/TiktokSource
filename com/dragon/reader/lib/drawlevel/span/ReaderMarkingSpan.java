package com.dragon.reader.lib.drawlevel.span;

import com.GlobalProxyLancet;
import com.dragon.reader.lib.util.ReaderUtils;

/* loaded from: classes43.dex */
public class ReaderMarkingSpan extends ReaderCharacterStyle {
    @Override // com.dragon.reader.lib.drawlevel.span.ReaderCharacterStyle
    public final void LIZ(boolean z) {
    }

    @Override // com.dragon.reader.lib.interfaces.IViewVisibility
    public final void onInvisible() {
    }

    @Override // com.dragon.reader.lib.interfaces.IViewVisibility
    public final void onVisible() {
    }

    public int getBackgroundColor(int i) {
        return ReaderUtils.alphaColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FA6725"), 0.16f);
    }
}
