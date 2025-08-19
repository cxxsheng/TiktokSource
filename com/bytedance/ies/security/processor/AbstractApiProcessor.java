package com.bytedance.ies.security.processor;

import X.InterfaceC1525290pga;
import X.InterfaceC1525310pgc;
import X.InterfaceC1525320pgd;
import X.InterfaceC1525330pge;
import android.webkit.WebView;
import com.lynx.tasm.LynxView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class AbstractApiProcessor implements ILoadURLProcessor, InterfaceC1525290pga, InterfaceC1525330pge, InterfaceC1525310pgc {
    @Override // com.bytedance.ies.security.processor.ILoadURLProcessor
    public final String onPostUrl(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        return str;
    }

    public Pair LIZ(LynxView lynxView, String str) {
        if (getChain() == null) {
            return new Pair(str, Boolean.TRUE);
        }
        InterfaceC1525320pgd chain = getChain();
        Intrinsics.checkNotNull(chain, "null cannot be cast to non-null type com.bytedance.ies.security.processor.ILynxApiProcessor");
        return ((InterfaceC1525290pga) chain).LIZ(lynxView, str);
    }

    @Override // com.bytedance.ies.security.processor.ILoadURLProcessor
    public String onLoadUrl(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (getChain() == null) {
            return str;
        }
        InterfaceC1525320pgd chain = getChain();
        Intrinsics.checkNotNull(chain, "null cannot be cast to non-null type com.bytedance.ies.security.processor.ILoadURLProcessor");
        String strOnLoadUrl = ((ILoadURLProcessor) chain).onLoadUrl(webView, str);
        if (strOnLoadUrl != null) {
            return strOnLoadUrl;
        }
        return str;
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (getChain() == null) {
            return false;
        }
        InterfaceC1525320pgd chain = getChain();
        Intrinsics.checkNotNull(chain, "null cannot be cast to non-null type com.bytedance.ies.security.processor.IWebApiProcessor");
        return ((InterfaceC1525310pgc) chain).shouldOverrideUrlLoading(webView, str);
    }
}
