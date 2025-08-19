package com.bytedance.lynx.hybrid.webkit.extension.basic;

import X.AbstractC2401321Ish;
import X.AbstractC822500W8f;
import X.C0W8S;
import X.C0W8Y;
import X.C0W8Z;
import X.C822450W8a;
import X.C822540W8j;
import X.InterfaceC822460W8b;
import com.bytedance.webx.core.webview.WebViewContainer;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class BasicExtension extends AbstractC822500W8f<WebViewContainer> implements InterfaceC822460W8b {
    public final AtomicBoolean g = new AtomicBoolean(false);
    public final C0W8Z h = new AbstractC2401321Ish() { // from class: X.0W8Z
        @Override // X.AbstractC822490W8e
        public final AbstractC822500W8f<?> LIZJ() {
            return this.c;
        }

        @Override // X.AbstractC2401321Ish, com.bytedance.webx.core.webview.IWebViewContainer
        public final void reload() {
            this.c.g.set(false);
            super.reload();
        }

        @Override // X.AbstractC2401321Ish, com.bytedance.webx.core.webview.IWebViewContainer
        public final void loadUrl(String str) {
            this.c.g.set(false);
            super.loadUrl(str);
        }

        @Override // X.AbstractC2401321Ish, com.bytedance.webx.core.webview.IWebViewContainer
        public final void loadUrl(String str, Map<String, String> map) {
            this.c.g.set(false);
            super.loadUrl(str, map);
        }
    };
    public final C0W8S i = new C0W8S(this);
    public final C0W8Y j = new C0W8Y(this);

    @Override // X.AbstractC822500W8f
    public final void LIZJ() {
        this.c = "basic";
        LIZLLL("loadUrl", this.h, 8000);
        LIZLLL("reload", this.h, 8000);
        C822450W8a extendable = (C822450W8a) LIZ();
        Intrinsics.checkExpressionValueIsNotNull(extendable, "extendable");
        C822540W8j.LIZ(extendable.getExtendableWebViewClient(), this.i);
        C822450W8a extendable2 = (C822450W8a) LIZ();
        Intrinsics.checkExpressionValueIsNotNull(extendable2, "extendable");
        C822540W8j.LIZ(extendable2.getExtendableWebChromeClient(), this.j);
    }
}
