package com.bytedance.caijing.sdk.infra.base.api.gecko;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;

/* loaded from: classes26.dex */
public interface IRequestIntercept {
    WebResourceResponse shouldInterceptRequest(WebView webView, String str);
}
