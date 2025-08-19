package com.bytedance.timon.network.api;

import android.net.Uri;
import android.webkit.WebView;
import java.util.Map;

/* loaded from: classes14.dex */
public final class EmptyWebviewHookServiceTimon implements ITimonWebViewHookService {
    @Override // com.bytedance.timon.network.api.ITimonWebViewHookService
    public final boolean LIZ(WebView webView) {
        return true;
    }

    @Override // com.bytedance.timon.network.api.ITimonWebViewHookService
    public final boolean LIZIZ(WebView webView, Uri uri, Map<String, String> map, String str) {
        return true;
    }
}
