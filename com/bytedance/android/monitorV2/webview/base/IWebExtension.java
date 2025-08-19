package com.bytedance.android.monitorV2.webview.base;

import android.webkit.WebView;
import com.bytedance.android.monitorV2.entity.JSBError;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IWebExtension {
    void LIZ(String str, String str2, String str3, Map<String, Object> map);

    void LIZIZ(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2);

    void forceReport(WebView webView, String str);

    void handleJSBError(WebView webView, JSBError jSBError);

    void reportEvent(WebView webView, String str, int i);
}
