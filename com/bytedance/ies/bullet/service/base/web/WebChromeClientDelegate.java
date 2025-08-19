package com.bytedance.ies.bullet.service.base.web;

import X.InterfaceC1545140qCb;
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
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes26.dex */
public class WebChromeClientDelegate extends WebChromeClient {
    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) throws JSONException {
        Object[] objArr = {str, callback};
        if (!(HeliosOptimize.shouldSkip(100003, this, objArr) | HeliosOptimize.shouldSkip(100003, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/webkit/GeolocationPermissions$Callback;)V");
            extraInfo.setHashTokenValue(1516304784);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(100003, "com/bytedance/ies/bullet/service/base/web/WebChromeClientDelegate", "onGeolocationPermissionsShowPrompt", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        com_bytedance_ies_bullet_service_base_web_WebChromeClientDelegate_com_ss_android_ugc_aweme_net_lancet_WebLancet_onGeolocationPermissionsShowPrompt(this, str, callback);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        return com_bytedance_ies_bullet_service_base_web_WebChromeClientDelegate_com_ss_android_ugc_aweme_lancet_XBridgeLancet_onShowFileChooser(this, webView, valueCallback, fileChooserParams);
    }

    public void openFileChooser(ValueCallback<Uri> uploadMsg) {
        Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
    }

    public void openFileChooser(ValueCallback<Uri> uploadMsg, String acceptType) {
        Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
        Intrinsics.checkNotNullParameter(acceptType, "acceptType");
    }

    public void openFileChooser(ValueCallback<Uri> uploadMsg, String acceptType, String capture) {
        Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
        Intrinsics.checkNotNullParameter(acceptType, "acceptType");
        Intrinsics.checkNotNullParameter(capture, "capture");
    }

    @Override // android.webkit.WebChromeClient
    public Bitmap getDefaultVideoPoster() {
        throw new YieldError("An operation is not implemented");
    }

    @Override // android.webkit.WebChromeClient
    public View getVideoLoadingProgressView() {
        throw new YieldError("An operation is not implemented");
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsHidePrompt() {
        throw new YieldError("An operation is not implemented");
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(final PermissionRequest permissionRequest) {
        IPermissionRequest iPermissionRequest;
        Object[] objArr = {permissionRequest};
        if (!(HeliosOptimize.shouldSkip(102604, this, objArr) | HeliosOptimize.shouldSkip(102604, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/PermissionRequest;)V");
            extraInfo.setHashTokenValue(518286388);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(102604, "com/bytedance/ies/bullet/service/base/web/WebChromeClientDelegate", "onPermissionRequest", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        if (permissionRequest != null) {
            iPermissionRequest = new IPermissionRequest() { // from class: X.0JSA
                @Override // com.bytedance.ies.bullet.service.base.web.IPermissionRequest
                public final Uri getOrigin() {
                    return permissionRequest.getOrigin();
                }

                @Override // com.bytedance.ies.bullet.service.base.web.IPermissionRequest
                public final String[] getResources() {
                    String[] resources = permissionRequest.getResources();
                    if (resources == null) {
                        return new String[0];
                    }
                    return resources;
                }

                @Override // com.bytedance.ies.bullet.service.base.web.IPermissionRequest
                public final void deny() {
                    PermissionRequest permissionRequest2 = permissionRequest;
                    if (!HeliosOptimize.shouldSkip(102606, permissionRequest2)) {
                        Object[] objArr2 = new Object[0];
                        if (!HeliosOptimize.shouldSkip(102606, permissionRequest2, objArr2)) {
                            HeliosApiHook heliosApiHook2 = new HeliosApiHook();
                            ExtraInfo extraInfo2 = new ExtraInfo(false, "()V");
                            extraInfo2.setHashTokenValue(469099265);
                            extraInfo2.psm = 0;
                            if (heliosApiHook2.preInvoke(102606, "android/webkit/PermissionRequest", "deny", permissionRequest2, objArr2, "void", extraInfo2).isIntercept()) {
                                return;
                            }
                        }
                    }
                    permissionRequest2.deny();
                }

                @Override // com.bytedance.ies.bullet.service.base.web.IPermissionRequest
                public final void grant(String[] resources) {
                    Intrinsics.checkNotNullParameter(resources, "resources");
                    PermissionRequest permissionRequest2 = permissionRequest;
                    if (!HeliosOptimize.shouldSkip(102605, permissionRequest2)) {
                        Object[] objArr2 = {resources};
                        if (!HeliosOptimize.shouldSkip(102605, permissionRequest2, objArr2)) {
                            HeliosApiHook heliosApiHook2 = new HeliosApiHook();
                            ExtraInfo extraInfo2 = new ExtraInfo(false, "([Ljava/lang/String;)V");
                            extraInfo2.setHashTokenValue(1406717478);
                            extraInfo2.psm = 0;
                            if (heliosApiHook2.preInvoke(102605, "android/webkit/PermissionRequest", "grant", permissionRequest2, objArr2, "void", extraInfo2).isIntercept()) {
                                return;
                            }
                        }
                    }
                    permissionRequest2.grant(resources);
                }
            };
        } else {
            iPermissionRequest = null;
        }
        onPermissionRequest(iPermissionRequest);
    }

    public void onPermissionRequest(IPermissionRequest iPermissionRequest) {
        Object[] objArr = {iPermissionRequest};
        if (!(HeliosOptimize.shouldSkip(102604, this, objArr) | HeliosOptimize.shouldSkip(102604, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Lcom/bytedance/ies/bullet/service/base/web/IPermissionRequest;)V");
            extraInfo.setHashTokenValue(1628691092);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(102604, "com/bytedance/ies/bullet/service/base/web/WebChromeClientDelegate", "onPermissionRequest", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        throw new YieldError("An operation is not implemented");
    }

    public void com_bytedance_ies_bullet_service_base_web_WebChromeClientDelegate__onGeolocationPermissionsShowPrompt$___twin___(String str, GeolocationPermissions.Callback callback) {
        throw new YieldError("An operation is not implemented");
    }

    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, InterfaceC1545140qCb interfaceC1545140qCb) {
        throw new YieldError("An operation is not implemented");
    }

    public boolean com_bytedance_ies_bullet_service_base_web_WebChromeClientDelegate__onShowFileChooser$___twin___(WebView webView, ValueCallback<Uri[]> valueCallback, final WebChromeClient.FileChooserParams fileChooserParams) {
        InterfaceC1545140qCb interfaceC1545140qCb;
        if (fileChooserParams != null) {
            interfaceC1545140qCb = new InterfaceC1545140qCb() { // from class: X.0qC1
                @Override // X.InterfaceC1545140qCb
                public final boolean LIZ() {
                    return fileChooserParams.isCaptureEnabled();
                }

                @Override // X.InterfaceC1545140qCb
                public final String[] LIZIZ() {
                    return fileChooserParams.getAcceptTypes();
                }

                @Override // X.InterfaceC1545140qCb
                public final boolean LIZJ() {
                    if (fileChooserParams.getMode() == 1) {
                        return true;
                    }
                    return false;
                }
            };
        } else {
            interfaceC1545140qCb = null;
        }
        return onShowFileChooser(webView, valueCallback, interfaceC1545140qCb);
    }

    public static void com_bytedance_ies_bullet_service_base_web_WebChromeClientDelegate_com_ss_android_ugc_aweme_net_lancet_WebLancet_onGeolocationPermissionsShowPrompt(WebChromeClientDelegate webChromeClientDelegate, String str, GeolocationPermissions.Callback callback) throws JSONException {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            webChromeClientDelegate.com_bytedance_ies_bullet_service_base_web_WebChromeClientDelegate__onGeolocationPermissionsShowPrompt$___twin___(str, callback);
        } else {
            WebLancet.reportMonitor(str);
            webChromeClientDelegate.com_bytedance_ies_bullet_service_base_web_WebChromeClientDelegate__onGeolocationPermissionsShowPrompt$___twin___(str, callback);
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        throw new YieldError("An operation is not implemented");
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        throw new YieldError("An operation is not implemented");
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        throw new YieldError("An operation is not implemented");
    }

    public static boolean com_bytedance_ies_bullet_service_base_web_WebChromeClientDelegate_com_ss_android_ugc_aweme_lancet_XBridgeLancet_onShowFileChooser(WebChromeClientDelegate webChromeClientDelegate, WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        boolean zCom_bytedance_ies_bullet_service_base_web_WebChromeClientDelegate__onShowFileChooser$___twin___;
        String url = webView.getUrl();
        String name = webChromeClientDelegate.getClass().getName();
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!TextUtils.isEmpty(url)) {
            iUITrackerServiceLIZ.collectJSBInfo(url, "webview", "inputTypeFile", name);
        }
        try {
            try {
                zCom_bytedance_ies_bullet_service_base_web_WebChromeClientDelegate__onShowFileChooser$___twin___ = webChromeClientDelegate.com_bytedance_ies_bullet_service_base_web_WebChromeClientDelegate__onShowFileChooser$___twin___(webView, valueCallback, fileChooserParams);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.web.WebChromeClientDelegate", "com_bytedance_ies_bullet_service_base_web_WebChromeClientDelegate_com_ss_android_ugc_aweme_lancet_XBridgeLancet_onShowFileChooser", "java/lang/Exception", ProfileManager.VERSION);
                if (!TextUtils.isEmpty(url)) {
                    zCom_bytedance_ies_bullet_service_base_web_WebChromeClientDelegate__onShowFileChooser$___twin___ = false;
                } else {
                    return false;
                }
            }
            if (!TextUtils.isEmpty(url)) {
                iUITrackerServiceLIZ.removeJSBInfo();
            }
            return zCom_bytedance_ies_bullet_service_base_web_WebChromeClientDelegate__onShowFileChooser$___twin___;
        } catch (Throwable th) {
            if (!TextUtils.isEmpty(url)) {
                iUITrackerServiceLIZ.removeJSBInfo();
            }
            throw th;
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        throw new YieldError("An operation is not implemented");
    }
}
