package com.bytedance.caijing.sdk.infra.base.api.container;

import android.app.Activity;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.caijing.sdk.infra.base.api.container.view.CJJSBModuleView;
import com.bytedance.caijing.sdk.infra.base.api.container.view.IJSBModule;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IH5JsbHelper {
    void addBridgeAuthFilter(IJsbAuth iJsbAuth);

    String addHostXBridgeInterceptor(Activity activity, Function1<? super String, ? extends IJSBMethod> function1);

    String addInterceptor(Activity activity, List<? extends IJSBMethod> list);

    boolean canHandleUrl(String str);

    boolean delegateMessage(WebView webView, String str);

    void delegateWebView(WebView webView, WebViewClient webViewClient);

    IJSBModule registerJsBridgeWithWebView(Activity activity, WebView webView, CJJSBModuleView cJJSBModuleView);

    void registerJsEvent(String str);

    void removeInterceptor(String str);

    void sendEvent(String str, JSONObject jSONObject, WebView webView);

    void unregisterJsBridgeWithWebView(Activity activity, WebView webView, CJJSBModuleView cJJSBModuleView);
}
