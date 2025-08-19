package io.noties.markwon.core.spans;

import X.InterfaceC2298131Eqe;
import X.InterfaceC500460JdB;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import io.noties.markwon.core.MarkwonTheme;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes46.dex */
public class LinkSpan extends URLSpan {
    public final MarkwonTheme a;
    public final String b;
    public final InterfaceC2298131Eqe c;
    public final Map<String, String> d;

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        InterfaceC2298131Eqe interfaceC2298131Eqe = this.c;
        if (interfaceC2298131Eqe instanceof InterfaceC500460JdB) {
            ((InterfaceC500460JdB) interfaceC2298131Eqe).LIZJ(view, this.b, this.d);
        } else {
            interfaceC2298131Eqe.LIZIZ(view, this.b);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        MarkwonTheme markwonTheme = this.a;
        textPaint.setUnderlineText(markwonTheme.LIZIZ);
        int i = markwonTheme.LIZ;
        if (i != 0) {
            textPaint.setColor(i);
        } else {
            textPaint.setColor(textPaint.linkColor);
        }
    }

    public LinkSpan(MarkwonTheme markwonTheme, String str, Map<String, String> map, InterfaceC2298131Eqe interfaceC2298131Eqe) {
        super(str);
        this.a = markwonTheme;
        this.b = str;
        this.d = map == null ? Collections.emptyMap() : map;
        this.c = interfaceC2298131Eqe;
    }
}
