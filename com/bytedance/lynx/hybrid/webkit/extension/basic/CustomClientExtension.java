package com.bytedance.lynx.hybrid.webkit.extension.basic;

import X.AbstractC822500W8f;
import X.C0W8R;
import X.C822450W8a;
import X.C822540W8j;
import X.C822650W8u;
import X.InterfaceC822460W8b;
import com.bytedance.lynx.hybrid.webkit.extension.basic.CustomWebChromeClient;
import com.bytedance.lynx.hybrid.webkit.extension.basic.CustomWebViewClient;
import com.bytedance.webx.core.webview.WebViewContainer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class CustomClientExtension extends AbstractC822500W8f<WebViewContainer> implements InterfaceC822460W8b {
    public final C0W8R g = new C0W8R(this);
    public final C822650W8u h = new C822650W8u(this);
    public Config i = new Config() { // from class: X.0W8T
        public final CustomWebViewClient LIZ = new CustomWebViewClient();
        public final CustomWebChromeClient LIZIZ = new CustomWebChromeClient();

        @Override // com.bytedance.lynx.hybrid.webkit.extension.basic.CustomClientExtension.Config
        public final CustomWebChromeClient LIZ() {
            return this.LIZIZ;
        }

        @Override // com.bytedance.lynx.hybrid.webkit.extension.basic.CustomClientExtension.Config
        public final CustomWebViewClient LIZIZ() {
            return this.LIZ;
        }
    };

    public interface Config {
        CustomWebChromeClient LIZ();

        CustomWebViewClient LIZIZ();
    }

    public C822650W8u LJ() {
        return this.h;
    }

    public C0W8R LJFF() {
        return this.g;
    }

    @Override // X.AbstractC822500W8f
    public final void LIZJ() {
        this.c = "CustomClientExtension";
        C822450W8a extendable = (C822450W8a) LIZ();
        Intrinsics.checkExpressionValueIsNotNull(extendable, "extendable");
        C822540W8j.LIZ(extendable.getExtendableWebViewClient(), LJFF());
        C822450W8a extendable2 = (C822450W8a) LIZ();
        Intrinsics.checkExpressionValueIsNotNull(extendable2, "extendable");
        C822540W8j.LIZ(extendable2.getExtendableWebChromeClient(), LJ());
    }
}
