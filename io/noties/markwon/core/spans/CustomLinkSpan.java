package io.noties.markwon.core.spans;

import X.InterfaceC2298131Eqe;
import X.InterfaceC2298331Eqy;
import android.text.TextPaint;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class CustomLinkSpan extends LinkSpan {
    public View.OnClickListener e;
    public final Boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean needUnderLine;

    public final boolean getNeedUnderLine() {
        return this.needUnderLine;
    }

    @Override // io.noties.markwon.core.spans.LinkSpan, android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View widget) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(widget, "widget");
        View.OnClickListener onClickListener = this.e;
        if (onClickListener != null) {
            onClickListener.onClick(widget);
        }
        InterfaceC2298131Eqe interfaceC2298131Eqe = this.c;
        if (interfaceC2298131Eqe instanceof InterfaceC2298331Eqy) {
            Intrinsics.checkNotNull(interfaceC2298131Eqe, "null cannot be cast to non-null type com.larus.business.markdown.api.depend.LinkResolverWithStyle");
            InterfaceC2298331Eqy interfaceC2298331Eqy = (InterfaceC2298331Eqy) interfaceC2298131Eqe;
            String link = this.b;
            Intrinsics.checkNotNullExpressionValue(link, "link");
            Boolean bool = this.f;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            interfaceC2298331Eqy.LIZ(widget, link, zBooleanValue);
            return;
        }
        super.onClick(widget);
    }

    @Override // io.noties.markwon.core.spans.LinkSpan, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        Boolean bool = this.f;
        if (bool != null) {
            if (bool.booleanValue()) {
                super.updateDrawState(ds);
            }
        } else {
            if (!this.h && !this.i && !this.j && !this.k) {
                if (!this.g) {
                    super.updateDrawState(ds);
                    return;
                }
                return;
            }
            super.updateDrawState(ds);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CustomLinkSpan(io.noties.markwon.core.MarkwonTheme r8, java.lang.String r9, X.InterfaceC2298131Eqe r10) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.noties.markwon.core.spans.CustomLinkSpan.<init>(io.noties.markwon.core.MarkwonTheme, java.lang.String, X.1Eqe):void");
    }
}
