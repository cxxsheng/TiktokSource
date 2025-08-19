package com.bytedance.timon.bpea.hybrid;

import com.bytedance.bpea.cert.token.PageContext;

/* loaded from: classes21.dex */
public final class WebViewPageContextProvider extends BasePageContextProvider {
    public static final WebViewPageContextProvider INSTANCE = new WebViewPageContextProvider();

    @Override // com.bytedance.timon.bpea.hybrid.BasePageContextProvider
    public final PageContext.Type LIZ() {
        return PageContext.Type.WebView;
    }
}
