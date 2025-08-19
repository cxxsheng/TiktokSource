package com.unionpay;

import X.C462130HxY;
import X.InterfaceC461990HxK;
import X.InterfaceC462110HxW;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.JsResult;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes3.dex */
public class WebViewJavascriptBridge implements Serializable {
    public InterfaceC462110HxW _messageHandler;
    public Map _messageHandlers = new HashMap();
    public Map _responseCallbacks = new HashMap();
    public long _uniqueId = 0;
    public boolean mAllowScheme;
    public Activity mContext;
    public WebView mWebView;

    public WebViewJavascriptBridge(Activity activity, WebView webView, InterfaceC462110HxW interfaceC462110HxW) throws JSONException {
        this.mContext = activity;
        this.mWebView = webView;
        this._messageHandler = interfaceC462110HxW;
        WebSettings settings = this.mWebView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setAllowFileAccess(false);
        settings.setDomStorageEnabled(true);
        try {
            this.mWebView.removeJavascriptInterface("accessibility");
            this.mWebView.removeJavascriptInterface("accessibilityTraversal");
            this.mWebView.removeJavascriptInterface("searchBoxJavaBridge_");
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        this.mWebView.addJavascriptInterface(this, "_WebViewJavascriptBridge");
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(this.mWebView, new WebViewClient() { // from class: X.0JS6
            public final boolean LIZ(WebView webView2, String str) {
                if (this.LIZ.mAllowScheme && !TextUtils.isEmpty(str) && !str.startsWith("http") && !str.startsWith("HTTP")) {
                    try {
                        Intent intent = new Intent();
                        intent.setAction("android.intent.action.VIEW");
                        intent.setData(Uri.parse(str));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.LIZ.mContext, intent);
                        return true;
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                return super.shouldOverrideUrlLoading(webView2, str);
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView2, String str) {
            }

            @Override // android.webkit.WebViewClient
            public final boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                return WebViewClientUtils.insertActionInMethod(webView2, renderProcessGoneDetail);
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                if (C0WN4.LIZIZ(webView2, HostLancetType.WebViewLancet)) {
                    return LIZJ(this, webView2, str);
                }
                if (LIZJ(this, webView2, str)) {
                    return true;
                }
                try {
                    return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView2, str);
                } catch (Throwable unused) {
                    return false;
                }
            }

            public static boolean LIZIZ(C0JS6 c0js6, WebView webView2, String str) {
                if (C0WN4.LIZIZ(webView2, HostLancetType.SecLinkLancet)) {
                    return c0js6.LIZ(webView2, str);
                }
                if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
                    System.nanoTime();
                    boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView2, str);
                    System.nanoTime();
                    if (zShouldOverrideUrlLoading) {
                        return true;
                    }
                }
                return c0js6.LIZ(webView2, str);
            }

            public static boolean LIZJ(C0JS6 c0js6, WebView webView2, String str) {
                if (C0WN4.LIZIZ(webView2, HostLancetType.MultiPlatformLancet)) {
                    return LIZIZ(c0js6, webView2, str);
                }
                boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView2, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c0js6.getClass().getCanonicalName());
                sb.append("@");
                sb.append(c0js6.hashCode());
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                sb2.append(!zShouldOverrideUrlLoading);
                sb2.append(" url: ");
                sb2.append(str);
                StringBuilderCache.release(sb2);
                if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView2, str)) {
                    return true;
                }
                return LIZIZ(c0js6, webView2, str);
            }
        });
        this.mWebView.setWebChromeClient(new WebChromeClient() { // from class: X.0Hxd
            @Override // android.webkit.WebChromeClient
            public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onJsAlert(WebView webView2, String str, String str2, JsResult jsResult) {
                jsResult.cancel();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.LIZ.mContext, str2, 0));
                return true;
            }
        });
    }

    public static String convertStreamToString(InputStream inputStream) throws IOException {
        String next;
        next = "";
        try {
            Scanner scannerUseDelimiter = new Scanner(inputStream, "UTF-8").useDelimiter("\\A");
            next = scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
            inputStream.close();
            return next;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return next;
        }
    }

    public final void LIZIZ(String str, String str2, InterfaceC461990HxK interfaceC461990HxK) {
        HashMap map = new HashMap();
        map.put("data", str);
        if (interfaceC461990HxK != null) {
            StringBuilder sb = new StringBuilder("java_cb_");
            long j = this._uniqueId + 1;
            this._uniqueId = j;
            sb.append(j);
            String string = sb.toString();
            this._responseCallbacks.put(string, interfaceC461990HxK);
            map.put("callbackId", string);
        }
        if (str2 != null) {
            map.put("handlerName", str2);
        }
        LIZ(map);
    }

    public void _callbackJs(String str, String str2) {
        HashMap map = new HashMap();
        map.put("responseId", str);
        map.put("responseData", str2);
        LIZ(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0HxY] */
    @JavascriptInterface
    public void _handleMessageFromJs(final String str, String str2, String str3, final String str4, String str5) {
        final InterfaceC462110HxW interfaceC462110HxW;
        if (str2 != null) {
            ((InterfaceC461990HxK) this._responseCallbacks.get(str2)).a(str3);
            this._responseCallbacks.remove(str2);
            return;
        }
        final C462130HxY c462130HxY = str4 != null ? new InterfaceC461990HxK(str4) { // from class: X.0HxY
            public final String LIZ;

            {
                this.LIZ = str4;
            }

            @Override // X.InterfaceC461990HxK
            public final void a(String str6) {
                this.LIZIZ._callbackJs(this.LIZ, str6);
            }
        } : null;
        if (str5 != null) {
            interfaceC462110HxW = (InterfaceC462110HxW) this._messageHandlers.get(str5);
            if (interfaceC462110HxW == null) {
                return;
            }
        } else {
            interfaceC462110HxW = this._messageHandler;
        }
        try {
            TimonTransmit.android_app_Activity_runOnUiThread(this.mContext, new Runnable() { // from class: X.0HxX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC462110HxW interfaceC462110HxW2 = interfaceC462110HxW;
                    if (interfaceC462110HxW2 != null) {
                        interfaceC462110HxW2.LIZ(str, c462130HxY);
                    }
                }
            });
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void callHandler(String str) {
        callHandler(str, null, null);
    }

    public void callHandler(String str, String str2) {
        callHandler(str, str2, null);
    }

    public void callHandler(String str, String str2, InterfaceC461990HxK interfaceC461990HxK) {
        LIZIZ(str2, str, interfaceC461990HxK);
    }

    public void registerHandler(String str, InterfaceC462110HxW interfaceC462110HxW) {
        this._messageHandlers.put(str, interfaceC462110HxW);
    }

    public void send(String str) {
        send(str, null);
    }

    public void send(String str, InterfaceC461990HxK interfaceC461990HxK) {
        LIZIZ(str, null, interfaceC461990HxK);
    }

    public void setAllowScheme(boolean z) {
        this.mAllowScheme = z;
    }

    public final void LIZ(Map map) {
        final String str = String.format("javascript:WebViewJavascriptBridge._handleMessageFromJava('%s');", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)).replace("\\", "\\\\").replace("\"", "\\\"").replace("'", "\\'").replace("\n", "\\n").replace("\r", "\\r").replace("\f", "\\f"));
        TimonTransmit.android_app_Activity_runOnUiThread(this.mContext, new Runnable() { // from class: X.0Hxc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.b.mWebView, str);
            }
        });
    }
}
