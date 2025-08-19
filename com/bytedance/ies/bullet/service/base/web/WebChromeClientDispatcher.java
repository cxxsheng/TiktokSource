package com.bytedance.ies.bullet.service.base.web;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.bullet.service.base.YieldError;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.lancet.WebLancet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes26.dex */
public class WebChromeClientDispatcher extends WebChromeClient {
    public final CopyOnWriteArrayList<WebChromeClientDelegate> LIZ = new CopyOnWriteArrayList<>();

    public final CopyOnWriteArrayList<WebChromeClientDelegate> getWebChromeClientDelegates() {
        return this.LIZ;
    }

    public final void clear() {
        this.LIZ.clear();
    }

    @Override // android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                return it.next().getDefaultVideoPoster();
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "gdefvipos2", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        return super.getDefaultVideoPoster();
    }

    @Override // android.webkit.WebChromeClient
    public final View getVideoLoadingProgressView() {
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                return it.next().getVideoLoadingProgressView();
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "gviloapro2v", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        return super.getVideoLoadingProgressView();
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        super.onGeolocationPermissionsHidePrompt();
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onGeolocationPermissionsHidePrompt();
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "ogeoper4hipro13", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        super.onHideCustomView();
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onHideCustomView();
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "ohicusv", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    public final void addWebChromeClient(WebChromeClientDelegate webChromeClient) {
        Intrinsics.checkNotNullParameter(webChromeClient, "webChromeClient");
        this.LIZ.add(webChromeClient);
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        super.onPermissionRequestCanceled(permissionRequest);
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onPermissionRequestCanceled(permissionRequest);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "onPermissionRequestCanceled", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        Object[] objArr = {permissionRequest};
        if (!(HeliosOptimize.shouldSkip(102604, this, objArr) | HeliosOptimize.shouldSkip(102604, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/PermissionRequest;)V");
            extraInfo.setHashTokenValue(702352918);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(102604, "com/bytedance/ies/bullet/service/base/web/WebChromeClientDispatcher", "onPermissionRequest", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onPermissionRequest(permissionRequest);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "opere", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    public final void openFileChooser(ValueCallback<Uri> uploadMsg) {
        Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().openFileChooser(uploadMsg);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "opficho1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    public final void addWebChromeClient(int i, WebChromeClientDelegate webChromeClient) {
        Intrinsics.checkNotNullParameter(webChromeClient, "webChromeClient");
        this.LIZ.add(i, webChromeClient);
    }

    public final void LIZ(String str, GeolocationPermissions.Callback callback) throws JSONException {
        super.onGeolocationPermissionsShowPrompt(str, callback);
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onGeolocationPermissionsShowPrompt(str, callback);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "com_bytedance_ies_bullet_service_base_web_WebChromeClientDispatcher__onGeolocationPermissionsShowPrompt$___twin___", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onProgressChanged(webView, i);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "opro2cha1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onReceivedTitle(webView, str);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "orec3tit", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, customViewCallback);
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onShowCustomView(view, customViewCallback);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "oscusv", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    public final void openFileChooser(ValueCallback<Uri> uploadMsg, String acceptType) {
        Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
        Intrinsics.checkNotNullParameter(acceptType, "acceptType");
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().openFileChooser(uploadMsg, acceptType);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "opficho1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) throws JSONException {
        Object[] objArr = {str, callback};
        if (!(HeliosOptimize.shouldSkip(100003, this, objArr) | HeliosOptimize.shouldSkip(100003, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/webkit/GeolocationPermissions$Callback;)V");
            extraInfo.setHashTokenValue(1700371314);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(100003, "com/bytedance/ies/bullet/service/base/web/WebChromeClientDispatcher", "onGeolocationPermissionsShowPrompt", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            LIZ(str, callback);
        } else {
            WebLancet.reportMonitor(str);
            LIZ(str, callback);
        }
    }

    public final boolean LIZIZ(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                return it.next().onShowFileChooser(webView, valueCallback, fileChooserParams);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "com_bytedance_ies_bullet_service_base_web_WebChromeClientDispatcher__onShowFileChooser$___twin___", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        return super.onShowFileChooser(webView, valueCallback, fileChooserParams);
    }

    @Override // android.webkit.WebChromeClient
    public final void onConsoleMessage(String str, int i, String str2) {
        super.onConsoleMessage(str, i, str2);
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onConsoleMessage(str, i, str2);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "ocon39me", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, i, customViewCallback);
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onShowCustomView(view, i, customViewCallback);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "oscusv", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        boolean zLIZIZ;
        String url = webView.getUrl();
        String name = getClass().getName();
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!TextUtils.isEmpty(url)) {
            iUITrackerServiceLIZ.collectJSBInfo(url, "webview", "inputTypeFile", name);
        }
        try {
            try {
                zLIZIZ = LIZIZ(webView, valueCallback, fileChooserParams);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "com_bytedance_ies_bullet_service_base_web_WebChromeClientDispatcher_com_ss_android_ugc_aweme_lancet_XBridgeLancet_onShowFileChooser", "java/lang/Exception", ProfileManager.VERSION);
                if (!TextUtils.isEmpty(url)) {
                    zLIZIZ = false;
                } else {
                    return false;
                }
            }
            if (!TextUtils.isEmpty(url)) {
                iUITrackerServiceLIZ.removeJSBInfo();
            }
            return zLIZIZ;
        } catch (Throwable th) {
            if (!TextUtils.isEmpty(url)) {
                iUITrackerServiceLIZ.removeJSBInfo();
            }
            throw th;
        }
    }

    public final void openFileChooser(ValueCallback<Uri> uploadMsg, String acceptType, String capture) {
        Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
        Intrinsics.checkNotNullParameter(acceptType, "acceptType");
        Intrinsics.checkNotNullParameter(capture, "capture");
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().openFileChooser(uploadMsg, acceptType, capture);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "opficho1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                return it.next().onJsAlert(webView, str, str2, jsResult);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "ojsale", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        return super.onJsAlert(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                return it.next().onJsBeforeUnload(webView, str, str2, jsResult);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "ojsbeunl", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        return super.onJsBeforeUnload(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                return it.next().onJsConfirm(webView, str, str2, jsResult);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "ojscon13", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        return super.onJsConfirm(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        Iterator<WebChromeClientDelegate> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                return it.next().onJsPrompt(webView, str, str2, str3, jsPromptResult);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.web7", "ojspro13", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
    }
}
