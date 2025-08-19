package com.bytedance.android.monitor.webview;

import X.C1517790pUU;
import X.C1519830pXm;
import X.C1527180pjd;
import X.C1GXN;
import X.C1GZ9;
import X.InterfaceC1547160qFr;
import X.InterfaceC2338461GYv;
import android.graphics.Bitmap;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public interface ITTLiveWebViewMonitorHelper extends C1GZ9, InterfaceC2338461GYv, InterfaceC1547160qFr {
    void LIZJ(WebView webView);

    /* synthetic */ void addContext(WebView webView, String str, Object obj);

    /* synthetic */ C1GXN buildConfig();

    /* synthetic */ void destroy(WebView webView);

    /* synthetic */ void goBack(WebView webView);

    /* synthetic */ void handleFetchError(WebView webView, C1527180pjd c1527180pjd);

    /* synthetic */ void handleFetchSuccess(WebView webView);

    /* synthetic */ void handleJSBError(WebView webView, C1517790pUU c1517790pUU);

    /* synthetic */ void handleJSBInfo(WebView webView, C1519830pXm c1519830pXm);

    /* synthetic */ void handleRequestError(WebView webView, int i, String str, String str2);

    /* synthetic */ void handleRequestError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError);

    /* synthetic */ void handleRequestHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse);

    /* synthetic */ void handleViewCreate(WebView webView);

    /* synthetic */ void initConfig(C1GXN c1gxn);

    /* synthetic */ void onAttachedToWindow(WebView webView);

    /* synthetic */ void onClientOffline(WebView webView, String str, boolean z);

    /* synthetic */ void onLoadUrl(WebView webView, String str);

    /* synthetic */ void onOffline(WebView webView, String str, boolean z);

    /* synthetic */ void onPageFinished(WebView webView, String str);

    /* synthetic */ void onPageStarted(WebView webView, String str, Bitmap bitmap);

    /* synthetic */ void onProgressChanged(WebView webView, int i);

    /* synthetic */ void reload(WebView webView);

    /* synthetic */ void saveData(WebView webView, String str, JSONObject jSONObject);
}
