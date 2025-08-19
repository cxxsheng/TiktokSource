package com.bytedance.lynx.webview.proxy;

import X.C1545730qDY;
import X.C21703219pz;
import X.C21704019q7;
import X.C21704119q8;
import X.C21708319qo;
import X.C452970Him;
import X.InterfaceC21699519pO;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebViewProvider;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.lynx.webview.internal.TTWebSDKDebug;
import com.bytedance.lynx.webview.internal.WebViewClientWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.lancet.WebLancet;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONException;

/* loaded from: classes41.dex */
public class WebViewProviderProxy {
    public Exception mException = new Exception();
    public WebView mWebView;
    public WebViewProvider.ViewDelegate realViewDelegate;
    public ViewDelegateProxy realViewDelegateProxy;
    public WebViewProvider realWebViewProvider;
    public WebViewClientWrapper webViewClientWrapper;

    public interface RealGetter {
        WebViewProvider getRealWebViewProvider();
    }

    public WebViewRenderProcess getWebViewRenderProcess() {
        return this.realWebViewProvider.getWebViewRenderProcess();
    }

    public WebViewRenderProcessClient getWebViewRenderProcessClient() {
        return this.realWebViewProvider.getWebViewRenderProcessClient();
    }

    public WebViewProvider getWebViewProvider() {
        return (WebViewProvider) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(getClass().getClassLoader(), new Class[]{WebViewProvider.class, RealGetter.class}, new InvocationHandler() { // from class: com.bytedance.lynx.webview.proxy.WebViewProviderProxy.1
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) {
                byte[] byteArray;
                String name = method.getName();
                if ("init".equals(name)) {
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, WebViewProviderProxy.this.realWebViewProvider, objArr);
                    if (Setting.LIZLLL().LIZJ("sdk_enable_set_default_client", false)) {
                        WebViewProviderProxy.this.realWebViewProvider.setWebViewClient(new WebViewClientWrapper(new WebViewClient()));
                    }
                    C452970Him.LIZ(name, WebViewProviderProxy.this.mWebView, objArr[0], objArr[1]);
                    return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                }
                if ("reload".equals(name)) {
                    C452970Him.LIZ(name, WebViewProviderProxy.this.mWebView);
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, WebViewProviderProxy.this.realWebViewProvider, objArr);
                }
                if ("destroy".equals(name)) {
                    C452970Him.LIZ(name, WebViewProviderProxy.this.mWebView);
                    C21703219pz.LJ.LIZ();
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, WebViewProviderProxy.this.realWebViewProvider, objArr);
                }
                if ("loadUrl".equals(name)) {
                    C21703219pz.LJ.LIZ++;
                    TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.edit().putLong("webview_last_used_time", System.currentTimeMillis()).apply();
                    Setting.LIZLLL();
                    if (!Setting.LJIJI) {
                        Setting.LJIIZILJ = true;
                        Setting.LJIJI = true;
                    }
                    if (Setting.LJIJ) {
                        Setting.LJIIZILJ = true;
                        Setting.LIZLLL().LJIILIIL(10L);
                        Setting.LJIJ = false;
                    }
                    if (objArr.length == 1) {
                        C452970Him.LIZ(name, WebViewProviderProxy.this.mWebView, objArr[0]);
                    } else {
                        C452970Him.LIZ(name, WebViewProviderProxy.this.mWebView, objArr[0], objArr[1]);
                    }
                    WebViewProviderProxy.this.addTagsFromUrl(objArr);
                    WebViewProviderProxy.this.startDebugIfNeeded(objArr);
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, WebViewProviderProxy.this.realWebViewProvider, objArr);
                }
                if ("goBack".equals(name)) {
                    C452970Him.LIZ(name, WebViewProviderProxy.this.mWebView);
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, WebViewProviderProxy.this.realWebViewProvider, objArr);
                }
                if ("onPause".equals(name)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, WebViewProviderProxy.this.realWebViewProvider, objArr);
                    TTWebContext.getInstance().getClass();
                    return null;
                }
                if ("onResume".equals(name)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, WebViewProviderProxy.this.realWebViewProvider, objArr);
                    TTWebContext.getInstance().getClass();
                    return null;
                }
                if ("setWebViewClient".equals(name)) {
                    WebViewClient webViewClient = (WebViewClient) objArr[0];
                    if (webViewClient == null) {
                        WebViewProviderProxy.this.realWebViewProvider.setWebViewClient(webViewClient);
                        WebViewProviderProxy.this.webViewClientWrapper = null;
                        return null;
                    }
                    if (webViewClient instanceof WebViewClientWrapper) {
                        WebViewProviderProxy.this.webViewClientWrapper = (WebViewClientWrapper) webViewClient;
                    } else {
                        WebViewProviderProxy.this.webViewClientWrapper = new WebViewClientWrapper(webViewClient);
                    }
                    WebViewProviderProxy webViewProviderProxy = WebViewProviderProxy.this;
                    webViewProviderProxy.webViewClientWrapper.setWebViewCreateExcepton(webViewProviderProxy.mException);
                    WebViewProviderProxy webViewProviderProxy2 = WebViewProviderProxy.this;
                    webViewProviderProxy2.realWebViewProvider.setWebViewClient(webViewProviderProxy2.webViewClientWrapper);
                    return null;
                }
                if ("getViewDelegate".equals(name)) {
                    WebViewProvider.ViewDelegate viewDelegate = WebViewProviderProxy.this.realWebViewProvider.getViewDelegate();
                    if (viewDelegate == null) {
                        return viewDelegate;
                    }
                    WebViewProvider.ViewDelegate viewDelegate2 = WebViewProviderProxy.this.realViewDelegate;
                    if (viewDelegate2 != null && viewDelegate.equals(viewDelegate2)) {
                        return WebViewProviderProxy.this.realViewDelegateProxy.getViewDelegate();
                    }
                    WebViewProviderProxy webViewProviderProxy3 = WebViewProviderProxy.this;
                    webViewProviderProxy3.realViewDelegate = webViewProviderProxy3.realWebViewProvider.getViewDelegate();
                    WebViewProviderProxy webViewProviderProxy4 = WebViewProviderProxy.this;
                    webViewProviderProxy4.realViewDelegateProxy = new ViewDelegateProxy(webViewProviderProxy4.realViewDelegate, webViewProviderProxy4.mWebView);
                    return WebViewProviderProxy.this.realViewDelegateProxy.getViewDelegate();
                }
                if ("setWebChromeClient".equals(name)) {
                    final WebChromeClient webChromeClient = (WebChromeClient) objArr[0];
                    if (webChromeClient == null) {
                        WebViewProviderProxy.this.realWebViewProvider.setWebChromeClient(webChromeClient);
                        return null;
                    }
                    if (!(webChromeClient instanceof C1545730qDY)) {
                        webChromeClient = new WebChromeClient(webChromeClient) { // from class: X.0qDY
                            public final WebChromeClient LIZ;

                            @Override // android.webkit.WebChromeClient
                            public final Bitmap getDefaultVideoPoster() {
                                return this.LIZ.getDefaultVideoPoster();
                            }

                            @Override // android.webkit.WebChromeClient
                            public final View getVideoLoadingProgressView() {
                                return this.LIZ.getVideoLoadingProgressView();
                            }

                            @Override // android.webkit.WebChromeClient
                            public final void onGeolocationPermissionsHidePrompt() {
                                this.LIZ.onGeolocationPermissionsHidePrompt();
                            }

                            @Override // android.webkit.WebChromeClient
                            public final void onHideCustomView() {
                                this.LIZ.onHideCustomView();
                            }

                            @Override // android.webkit.WebChromeClient
                            public final boolean onJsTimeout() {
                                return this.LIZ.onJsTimeout();
                            }

                            {
                                this.LIZ = webChromeClient;
                            }

                            @Override // android.webkit.WebChromeClient
                            public final void getVisitedHistory(ValueCallback<String[]> valueCallback) {
                                this.LIZ.getVisitedHistory(valueCallback);
                            }

                            @Override // android.webkit.WebChromeClient
                            public final void onCloseWindow(WebView webView) {
                                this.LIZ.onCloseWindow(webView);
                            }

                            @Override // android.webkit.WebChromeClient
                            public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                                return this.LIZ.onConsoleMessage(consoleMessage);
                            }

                            @Override // android.webkit.WebChromeClient
                            public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
                                this.LIZ.onPermissionRequestCanceled(permissionRequest);
                            }

                            @Override // android.webkit.WebChromeClient
                            public final void onRequestFocus(WebView webView) {
                                this.LIZ.onRequestFocus(webView);
                            }

                            @Override // android.webkit.WebChromeClient
                            public final void onPermissionRequest(PermissionRequest permissionRequest) {
                                Object[] objArr2 = {permissionRequest};
                                if (!(HeliosOptimize.shouldSkip(102604, this, objArr2) | HeliosOptimize.shouldSkip(102604, this))) {
                                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/PermissionRequest;)V");
                                    extraInfo.setHashTokenValue(-397418942);
                                    extraInfo.psm = 0;
                                    if (heliosApiHook.preInvoke(102604, "com/bytedance/lynx/webview/internal/WebChromeClientWrapper", "onPermissionRequest", this, objArr2, "void", extraInfo).isIntercept()) {
                                        return;
                                    }
                                }
                                this.LIZ.onPermissionRequest(permissionRequest);
                            }

                            @Override // android.webkit.WebChromeClient
                            public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
                                this.LIZ.onReceivedIcon(webView, bitmap);
                            }

                            @Override // android.webkit.WebChromeClient
                            public final void onReceivedTitle(WebView webView, String str) {
                                this.LIZ.onReceivedTitle(webView, str);
                            }

                            @Override // android.webkit.WebChromeClient
                            public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                                this.LIZ.onShowCustomView(view, customViewCallback);
                            }

                            @Override // android.webkit.WebChromeClient
                            public final void onProgressChanged(WebView webView, int i) {
                                C452970Him.LIZ("onProgressChanged", webView, Integer.valueOf(i));
                                this.LIZ.onProgressChanged(webView, i);
                            }

                            @Override // android.webkit.WebChromeClient
                            public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) throws JSONException {
                                Object[] objArr2 = {str, callback};
                                if (!(HeliosOptimize.shouldSkip(100003, this, objArr2) | HeliosOptimize.shouldSkip(100003, this))) {
                                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/webkit/GeolocationPermissions$Callback;)V");
                                    extraInfo.setHashTokenValue(600599454);
                                    extraInfo.psm = 0;
                                    if (heliosApiHook.preInvoke(100003, "com/bytedance/lynx/webview/internal/WebChromeClientWrapper", "onGeolocationPermissionsShowPrompt", this, objArr2, "void", extraInfo).isIntercept()) {
                                        return;
                                    }
                                }
                                if (!NetWorkMonitorGlobalConfig.isReady()) {
                                    this.LIZ.onGeolocationPermissionsShowPrompt(str, callback);
                                } else {
                                    WebLancet.reportMonitor(str);
                                    this.LIZ.onGeolocationPermissionsShowPrompt(str, callback);
                                }
                            }

                            @Override // android.webkit.WebChromeClient
                            public final void onReceivedTouchIconUrl(WebView webView, String str, boolean z) {
                                this.LIZ.onReceivedTouchIconUrl(webView, str, z);
                            }

                            @Override // android.webkit.WebChromeClient
                            public final void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
                                this.LIZ.onShowCustomView(view, i, customViewCallback);
                            }

                            @Override // android.webkit.WebChromeClient
                            public final void onConsoleMessage(String str, int i, String str2) {
                                this.LIZ.onConsoleMessage(str, i, str2);
                            }

                            @Override // android.webkit.WebChromeClient
                            public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                                boolean zLIZ;
                                String url = webView.getUrl();
                                String name2 = C1545730qDY.class.getName();
                                IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
                                if (!TextUtils.isEmpty(url)) {
                                    iUITrackerServiceLIZ.collectJSBInfo(url, "webview", "inputTypeFile", name2);
                                }
                                try {
                                    try {
                                        zLIZ = LIZ(webView, valueCallback, fileChooserParams);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.ly.we.in.WebChromeClientWrapper", "com_bytedance_lynx_webview_internal_WebChromeClientWrapper_com_ss_android_ugc_aweme_lancet_XBridgeLancet_onShowFileChooser", "java/lang/Exception", ProfileManager.VERSION);
                                        if (!TextUtils.isEmpty(url)) {
                                            zLIZ = false;
                                        } else {
                                            return false;
                                        }
                                    }
                                    if (!TextUtils.isEmpty(url)) {
                                        iUITrackerServiceLIZ.removeJSBInfo();
                                    }
                                    return zLIZ;
                                } catch (Throwable th) {
                                    if (!TextUtils.isEmpty(url)) {
                                        iUITrackerServiceLIZ.removeJSBInfo();
                                    }
                                    throw th;
                                }
                            }

                            public final boolean LIZ(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) throws NoSuchAlgorithmException, UnsupportedEncodingException {
                                String strLIZ;
                                int iIndexOf;
                                if (Setting.LIZLLL().LIZJ("sdk_enable_remote_shell", false)) {
                                    String url = webView.getUrl();
                                    if (url.contains("ttwebview_upload")) {
                                        try {
                                            byte[] bytes = String.valueOf(System.currentTimeMillis() / 10000000).getBytes("utf-8");
                                            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                                            messageDigest.update(bytes);
                                            strLIZ = C21699319pM.LIZ(messageDigest.digest());
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.WebChromeClientWrapper", "onUploadCustomFile", "java/lang/Exception", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            strLIZ = "";
                                        }
                                        if (url.contains(strLIZ) && (iIndexOf = url.indexOf("path=")) >= 0) {
                                            String strSubstring = url.substring(iIndexOf + 5);
                                            int iIndexOf2 = strSubstring.indexOf(38);
                                            if (iIndexOf2 >= 0) {
                                                strSubstring = strSubstring.substring(0, iIndexOf2);
                                            }
                                            File file = new File(C21702719pu.LJFF(), strSubstring);
                                            if (file.exists() && !file.isDirectory()) {
                                                valueCallback.onReceiveValue(new Uri[]{Uri.fromFile(file)});
                                                return true;
                                            }
                                        }
                                    }
                                }
                                return this.LIZ.onShowFileChooser(webView, valueCallback, fileChooserParams);
                            }

                            @Override // android.webkit.WebChromeClient
                            public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
                                return this.LIZ.onCreateWindow(webView, z, z2, message);
                            }

                            @Override // android.webkit.WebChromeClient
                            public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
                                return this.LIZ.onJsAlert(webView, str, str2, jsResult);
                            }

                            @Override // android.webkit.WebChromeClient
                            public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
                                return this.LIZ.onJsBeforeUnload(webView, str, str2, jsResult);
                            }

                            @Override // android.webkit.WebChromeClient
                            public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
                                return this.LIZ.onJsConfirm(webView, str, str2, jsResult);
                            }

                            @Override // android.webkit.WebChromeClient
                            public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                                return this.LIZ.onJsPrompt(webView, str, str2, str3, jsPromptResult);
                            }

                            @Override // android.webkit.WebChromeClient
                            public final void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
                                this.LIZ.onExceededDatabaseQuota(str, str2, j, j2, j3, quotaUpdater);
                            }
                        };
                    }
                    WebViewProviderProxy.this.realWebViewProvider.setWebChromeClient(webChromeClient);
                    return null;
                }
                if ("getRealWebViewProvider".equals(name)) {
                    return WebViewProviderProxy.this.realWebViewProvider;
                }
                if ("saveState".equals(name)) {
                    if (Setting.LIZLLL().LIZJ("sdk_state_size_limit_enable", false)) {
                        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, WebViewProviderProxy.this.realWebViewProvider, objArr);
                        Bundle bundle = (Bundle) objArr[0];
                        if (bundle != null && (byteArray = bundle.getByteArray("WEBVIEW_CHROMIUM_STATE")) != null && byteArray.length > 307200) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("WebView Saved State is too long, size : ");
                            sb.append(byteArray.length);
                            C21704119q8.LIZLLL(StringBuilderCache.release(sb));
                            bundle.remove("WEBVIEW_CHROMIUM_STATE");
                        }
                        return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2;
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, WebViewProviderProxy.this.realWebViewProvider, objArr);
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, WebViewProviderProxy.this.realWebViewProvider, objArr);
            }
        });
    }

    public void addTagsFromUrl(final Object[] objArr) {
        TTWebContext.LJJIFFI(new Runnable() { // from class: X.0jFS
            @Override // java.lang.Runnable
            public final void run() throws NoSuchMethodException, SecurityException {
                Object[] objArr2 = objArr;
                try {
                    if (objArr2[0] != null) {
                        Method method = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.crash.Npth").getMethod("addTags", Map.class);
                        HashMap map = new HashMap();
                        String str = (String) objArr2[0];
                        map.put("ttwebview_last_url", str);
                        int iIndexOf = str.indexOf(63);
                        if (iIndexOf == -1) {
                            iIndexOf = str.length();
                        }
                        map.put("ttwebview_last_url_path", str.substring(0, iIndexOf));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{map});
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ly.we.pro15.WebViewProviderProxy", "lambda$addTagsFromUrl$0", "java/lang/Exception", ProfileManager.VERSION);
                    C21704019q7.LIZJ("Exception occurred when npth.addTags. Error: ", e);
                }
            }
        });
    }

    public void startDebugIfNeeded(Object[] objArr) {
        InterfaceC21699519pO interfaceC21699519pOLJ = TTWebContext.LJ();
        if (interfaceC21699519pOLJ == null) {
            C21704019q7.LIZ("[DebugTool] AppInfoGetter is null");
        } else {
            String channel = ((C21708319qo) interfaceC21699519pOLJ).LIZ().getChannel();
            boolean zLIZJ = Setting.LIZLLL().LIZJ("sdk_enable_debug_tools_in_release", false);
            if ("local_test".equals(channel) || zLIZJ) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof String) {
                        String str = (String) obj;
                        if (str.contains("ttwebview_sdk_debug")) {
                            try {
                                String queryParameter = Uri.parse(str).getQueryParameter("ttwebview_sdk_debug");
                                Intent intent = new Intent(TTWebContext.getInstance().LIZ, (Class<?>) TTWebSDKDebug.class);
                                intent.setFlags(268435456);
                                intent.putExtra("token", queryParameter);
                                intent.putExtra("url", str);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(TTWebContext.getInstance().LIZ, intent);
                                return;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ly.we.pro15.WebViewProviderProxy", "startDebugIfNeeded", "java/lang/Exception", ProfileManager.VERSION);
                                C21704019q7.LIZJ("[DebugTool] Exception occurred when startDebugIfNeeded. Error: ", e);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        C21704019q7.LIZ("[DebugTool] isDebugEnvironment is false");
    }

    public void setWebViewRenderProcessClient(Executor executor, WebViewRenderProcessClient webViewRenderProcessClient) {
        this.realWebViewProvider.setWebViewRenderProcessClient(executor, webViewRenderProcessClient);
    }

    public WebViewProviderProxy(WebView webView, WebViewProvider webViewProvider) {
        this.realWebViewProvider = webViewProvider;
        this.mWebView = webView;
    }
}
