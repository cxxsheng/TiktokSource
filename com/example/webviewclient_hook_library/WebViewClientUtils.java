package com.example.webviewclient_hook_library;

import X.C2219511Bn8;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes43.dex */
public class WebViewClientUtils {
    public static ICallback callback;
    public static final AtomicBoolean callback_config_Lazy_lock = new AtomicBoolean(false);

    public static ICallback get_com_example_webviewclient_hook_library_WebViewClientUtils_callback_Lazy() {
        AtomicBoolean atomicBoolean = callback_config_Lazy_lock;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    callback = C2219511Bn8.LIZ;
                }
            }
        }
        return callback;
    }

    public static void set_com_example_webviewclient_hook_library_WebViewClientUtils_callback_Lazy(ICallback iCallback) {
        callback = iCallback;
        callback_config_Lazy_lock.set(true);
    }

    public static ICallback getCallback() {
        return get_com_example_webviewclient_hook_library_WebViewClientUtils_callback_Lazy();
    }

    public static void setCallback(ICallback iCallback) {
        set_com_example_webviewclient_hook_library_WebViewClientUtils_callback_Lazy(iCallback);
    }

    public static WebViewClient getRealWebViewClient(WebViewClient webViewClient) {
        if (webViewClient != null && "android.webkit.WebViewClient".equals(webViewClient.getClass().getName())) {
            return new WebViewClientProxy();
        }
        return webViewClient;
    }

    public static boolean insertActionInMethod(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (getCallback() != null) {
            return getCallback().callback(webView, renderProcessGoneDetail);
        }
        return true;
    }
}
