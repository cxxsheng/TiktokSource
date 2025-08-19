package com.bytedance.ies.android.rifle;

import X.C1526630pik;
import X.C1526720pit;
import X.InterfaceC1526640pil;
import X.InterfaceC1526670pio;
import X.InterfaceC1526680pip;
import X.InterfaceC1541330q6S;
import X.InterfaceC1543990qAk;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.HttpAuthHandler;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.rifle.RifleWebImplProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.global.IGlobalOfflineDepend;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.IJavascriptInterfaceDelegate;
import com.bytedance.ies.bullet.kit.web.WebKitView;
import com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig;
import com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService;
import com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService;
import com.bytedance.ies.bullet.service.base.YieldError;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IWebJsBridge;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.xbridge.platform.web.WebPlatformDataProcessor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.lancet.WebLancet;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes26.dex */
public final class RifleWebImplProvider implements InterfaceC1526670pio {
    public static final C1526630pik Companion = new Object() { // from class: X.0pik
    };
    public static InterfaceC1526640pil depend;

    @Override // X.InterfaceC1526670pio
    public InterfaceC1543990qAk getWebRootContainerDelegate(InterfaceC1541330q6S interfaceC1541330q6S) {
        return null;
    }

    @Override // X.InterfaceC1526670pio
    public IWebGlobalConfigService getWebGlobalConfigService() {
        return new BaseWebGlobalConfigService() { // from class: X.0q65
            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
            public final Class<? extends ISchemaModel> getModelType() {
                return C1543400q9n.class;
            }

            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
            public final IJavascriptInterfaceDelegate createJavascriptInterfaceDelegate(ContextProviderFactory contextProviderFactory) {
                InterfaceC1542060q7d interfaceC1542060q7d = (InterfaceC1542060q7d) contextProviderFactory.provideInstance(InterfaceC1542060q7d.class);
                if (interfaceC1542060q7d != null) {
                    interfaceC1542060q7d.LJ();
                }
                return super.createJavascriptInterfaceDelegate(contextProviderFactory);
            }

            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
            public final BulletWebChromeClient createWebChromeClientDelegate(ContextProviderFactory contextProviderFactory) {
                final BulletWebChromeClient bulletWebChromeClientLJI;
                InterfaceC1542060q7d interfaceC1542060q7d = (InterfaceC1542060q7d) contextProviderFactory.provideInstance(InterfaceC1542060q7d.class);
                if (interfaceC1542060q7d != null) {
                    bulletWebChromeClientLJI = interfaceC1542060q7d.LJI();
                } else {
                    bulletWebChromeClientLJI = null;
                }
                return new BulletWebChromeClient() { // from class: X.0qBt
                    @Override // android.webkit.WebChromeClient
                    public final void onHideCustomView() {
                        BulletWebChromeClient bulletWebChromeClient = bulletWebChromeClientLJI;
                        if (bulletWebChromeClient != null) {
                            bulletWebChromeClient.onHideCustomView();
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
                    public final void onGeolocationPermissionsHidePrompt() {
                        BulletWebChromeClient bulletWebChromeClient = bulletWebChromeClientLJI;
                        if (bulletWebChromeClient != null) {
                            try {
                                bulletWebChromeClient.onGeolocationPermissionsHidePrompt();
                                return;
                            } catch (YieldError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1", "ogeoper4hipro13", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                            }
                        }
                        super.onGeolocationPermissionsHidePrompt();
                    }

                    @Override // com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient
                    public final void setWebKitViewService(IWebKitViewService iWebKitViewService) {
                        super.setWebKitViewService(iWebKitViewService);
                        BulletWebChromeClient bulletWebChromeClient = bulletWebChromeClientLJI;
                        if (bulletWebChromeClient != null) {
                            bulletWebChromeClient.setWebKitViewService(iWebKitViewService);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
                    public final void onPermissionRequest(PermissionRequest permissionRequest) {
                        Object[] objArr = {permissionRequest};
                        if (!(HeliosOptimize.shouldSkip(102604, this, objArr) | HeliosOptimize.shouldSkip(102604, this))) {
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/PermissionRequest;)V");
                            extraInfo.setHashTokenValue(-988915982);
                            extraInfo.psm = 0;
                            if (heliosApiHook.preInvoke(102604, "com/bytedance/ies/android/rifle/initializer/RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1", "onPermissionRequest", this, objArr, "void", extraInfo).isIntercept()) {
                                return;
                            }
                        }
                        BulletWebChromeClient bulletWebChromeClient = bulletWebChromeClientLJI;
                        if (bulletWebChromeClient != null) {
                            try {
                                bulletWebChromeClient.onPermissionRequest(permissionRequest);
                                return;
                            } catch (YieldError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1", "opere", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                            }
                        }
                        super.onPermissionRequest(permissionRequest);
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
                    public final void openFileChooser(ValueCallback<Uri> valueCallback) {
                        BulletWebChromeClient bulletWebChromeClient = bulletWebChromeClientLJI;
                        if (bulletWebChromeClient != null) {
                            try {
                                bulletWebChromeClient.openFileChooser(valueCallback);
                                return;
                            } catch (YieldError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1", "opficho1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                            }
                        }
                        super.openFileChooser(valueCallback);
                    }

                    @Override // android.webkit.WebChromeClient
                    public final void onReceivedTitle(WebView webView, String str) {
                        BulletWebChromeClient bulletWebChromeClient = bulletWebChromeClientLJI;
                        if (bulletWebChromeClient != null) {
                            bulletWebChromeClient.onReceivedTitle(webView, str);
                        }
                    }

                    @Override // android.webkit.WebChromeClient
                    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                        BulletWebChromeClient bulletWebChromeClient = bulletWebChromeClientLJI;
                        if (bulletWebChromeClient != null) {
                            bulletWebChromeClient.onShowCustomView(view, customViewCallback);
                        }
                    }

                    @Override // android.webkit.WebChromeClient
                    public final void onProgressChanged(WebView webView, int i) {
                        BulletWebChromeClient bulletWebChromeClient = bulletWebChromeClientLJI;
                        if (bulletWebChromeClient != null) {
                            try {
                                bulletWebChromeClient.onProgressChanged(webView, i);
                                return;
                            } catch (YieldError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1", "opro2cha1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                            }
                        }
                        super.onProgressChanged(webView, i);
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
                    public final void openFileChooser(ValueCallback<Uri> valueCallback, String str) {
                        BulletWebChromeClient bulletWebChromeClient = bulletWebChromeClientLJI;
                        if (bulletWebChromeClient != null) {
                            try {
                                bulletWebChromeClient.openFileChooser(valueCallback, str);
                                return;
                            } catch (YieldError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1", "opficho1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                            }
                        }
                        super.openFileChooser(valueCallback, str);
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
                    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) throws JSONException {
                        Object[] objArr = {str, callback};
                        if (!(HeliosOptimize.shouldSkip(100003, this, objArr) | HeliosOptimize.shouldSkip(100003, this))) {
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/webkit/GeolocationPermissions$Callback;)V");
                            extraInfo.setHashTokenValue(9102414);
                            extraInfo.psm = 0;
                            if (heliosApiHook.preInvoke(100003, "com/bytedance/ies/android/rifle/initializer/RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1", "onGeolocationPermissionsShowPrompt", this, objArr, "void", extraInfo).isIntercept()) {
                                return;
                            }
                        }
                        if (!NetWorkMonitorGlobalConfig.isReady()) {
                            BulletWebChromeClient bulletWebChromeClient = bulletWebChromeClientLJI;
                            if (bulletWebChromeClient != null) {
                                try {
                                    bulletWebChromeClient.onGeolocationPermissionsShowPrompt(str, callback);
                                    return;
                                } catch (YieldError e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1", "com_bytedance_ies_android_rifle_initializer_RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1__onGeolocationPermissionsShowPrompt$___twin___", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                                }
                            }
                            super.onGeolocationPermissionsShowPrompt(str, callback);
                            return;
                        }
                        WebLancet.reportMonitor(str);
                        BulletWebChromeClient bulletWebChromeClient2 = bulletWebChromeClientLJI;
                        if (bulletWebChromeClient2 != null) {
                            try {
                                bulletWebChromeClient2.onGeolocationPermissionsShowPrompt(str, callback);
                                return;
                            } catch (YieldError e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1", "com_bytedance_ies_android_rifle_initializer_RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1__onGeolocationPermissionsShowPrompt$___twin___", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                            }
                        }
                        super.onGeolocationPermissionsShowPrompt(str, callback);
                    }

                    public final boolean LJII(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                        BulletWebChromeClient bulletWebChromeClient = bulletWebChromeClientLJI;
                        if (bulletWebChromeClient != null) {
                            try {
                                return bulletWebChromeClient.onShowFileChooser(webView, valueCallback, fileChooserParams);
                            } catch (YieldError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1", "com_bytedance_ies_android_rifle_initializer_RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1__onShowFileChooser$___twin___", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                            }
                        }
                        return super.onShowFileChooser(webView, valueCallback, fileChooserParams);
                    }

                    @Override // android.webkit.WebChromeClient
                    public final void onConsoleMessage(String str, int i, String str2) {
                        BulletWebChromeClient bulletWebChromeClient = bulletWebChromeClientLJI;
                        if (bulletWebChromeClient != null) {
                            try {
                                bulletWebChromeClient.onConsoleMessage(str, i, str2);
                                return;
                            } catch (YieldError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1", "ocon39me", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                            }
                        }
                        super.onConsoleMessage(str, i, str2);
                    }

                    @Override // android.webkit.WebChromeClient
                    public final void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
                        BulletWebChromeClient bulletWebChromeClient = bulletWebChromeClientLJI;
                        if (bulletWebChromeClient != null) {
                            try {
                                bulletWebChromeClient.onShowCustomView(view, i, customViewCallback);
                                return;
                            } catch (YieldError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1", "oscusv", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                            }
                        }
                        super.onShowCustomView(view, i, customViewCallback);
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
                    public final void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
                        BulletWebChromeClient bulletWebChromeClient = bulletWebChromeClientLJI;
                        if (bulletWebChromeClient != null) {
                            try {
                                bulletWebChromeClient.openFileChooser(valueCallback, str, str2);
                                return;
                            } catch (YieldError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1", "opficho1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                            }
                        }
                        super.openFileChooser(valueCallback, str, str2);
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
                    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                        boolean zLJII;
                        String url = webView.getUrl();
                        String name = C1544700qBt.class.getName();
                        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
                        if (!TextUtils.isEmpty(url)) {
                            iUITrackerServiceLIZ.collectJSBInfo(url, "webview", "inputTypeFile", name);
                        }
                        try {
                            try {
                                zLJII = LJII(webView, valueCallback, fileChooserParams);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1", "com_bytedance_ies_android_rifle_initializer_RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1_com_ss_android_ugc_aweme_lancet_XBridgeLancet_onShowFileChooser", "java/lang/Exception", ProfileManager.VERSION);
                                if (!TextUtils.isEmpty(url)) {
                                    zLJII = false;
                                } else {
                                    return false;
                                }
                            }
                            if (!TextUtils.isEmpty(url)) {
                                iUITrackerServiceLIZ.removeJSBInfo();
                            }
                            return zLJII;
                        } catch (Throwable th) {
                            if (!TextUtils.isEmpty(url)) {
                                iUITrackerServiceLIZ.removeJSBInfo();
                            }
                            throw th;
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
                    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
                        BulletWebChromeClient bulletWebChromeClient = bulletWebChromeClientLJI;
                        if (bulletWebChromeClient != null) {
                            try {
                                return bulletWebChromeClient.onJsAlert(webView, str, str2, jsResult);
                            } catch (YieldError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1", "ojsale", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                            }
                        }
                        return super.onJsAlert(webView, str, str2, jsResult);
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
                    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
                        BulletWebChromeClient bulletWebChromeClient = bulletWebChromeClientLJI;
                        if (bulletWebChromeClient != null) {
                            try {
                                return bulletWebChromeClient.onJsBeforeUnload(webView, str, str2, jsResult);
                            } catch (YieldError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1", "ojsbeunl", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                            }
                        }
                        return super.onJsBeforeUnload(webView, str, str2, jsResult);
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
                    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
                        BulletWebChromeClient bulletWebChromeClient = bulletWebChromeClientLJI;
                        if (bulletWebChromeClient != null) {
                            try {
                                return bulletWebChromeClient.onJsConfirm(webView, str, str2, jsResult);
                            } catch (YieldError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1", "ojscon13", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                            }
                        }
                        return super.onJsConfirm(webView, str, str2, jsResult);
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
                    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                        BulletWebChromeClient bulletWebChromeClient = bulletWebChromeClientLJI;
                        if (bulletWebChromeClient != null) {
                            try {
                                return bulletWebChromeClient.onJsPrompt(webView, str, str2, str3, jsPromptResult);
                            } catch (YieldError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebChromeClientDelegate$1", "ojspro13", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                            }
                        }
                        return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
                    }
                };
            }

            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
            public final BulletWebViewClient createWebViewClientDelegate(final ContextProviderFactory contextProviderFactory) {
                final BulletWebViewClient bulletWebViewClientLIZIZ;
                InterfaceC1542060q7d interfaceC1542060q7d = (InterfaceC1542060q7d) contextProviderFactory.provideInstance(InterfaceC1542060q7d.class);
                if (interfaceC1542060q7d != null) {
                    bulletWebViewClientLIZIZ = interfaceC1542060q7d.LIZIZ();
                } else {
                    bulletWebViewClientLIZIZ = null;
                }
                return new C1542570q8S(contextProviderFactory) { // from class: X.0pij
                    @Override // com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient
                    public final void LIZIZ(IWebKitViewService iWebKitViewService) {
                        this.a = iWebKitViewService;
                        BulletWebViewClient bulletWebViewClient = bulletWebViewClientLIZIZ;
                        if (bulletWebViewClient != null) {
                            bulletWebViewClient.LIZIZ(iWebKitViewService);
                        }
                    }

                    @Override // android.webkit.WebViewClient
                    public final void onLoadResource(WebView webView, String str) {
                        BulletWebViewClient bulletWebViewClient = bulletWebViewClientLIZIZ;
                        if (bulletWebViewClient != null) {
                            bulletWebViewClient.onLoadResource(webView, str);
                        }
                    }

                    @Override // X.C1542570q8S, com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
                    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                        C1542590q8U.LIZIZ(contextProviderFactory);
                        return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
                    }

                    @Override // X.C1542570q8S, android.webkit.WebViewClient
                    public final void onPageFinished(WebView webView, String str) {
                        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                            super.onPageFinished(webView, str);
                        } else {
                            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
                            super.onPageFinished(webView, str);
                        }
                        BulletWebViewClient bulletWebViewClient = bulletWebViewClientLIZIZ;
                        if (bulletWebViewClient != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(bulletWebViewClient, webView, str);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
                    public final WebResourceResponse shouldInterceptRequest(WebView webView, IWebResourceRequest iWebResourceRequest) {
                        BulletWebViewClient bulletWebViewClient = bulletWebViewClientLIZIZ;
                        if (bulletWebViewClient != null) {
                            try {
                                return bulletWebViewClient.shouldInterceptRequest(webView, iWebResourceRequest);
                            } catch (YieldError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebViewClientDelegate$1", "shointre", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                            }
                        }
                        return super.shouldInterceptRequest(webView, iWebResourceRequest);
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
                    public final boolean shouldOverrideUrlLoading(WebView webView, IWebResourceRequest iWebResourceRequest) {
                        BulletWebViewClient bulletWebViewClient = bulletWebViewClientLIZIZ;
                        if (bulletWebViewClient != null) {
                            try {
                                return bulletWebViewClient.shouldOverrideUrlLoading(webView, iWebResourceRequest);
                            } catch (YieldError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebViewClientDelegate$1", "shoovurloa", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                            }
                        }
                        return super.shouldOverrideUrlLoading(webView, iWebResourceRequest);
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
                    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
                            return LJ(this, webView, str);
                        }
                        if (LJ(this, webView, str)) {
                            return true;
                        }
                        try {
                            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebViewClientDelegate$1", "com_bytedance_ies_android_rifle_initializer_RifleWebKitGlobalConfigServiceProvider$createWebViewClientDelegate$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                            return false;
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
                    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                        if (!NetWorkMonitorGlobalConfig.isReady()) {
                            BulletWebViewClient bulletWebViewClient = bulletWebViewClientLIZIZ;
                            if (bulletWebViewClient != null) {
                                try {
                                    return bulletWebViewClient.shouldInterceptRequest(webView, str);
                                } catch (YieldError e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebViewClientDelegate$1", "com_bytedance_ies_android_rifle_initializer_RifleWebKitGlobalConfigServiceProvider$createWebViewClientDelegate$1__shouldInterceptRequest$___twin___", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                                }
                            }
                            return super.shouldInterceptRequest(webView, str);
                        }
                        InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str, null, webView, null, null, InterceptActionEnum.CONTINUE));
                        if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
                            return interceptContextOnShouldInterceptRequestUrl.getResponse();
                        }
                        if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
                            throw interceptContextOnShouldInterceptRequestUrl.getException();
                        }
                        WebView webView2 = interceptContextOnShouldInterceptRequestUrl.getWebView();
                        String request = interceptContextOnShouldInterceptRequestUrl.getRequest();
                        BulletWebViewClient bulletWebViewClient2 = bulletWebViewClientLIZIZ;
                        if (bulletWebViewClient2 != null) {
                            try {
                                return bulletWebViewClient2.shouldInterceptRequest(webView2, request);
                            } catch (YieldError e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebViewClientDelegate$1", "com_bytedance_ies_android_rifle_initializer_RifleWebKitGlobalConfigServiceProvider$createWebViewClientDelegate$1__shouldInterceptRequest$___twin___", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                            }
                        }
                        return super.shouldInterceptRequest(webView2, request);
                    }

                    public final boolean LIZLLL(WebView webView, String str) {
                        String lowerCase;
                        View viewRealView;
                        Context context;
                        BulletWebViewClient bulletWebViewClient = bulletWebViewClientLIZIZ;
                        if (bulletWebViewClient != null) {
                            try {
                                return bulletWebViewClient.shouldOverrideUrlLoading(webView, str);
                            } catch (YieldError e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebViewClientDelegate$1", "com_bytedance_ies_android_rifle_initializer_RifleWebKitGlobalConfigServiceProvider$createWebViewClientDelegate$1__shouldOverrideUrlLoading$___twin___", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                            }
                        }
                        if (str != null) {
                            Uri uri = Uri.parse(str);
                            Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(rawUrl)");
                            String scheme = uri.getScheme();
                            String strLIZ = null;
                            if (scheme != null) {
                                Locale locale = Locale.getDefault();
                                Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                                lowerCase = scheme.toLowerCase(locale);
                                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                            } else {
                                lowerCase = null;
                            }
                            if ((!Intrinsics.areEqual("http", lowerCase)) && (!Intrinsics.areEqual("https", lowerCase))) {
                                IWebKitViewService iWebKitViewService = this.a;
                                if (iWebKitViewService != null) {
                                    IWebJsBridge iWebJsBridge = ((WebKitView) iWebKitViewService).e;
                                    if (iWebJsBridge != null && iWebJsBridge.invokeJavaMethod(str)) {
                                        return true;
                                    }
                                    if (C1531970prM.LJ(lowerCase)) {
                                        str = C1531970prM.LJI(str);
                                    }
                                    try {
                                        Uri uri2 = Uri.parse(str);
                                        String queryParameter = uri2.getQueryParameter("url");
                                        if (queryParameter != null) {
                                            strLIZ = C1526650pim.LIZ(queryParameter);
                                        }
                                        str = String.valueOf(C1526650pim.LIZJ(uri2, strLIZ));
                                        IWebKitViewService iWebKitViewService2 = this.a;
                                        if (iWebKitViewService2 != null && (viewRealView = iWebKitViewService2.realView()) != null && (context = viewRealView.getContext()) != null) {
                                            RifleWebImplProvider.Companion.getClass();
                                            InterfaceC1526640pil interfaceC1526640pil = RifleWebImplProvider.depend;
                                            if (interfaceC1526640pil != null) {
                                                interfaceC1526640pil.LIZ(context, str);
                                                return true;
                                            }
                                        }
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.ie.a.rif.ini2.RifleWebKitGlobalConfigServiceProvider$createWebViewClientDelegate$1", "com_bytedance_ies_android_rifle_initializer_RifleWebKitGlobalConfigServiceProvider$createWebViewClientDelegate$1__shouldOverrideUrlLoading$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("action view ");
                                        sb.append(str);
                                        sb.append(" exception: ");
                                        sb.append(e2);
                                        StringBuilderCache.release(sb);
                                        C0KZV.LIZIZ("TAG");
                                    }
                                    return true;
                                }
                                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.bullet.kit.web.WebKitView");
                            }
                        }
                        return super.shouldOverrideUrlLoading(webView, str);
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
                    public final void onReceivedHttpError(WebView webView, IWebResourceRequest iWebResourceRequest, WebResourceResponse webResourceResponse) {
                        super.onReceivedHttpError(webView, iWebResourceRequest, webResourceResponse);
                        BulletWebViewClient bulletWebViewClient = bulletWebViewClientLIZIZ;
                        if (bulletWebViewClient != null) {
                            bulletWebViewClient.onReceivedHttpError(webView, iWebResourceRequest, webResourceResponse);
                        }
                    }

                    @Override // X.C1542570q8S, android.webkit.WebViewClient
                    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                        super.onReceivedSslError(webView, sslErrorHandler, sslError);
                        BulletWebViewClient bulletWebViewClient = bulletWebViewClientLIZIZ;
                        if (bulletWebViewClient != null) {
                            bulletWebViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
                        }
                    }

                    @Override // X.C1542570q8S, android.webkit.WebViewClient
                    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                            super.onPageStarted(webView, str, bitmap);
                        } else {
                            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
                            super.onPageStarted(webView, str, bitmap);
                        }
                        BulletWebViewClient bulletWebViewClient = bulletWebViewClientLIZIZ;
                        if (bulletWebViewClient != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(bulletWebViewClient, webView, str, bitmap);
                        }
                    }

                    @Override // X.C1542570q8S, com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
                    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                        super.onReceivedError(webView, webResourceRequest, webResourceError);
                        BulletWebViewClient bulletWebViewClient = bulletWebViewClientLIZIZ;
                        if (bulletWebViewClient != null) {
                            bulletWebViewClient.onReceivedError(webView, webResourceRequest, webResourceError);
                        }
                    }

                    public static boolean LJ(C1526620pij c1526620pij, WebView webView, String str) {
                        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                            return c1526620pij.LIZLLL(webView, str);
                        }
                        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c1526620pij.getClass().getCanonicalName());
                        sb.append("@");
                        sb.append(c1526620pij.hashCode());
                        StringBuilderCache.release(sb);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                        sb2.append(!zShouldOverrideUrlLoading);
                        sb2.append(" url: ");
                        sb2.append(str);
                        StringBuilderCache.release(sb2);
                        if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, str)) {
                            return true;
                        }
                        return c1526620pij.LIZLLL(webView, str);
                    }

                    @Override // android.webkit.WebViewClient
                    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
                        BulletWebViewClient bulletWebViewClient = bulletWebViewClientLIZIZ;
                        if (bulletWebViewClient != null) {
                            bulletWebViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
                        }
                    }

                    @Override // X.C1542570q8S, android.webkit.WebViewClient
                    public final void onReceivedError(WebView webView, int i, String str, String str2) {
                        super.onReceivedError(webView, i, str, str2);
                        BulletWebViewClient bulletWebViewClient = bulletWebViewClientLIZIZ;
                        if (bulletWebViewClient != null) {
                            bulletWebViewClient.onReceivedError(webView, i, str, str2);
                        }
                    }
                };
            }

            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
            public final IWebJsBridgeConfig provideWebJsBridgeConfig(ContextProviderFactory contextProviderFactory) {
                List<IBridgeMethod> listCreateBridges;
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                IBridgeMethodProvider iBridgeMethodProvider = (IBridgeMethodProvider) contextProviderFactory.provideInstance(IBridgeMethodProvider.class);
                if (iBridgeMethodProvider != null && (listCreateBridges = iBridgeMethodProvider.createBridges(contextProviderFactory)) != null && (!listCreateBridges.isEmpty())) {
                    for (IBridgeMethod iBridgeMethod : listCreateBridges) {
                        if (iBridgeMethod.getAccess() == IBridgeMethod.Access.PUBLIC) {
                            arrayList.add(iBridgeMethod.getName());
                        } else if (iBridgeMethod.getAccess() == IBridgeMethod.Access.PROTECT) {
                            arrayList2.add(iBridgeMethod.getName());
                        }
                    }
                }
                return new BaseWebJsBridgeConfig() { // from class: X.0paY
                    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                    public final String jsObjectName() {
                        return "ToutiaoJSBridge";
                    }

                    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                    public final Boolean jsBridgeDebug() {
                        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
                        if (iHostContextDepend != null) {
                            return Boolean.valueOf(iHostContextDepend.isDebuggable());
                        }
                        return null;
                    }

                    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                    public final List<String> getIgnoreGeckoSafeHost() {
                        IGlobalOfflineDepend iGlobalOfflineDependLIZ = C1256270igg.LIZJ.LIZ();
                        if (iGlobalOfflineDependLIZ != null) {
                            int i = C1531970prM.LIZ;
                            return iGlobalOfflineDependLIZ.getSafeHosts(CollectionsKt__CollectionsJVMKt.listOf("host"), true);
                        }
                        return null;
                    }

                    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                    public final List<String> getProtectedFunc() {
                        arrayList2.add("isAppInstall");
                        arrayList2.add("openBrowser");
                        arrayList2.add("fetch");
                        return arrayList2;
                    }

                    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                    public final List<String> getPublicFunc() {
                        arrayList.add("appInfo");
                        arrayList.add("close");
                        arrayList.add("showToast");
                        arrayList.add("adInfo");
                        return arrayList;
                    }

                    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                    public final List<String> getSafeHost() {
                        IGlobalOfflineDepend iGlobalOfflineDependLIZ = C1256270igg.LIZJ.LIZ();
                        if (iGlobalOfflineDependLIZ != null) {
                            int i = C1531970prM.LIZ;
                            return iGlobalOfflineDependLIZ.getSafeHosts(CollectionsKt__CollectionsJVMKt.listOf("host"), false);
                        }
                        return null;
                    }
                };
            }

            /* JADX WARN: Removed duplicated region for block: B:112:0x00dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x00db  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x010b  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x0115  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x011c  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x0140  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x01cf  */
            /* JADX WARN: Removed duplicated region for block: B:83:0x0217  */
            /* JADX WARN: Removed duplicated region for block: B:84:0x0234  */
            /* JADX WARN: Removed duplicated region for block: B:91:0x0254  */
            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void applySettings(android.webkit.WebSettings r13, android.webkit.WebView r14, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r15) {
                /*
                    Method dump skipped, instructions count: 669
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1541100q65.applySettings(android.webkit.WebSettings, android.webkit.WebView, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory):void");
            }
        };
    }

    @Override // X.InterfaceC1526670pio
    public WebPlatformDataProcessor getPlatformDataProcessor() {
        return new WebPlatformDataProcessor();
    }

    @Override // X.InterfaceC1526670pio
    public void setDepend(InterfaceC1526640pil interfaceC1526640pil) {
        depend = interfaceC1526640pil;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0pit] */
    @Override // X.InterfaceC1526670pio
    public C1526720pit getWebKitUrlHook(Context context) {
        return new InterfaceC1526680pip() { // from class: X.0pit
            /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
            @Override // X.InterfaceC1526680pip
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.net.Uri LIZ(android.os.Bundle r12, java.lang.String r13) {
                /*
                    Method dump skipped, instructions count: 374
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1526720pit.LIZ(android.os.Bundle, java.lang.String):android.net.Uri");
            }
        };
    }
}
