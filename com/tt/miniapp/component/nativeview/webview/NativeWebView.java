package com.tt.miniapp.component.nativeview.webview;

import X.C0J12;
import X.C0WN4;
import X.C0XNL;
import X.C483300Iqb;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.language.LanguageUtils;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.strategy.sensitive.NetInfoCollector;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.IllegalColorException;
import com.bytedance.bdp.bdpbase.util.InputMethodUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.settings.WebViewCSRFSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.bytedance.unisus.unicorn.UniApp;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.component.nativeview.NativeWebViewChromeClientFlavor;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.ProgressBarView;
import com.tt.miniapp.component.nativeview.webview.WebViewDomainInterceptor;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.keyboarddetect.KeyBoardHeightService;
import com.tt.miniapp.monitor.TTWebviewPerformanceTiming;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.secure.HttpSecureControlResult;
import com.tt.miniapp.secure.HttpSecureController;
import com.tt.miniapp.util.AppbrandWebSettingsUtil;
import com.tt.miniapp.util.ChannelUtil;
import com.tt.miniapp.util.VideoFullScreenHelper;
import com.tt.miniapp.util.WebviewSchemaUtil;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapp.view.webcore.ComponentConfig;
import com.tt.miniapp.view.webcore.NativeNestWebView;
import com.tt.miniapp.view.webcore.webclient.BaseWebInterceptor;
import com.tt.miniapp.view.webcore.webclient.BaseWebViewClient;
import com.tt.miniapp.view.webcore.webclient.InterceptorResult;
import com.tt.miniapp.view.webcore.webclient.TTFileInterceptor;
import com.tt.miniapp.view.webcore.webclient.WebRenderProcessGoneCallback;
import com.tt.miniapp.webbridge.WebComponentBridge;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.tt.miniapphost.util.JsonBuilder;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class NativeWebView extends FrameLayout implements DownloadListener {
    public float dx;
    public float dy;
    public final BdpAppContext mAppContext;
    public WebComponentBridge mBridge;
    public String mCurrentProgressColor;
    public WebViewDomainInterceptor mDomainInterceptor;
    public final int mDownAreaMaxX;
    public VideoFullScreenHelper mHelper;
    public final View.OnLayoutChangeListener mOnLayoutChangeListener;
    public Integer mOriginalWindowSoftInputMode;
    public AbsoluteLayout mParentView;
    public ProgressBarView mProgressBarView;
    public WebViewManager.IRender mRender;
    public final String mRouteId;
    public final int mSwipBackMaxDy;
    public final int mSwipBackMinDx;
    public IBdpTTWebViewExtension mTTWebViewExtension;
    public TTWebviewPerformanceTiming mTTWebviewPerformanceTiming;
    public WebViewWrapper mWebView;
    public WebViewAuthProcess mWebViewAuthProcess;
    public final ComponentWebViewClient mWebViewClient;
    public int mWebViewId;
    public float x_init;
    public float y_init;

    public interface WebResourceResponseInterceptor {
        WebResourceResponse interceptRequest(WebView webView, WebResourceRequest webResourceRequest);
    }

    public interface WebViewCallback {
        void onPageError(WebView webView, int i, String str, String str2);

        void onPageFinished(WebView webView, String str);

        void onPageStart(WebView webView, String str, Bitmap bitmap);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_webview_NativeWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public class ComponentWebViewClient extends BaseWebViewClient {
        public boolean isLoadUrlByBack;
        public WebViewCallback mCallback;
        public String mErrorUrl;
        public final List<BaseWebInterceptor> mRequestInterceptors;
        public WebResourceResponseInterceptor mWebResourceResponseInterceptor;
        public boolean shouldClearHistory;

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient_com_ss_android_ugc_aweme_net_lancet_WebLancet_shouldInterceptRequest(this, webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading(this, webView, str);
        }

        public String getErrorUrl() {
            return this.mErrorUrl;
        }

        public void setClearHistory(boolean z) {
            this.shouldClearHistory = z;
        }

        public void setLoadUrlByBack(boolean z) {
            this.isLoadUrlByBack = z;
        }

        public void setWebResourceResponseInterceptor(WebResourceResponseInterceptor webResourceResponseInterceptor) {
            this.mWebResourceResponseInterceptor = webResourceResponseInterceptor;
        }

        public void setWebViewCallback(WebViewCallback webViewCallback) {
            this.mCallback = webViewCallback;
        }

        private void onReceivedError(String str) {
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("timestamp", Long.valueOf(System.currentTimeMillis()));
            arrayMap.put("url", str);
            ((PageTimeline) NativeWebView.this.mAppContext.getService(PageTimeline.class)).diagnosePointEvent(NativeWebView.this.mRender.getRouteId(), diagnosePoint("h5_request_fail", str));
        }

        public boolean com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient__shouldOverrideUrlLoading$___twin___(WebView webView, String str) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("tma_NativeWebView", "shouldOverrideUrlLoading ", str);
            }
            return shouldInterceptUrlLoading(webView, str);
        }

        public ComponentWebViewClient(final BdpAppContext bdpAppContext) {
            ArrayList arrayList = new ArrayList();
            this.mRequestInterceptors = arrayList;
            MetaInfo metaInfo = bdpAppContext.getAppInfo().getMetaInfo();
            if (metaInfo != null) {
                arrayList.add(new TTFileInterceptor(NativeWebView.this.getContext(), metaInfo));
            }
            setWebRenderProcessGoneCallback(new WebRenderProcessGoneCallback() { // from class: com.tt.miniapp.component.nativeview.webview.NativeWebView.ComponentWebViewClient.1
                @Override // com.tt.miniapp.view.webcore.webclient.WebRenderProcessGoneCallback
                public void processGone(WebView webView, boolean z) {
                    ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).onRenderProcessGone(Boolean.valueOf(z));
                }
            });
        }

        private JSONObject diagnosePoint(String str, String str2) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("name", str);
                jSONObject.put("timestamp", System.currentTimeMillis());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("params", jSONObject2);
                jSONObject2.put("urls", str2);
                return jSONObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.we.nat15", "diagnosePoint", "org/json/JSONException", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }

        private boolean shouldInterceptUrlLoading(WebView webView, String str) {
            if (NativeWebView.this.interceptUrlByDomainCheck(str) || NativeWebView.this.interceptUrlByHost(webView.getContext(), str)) {
                return true;
            }
            if (!WebviewSafeUtil.INSTANCE.isHttpUrl(str) && !TextUtils.isEmpty(str)) {
                NativeWebView.this.mAppContext.getService(WebviewSchemaUtil.class);
                if (!"about".equals(WebviewSchemaUtil.getSchema(str))) {
                    "about:blank".equals(str);
                }
            }
            return false;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            WebViewCallback webViewCallback;
            INVOKESPECIAL_com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient_com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(this, webView, str);
            if (str != null && !str.startsWith("file:///android_asset/error-page.html") && webView.getProgress() == 100 && (webViewCallback = this.mCallback) != null) {
                webViewCallback.onPageFinished(webView, str);
            }
            this.isLoadUrlByBack = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, "javascript: window.__ttjsenv__='microapp';console.log(__ttjsenv__);");
            NativeWebView nativeWebView = NativeWebView.this;
            if (nativeWebView.mDomainInterceptor != null && !nativeWebView.isAlreadyDisplayErrorPage(str)) {
                NativeWebView.this.mDomainInterceptor.doIFrameCheckOnPageFinished(webView, str);
            }
            NativeWebView nativeWebView2 = NativeWebView.this;
            if (nativeWebView2.mWebViewAuthProcess != null && !nativeWebView2.isAlreadyDisplayErrorPage(str) && NativeWebView.this.mWebViewAuthProcess.webViewAuthProcess(str)) {
                BdpLogger.i("tma_NativeWebView", "inject rewrite script when onPageFinished");
                ((PageTimeline) NativeWebView.this.mAppContext.getService(PageTimeline.class)).addWebRewriteApiRecord(NativeWebView.this.mRouteId, false, str);
                InnerEventHelper.mpOnWebRewriteApiStart(NativeWebView.this.mAppContext, "page_finished");
            }
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("timestamp", Long.valueOf(System.currentTimeMillis()));
            arrayMap.put("url", str);
            ((PageTimeline) NativeWebView.this.mAppContext.getService(PageTimeline.class)).diagnosePointEvent(NativeWebView.this.mRender.getRouteId(), diagnosePoint("webView_component_finished", str));
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("tma_NativeWebView", "onPageFinished url ", str);
            }
        }

        public WebResourceResponse com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient__shouldInterceptRequest$___twin___(WebView webView, WebResourceRequest webResourceRequest) {
            WebResourceResponse webResourceResponseInterceptRequest;
            HttpSecureControlResult httpSecureControlResultExecSecureControl;
            String string = webResourceRequest.getUrl().toString();
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("shouldInterceptRequest, url = ");
                sb.append(string);
                BdpLogger.d("tma_NativeWebView", StringBuilderCache.release(sb));
            }
            Iterator<BaseWebInterceptor> it = this.mRequestInterceptors.iterator();
            while (it.hasNext()) {
                InterceptorResult interceptorResultHandleRequest = it.next().handleRequest(webView, string);
                if (interceptorResultHandleRequest != null) {
                    BdpLogger.d("tma_NativeWebView", "#shouldInterceptRequest errMsg=", interceptorResultHandleRequest.errMsg);
                    return interceptorResultHandleRequest.result;
                }
            }
            String str = NetInfoCollector.LIZ;
            NetInfoCollector.LIZ(NetInfoCollector.NetType.H5IMAGE, string, "h5");
            HttpSecureController httpSecureController = HttpSecureController.INSTANCE;
            if (httpSecureController.isHttpScheme(string) && (httpSecureControlResultExecSecureControl = httpSecureController.execSecureControl(NativeWebView.this.getMiniAppContext(), string, requestHeaders, "web-view")) != null) {
                if (httpSecureControlResultExecSecureControl.shouldIntercept()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("http resource load not allowed , block it, url: ");
                    sb2.append(string);
                    BdpLogger.i("tma_NativeWebView", StringBuilderCache.release(sb2));
                    return new WebResourceResponse("", "", null);
                }
                if (httpSecureControlResultExecSecureControl.needAutoUpgradeHttps()) {
                    String autoUpgradedUrl = httpSecureControlResultExecSecureControl.getAutoUpgradedUrl();
                    BdpNetResponse autoUpgradeResponse = httpSecureControlResultExecSecureControl.getAutoUpgradeResponse();
                    if (autoUpgradeResponse != null && autoUpgradeResponse.getBody() != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("force auto upgrade http success, contentType = ");
                        sb3.append(autoUpgradeResponse.contentType());
                        sb3.append("  url = ");
                        sb3.append(autoUpgradedUrl);
                        BdpLogger.i("tma_NativeWebView", StringBuilderCache.release(sb3));
                        return new WebResourceResponse(autoUpgradeResponse.contentType(), "utf-8", autoUpgradeResponse.getBody().getRealStream());
                    }
                }
            }
            WebResourceResponse webResourceResponseDoIFrameCheckOnInterceptResource = NativeWebView.this.mDomainInterceptor.doIFrameCheckOnInterceptResource(webView, webResourceRequest);
            if (webResourceResponseDoIFrameCheckOnInterceptResource != null) {
                return webResourceResponseDoIFrameCheckOnInterceptResource;
            }
            WebResourceResponseInterceptor webResourceResponseInterceptor = this.mWebResourceResponseInterceptor;
            if (webResourceResponseInterceptor != null && (webResourceResponseInterceptRequest = webResourceResponseInterceptor.interceptRequest(webView, webResourceRequest)) != null) {
                return webResourceResponseInterceptRequest;
            }
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }

        public static void INVOKESPECIAL_com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient_com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(BaseWebViewClient baseWebViewClient, WebView webView, String str) {
            if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                super.onPageFinished(webView, str);
            } else {
                WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
                super.onPageFinished(webView, str);
            }
        }

        public static boolean com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(ComponentWebViewClient componentWebViewClient, WebView webView, String str) {
            if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
                return componentWebViewClient.com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient__shouldOverrideUrlLoading$___twin___(webView, str);
            }
            if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
                System.nanoTime();
                boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
                System.nanoTime();
                if (zShouldOverrideUrlLoading) {
                    return true;
                }
            }
            return componentWebViewClient.com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient__shouldOverrideUrlLoading$___twin___(webView, str);
        }

        public static boolean com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading(ComponentWebViewClient componentWebViewClient, WebView webView, String str) {
            if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
                return com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(componentWebViewClient, webView, str);
            }
            boolean zCom_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading = com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(componentWebViewClient, webView, str);
            if (zCom_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading) {
                return true;
            }
            try {
                return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.com3.na.we.nat15", "com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                return zCom_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading;
            }
        }

        @Override // android.webkit.WebViewClient
        public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("tma_NativeWebView", "doUpdateVisitedHistory ", str);
            }
            super.doUpdateVisitedHistory(webView, str, z);
            if (this.shouldClearHistory) {
                webView.clearHistory();
                this.shouldClearHistory = false;
            }
        }

        public static WebResourceResponse com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient_com_ss_android_ugc_aweme_net_lancet_WebLancet_shouldInterceptRequest(ComponentWebViewClient componentWebViewClient, WebView webView, WebResourceRequest webResourceRequest) {
            if (!NetWorkMonitorGlobalConfig.isReady()) {
                return componentWebViewClient.com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient__shouldInterceptRequest$___twin___(webView, webResourceRequest);
            }
            InterceptContext<WebResourceRequest, WebResourceResponse> interceptContextOnShouldInterceptRequest = NetWorkMonitorManager.instance.onShouldInterceptRequest(new InterceptContext<>(webResourceRequest, null, webView, null, null, InterceptActionEnum.CONTINUE));
            if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequest.getResponse() != null) {
                return interceptContextOnShouldInterceptRequest.getResponse();
            }
            if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequest.getException() != null) {
                throw interceptContextOnShouldInterceptRequest.getException();
            }
            return componentWebViewClient.com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient__shouldInterceptRequest$___twin___(interceptContextOnShouldInterceptRequest.getWebView(), interceptContextOnShouldInterceptRequest.getRequest());
        }

        public static boolean com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(ComponentWebViewClient componentWebViewClient, WebView webView, String str) {
            if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                return com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(componentWebViewClient, webView, str);
            }
            boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(componentWebViewClient.getClass().getCanonicalName());
            sb.append("@");
            sb.append(componentWebViewClient.hashCode());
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
            return com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(componentWebViewClient, webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            INVOKESPECIAL_com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient_com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(this, webView, str, bitmap);
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("tma_NativeWebView", "onPageStarted url ", str);
            }
            if (str != null && !str.startsWith("file:///android_asset/error-page.html")) {
                WebViewCallback webViewCallback = this.mCallback;
                if (webViewCallback != null) {
                    webViewCallback.onPageStart(webView, str, bitmap);
                }
                String str2 = NetInfoCollector.LIZ;
                NetInfoCollector.LIZ(NetInfoCollector.NetType.API, str, "h5");
            }
            NativeWebView nativeWebView = NativeWebView.this;
            if (nativeWebView.mWebViewAuthProcess != null && !nativeWebView.isAlreadyDisplayErrorPage(str) && NativeWebView.this.mWebViewAuthProcess.webViewAuthProcess(str)) {
                BdpLogger.i("tma_NativeWebView", "inject rewrite script when onPageStarted");
                ((PageTimeline) NativeWebView.this.mAppContext.getService(PageTimeline.class)).addWebRewriteApiRecord(NativeWebView.this.mRouteId, false, str);
                InnerEventHelper.mpOnWebRewriteApiStart(NativeWebView.this.mAppContext, "page_started");
            }
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("timestamp", Long.valueOf(System.currentTimeMillis()));
            arrayMap.put("url", str);
            ((PageTimeline) NativeWebView.this.mAppContext.getService(PageTimeline.class)).diagnosePointEvent(NativeWebView.this.mRender.getRouteId(), diagnosePoint("webView_component_started", str));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) throws JSONException {
            WebViewCallback webViewCallback;
            String string = webResourceRequest.getUrl().toString();
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("tma_NativeWebView", "onReceivedHttpError WebResourceRequest  ", string, " ", Integer.valueOf(webResourceResponse.getStatusCode()), " ", Boolean.valueOf(webResourceRequest.isForMainFrame()));
            }
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest.isForMainFrame()) {
                if (!string.startsWith("file:///android_asset/error-page.html") && (webViewCallback = this.mCallback) != null) {
                    webViewCallback.onPageError(webView, webResourceResponse.getStatusCode(), webResourceResponse.getEncoding(), string);
                }
                BdpAppContext bdpAppContext = NativeWebView.this.mAppContext;
                JsonBuilder jsonBuilder = new JsonBuilder();
                jsonBuilder.put("errCode", 3000);
                JSONObject jSONObjectBuild = jsonBuilder.build();
                JsonBuilder jsonBuilder2 = new JsonBuilder();
                jsonBuilder2.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, webResourceResponse.getEncoding());
                jsonBuilder2.put("url", string);
                jsonBuilder2.put("code", Integer.valueOf(webResourceResponse.getStatusCode()));
                AppBrandMonitor.event(bdpAppContext, null, null, "mp_start_error", jSONObjectBuild, null, jsonBuilder2.build());
            }
            onReceivedError(string);
        }

        public static void INVOKESPECIAL_com_tt_miniapp_component_nativeview_webview_NativeWebView$ComponentWebViewClient_com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(BaseWebViewClient baseWebViewClient, WebView webView, String str, Bitmap bitmap) {
            if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                super.onPageStarted(webView, str, bitmap);
            } else {
                WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
                super.onPageStarted(webView, str, bitmap);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) throws JSONException {
            WebViewCallback webViewCallback;
            if (str2 != null && !str2.startsWith("file:///android_asset/error-page.html") && (webViewCallback = this.mCallback) != null) {
                webViewCallback.onPageError(webView, i, str, str2);
            }
            if (!this.isLoadUrlByBack) {
                this.mErrorUrl = str2;
                webView.stopLoading();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file:///android_asset/error-page.html?language=");
                sb.append(DevicesUtil.getLanguage());
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, StringBuilderCache.release(sb));
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", str2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.we.nat15", "orec3er", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e);
                }
                try {
                    jSONObject.put("code", i);
                    jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.tt.m.com3.na.we.nat15", "orec3er", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e2);
                }
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_NativeWebView", "onReceivedError WebResourceRequest  ", str2, " ", str, " ", Integer.valueOf(i));
                }
                BdpAppContext bdpAppContext = NativeWebView.this.mAppContext;
                JsonBuilder jsonBuilder = new JsonBuilder(jSONObject);
                jsonBuilder.put("errCode", 3000);
                AppBrandMonitor.event(bdpAppContext, null, null, "mp_start_error", jsonBuilder.build(), null, null);
            }
            onReceivedError(str2);
        }
    }

    public IBdpTTWebViewExtension getBdpTTWebViewExtension() {
        return this.mTTWebViewExtension;
    }

    public BdpAppContext getMiniAppContext() {
        return this.mAppContext;
    }

    public WebView getWebView() {
        return this.mWebView;
    }

    public WebViewAuthProcess getWebViewAuthProcess() {
        return this.mWebViewAuthProcess;
    }

    public int getWebViewId() {
        return this.mWebViewId;
    }

    public String getUrl() {
        return this.mWebView.getUrl();
    }

    public static String getUnsafePageUrl() {
        return BdpAppInfoUtil.getInstance().getHostString(1004, "https://developer.toutiao.com/unsupported");
    }

    private void monitorRenderSize() {
        Object obj = this.mRender;
        if (obj != null && (obj instanceof NativeNestWebView)) {
            ((View) obj).addOnLayoutChangeListener(this.mOnLayoutChangeListener);
        }
    }

    private void unMonitorRenderSize() {
        Object obj = this.mRender;
        if (obj != null && (obj instanceof NativeNestWebView)) {
            ((View) obj).removeOnLayoutChangeListener(this.mOnLayoutChangeListener);
        }
    }

    public void addBridge() {
        WebComponentBridge webComponentBridge = new WebComponentBridge(this);
        this.mBridge = webComponentBridge;
        this.mWebView.addJavascriptInterface(webComponentBridge, "ttJSCore");
    }

    public void reloadErrorUrl() {
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.component.nativeview.webview.NativeWebView.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                WebViewWrapper webViewWrapper = NativeWebView.this.mWebView;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("document.location.replace('");
                sb.append(NativeWebView.this.mWebViewClient.getErrorUrl());
                sb.append("')");
                webViewWrapper.evaluateJavascript(StringBuilderCache.release(sb), null);
            }
        });
    }

    public class WebViewWrapper extends WebView {
        public void com_tt_miniapp_component_nativeview_webview_NativeWebView$WebViewWrapper__onDetachedFromWindow$___twin___() {
            super.onDetachedFromWindow();
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            com_tt_miniapp_component_nativeview_webview_NativeWebView$WebViewWrapper_com_ss_android_ugc_aweme_security_web_WebviewLancet_onDetachedFromWindow(this);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return com_tt_miniapp_component_nativeview_webview_NativeWebView$WebViewWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return com_tt_miniapp_component_nativeview_webview_NativeWebView$WebViewWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
        }

        @Override // android.webkit.WebView
        public void destroy() {
            super.destroy();
            ((JsRuntimeService) NativeWebView.this.mAppContext.getService(JsRuntimeService.class)).webviewEvent(NativeWebView.this.mWebViewId, UniApp.WebViewEvent.DESTROY);
        }

        public static void com_tt_miniapp_component_nativeview_webview_NativeWebView$WebViewWrapper_com_ss_android_ugc_aweme_security_web_WebviewLancet_onDetachedFromWindow(WebViewWrapper webViewWrapper) {
            if (C0WN4.LIZIZ(webViewWrapper, HostLancetType.WebViewLancet)) {
                webViewWrapper.com_tt_miniapp_component_nativeview_webview_NativeWebView$WebViewWrapper__onDetachedFromWindow$___twin___();
            } else {
                WebViewPageContextProvider.INSTANCE.removePageContainer(webViewWrapper);
                webViewWrapper.com_tt_miniapp_component_nativeview_webview_NativeWebView$WebViewWrapper__onDetachedFromWindow$___twin___();
            }
        }

        private boolean isInDownArea(MotionEvent motionEvent) {
            if (motionEvent.getRawX() < NativeWebView.this.mDownAreaMaxX + getLeft()) {
                return true;
            }
            return false;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() == 0) {
                NativeWebView.this.mParentView.canScroll = true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }

        public boolean com_tt_miniapp_component_nativeview_webview_NativeWebView$WebViewWrapper__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(this) && isInDownArea(motionEvent)) {
                    NativeWebView.this.x_init = motionEvent.getX();
                    NativeWebView.this.y_init = motionEvent.getY();
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
                NativeWebView.this.x_init = -1.0f;
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        public boolean com_tt_miniapp_component_nativeview_webview_NativeWebView$WebViewWrapper__onTouchEvent$___twin___(MotionEvent motionEvent) {
            try {
                if (motionEvent.getAction() == 1) {
                    NativeWebView nativeWebView = NativeWebView.this;
                    if (nativeWebView.x_init != -1.0f) {
                        float x = motionEvent.getX();
                        NativeWebView nativeWebView2 = NativeWebView.this;
                        nativeWebView.dx = x - nativeWebView2.x_init;
                        nativeWebView2.dy = motionEvent.getY() - NativeWebView.this.y_init;
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(this)) {
                            NativeWebView nativeWebView3 = NativeWebView.this;
                            if (nativeWebView3.dx > nativeWebView3.mSwipBackMinDx && Math.abs(nativeWebView3.dy) < NativeWebView.this.mSwipBackMaxDy) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(this);
                                return true;
                            }
                        }
                    }
                }
                return super.onTouchEvent(motionEvent);
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.we.nat14", "com_tt_miniapp_component_nativeview_webview_NativeWebView$WebViewWrapper__onTouchEvent$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                return true;
            }
        }

        public static boolean com_tt_miniapp_component_nativeview_webview_NativeWebView$WebViewWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(WebViewWrapper webViewWrapper, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(webViewWrapper.com_tt_miniapp_component_nativeview_webview_NativeWebView$WebViewWrapper__onInterceptTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZIZ(zBooleanValue, motionEvent, webViewWrapper);
                        return zBooleanValue;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.we.nat14", "com_tt_miniapp_component_nativeview_webview_NativeWebView$WebViewWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        public static boolean com_tt_miniapp_component_nativeview_webview_NativeWebView$WebViewWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(WebViewWrapper webViewWrapper, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(webViewWrapper.com_tt_miniapp_component_nativeview_webview_NativeWebView$WebViewWrapper__onTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, webViewWrapper);
                        return zBooleanValue;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.we.nat14", "com_tt_miniapp_component_nativeview_webview_NativeWebView$WebViewWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        public WebViewWrapper(Context context) {
            super(context);
            try {
                C483300Iqb c483300Iqb = C483300Iqb.b;
                if (c483300Iqb.isTTWebView(this)) {
                    IBdpTTWebViewExtension iBdpTTWebViewExtensionCreateTTWebViewExtension = c483300Iqb.createTTWebViewExtension(this);
                    NativeWebView.this.mTTWebViewExtension = iBdpTTWebViewExtensionCreateTTWebViewExtension;
                    TTWebviewPerformanceTiming tTWebviewPerformanceTiming = new TTWebviewPerformanceTiming(iBdpTTWebViewExtensionCreateTTWebViewExtension);
                    NativeWebView.this.mTTWebviewPerformanceTiming = tTWebviewPerformanceTiming;
                    NativeWebView.this.mTTWebViewExtension.setPerformanceTimingListener(tTWebviewPerformanceTiming);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.com3.na.we.nat14", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("tma_NativeWebView", th);
            }
            if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && WebViewCSRFSettings.INSTANCE.get()) {
                WebSettings settings = getSettings();
                String userAgentString = settings.getUserAgentString();
                if (!userAgentString.contains("BytedanceWebview/d8a21c6")) {
                    StringBuilder sb = new StringBuilder(userAgentString);
                    if (!TextUtils.isEmpty(sb)) {
                        sb.append(" ");
                    }
                    sb.append("BytedanceWebview/d8a21c6");
                    GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(settings, sb.toString());
                }
            }
        }

        @Override // android.webkit.WebView, android.view.View
        public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
            NativeWebView.this.mParentView.canScroll = !z2;
            super.onOverScrolled(i, i2, z, z2);
        }

        @Override // android.webkit.WebView, android.view.View
        public void onScrollChanged(int i, int i2, int i3, int i4) {
            AppbrandSinglePage page;
            boolean z;
            super.onScrollChanged(i, i2, i3, i4);
            if ((i4 <= 0 || i2 <= 0) && (page = NativeWebView.this.mRender.getPage()) != null) {
                if (i2 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                page.setScrollTop(z);
            }
        }
    }

    private void cleanWebView() throws JSONException {
        this.mWebView.setWebChromeClient(null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(this.mWebView, null);
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this);
            try {
                this.mWebView.destroy();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.com3.na.we.nat2", "cle1wev", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    private void restoreWindowSoftInputMode() {
        Activity currentActivity = getMiniAppContext().getCurrentActivity();
        if (this.mOriginalWindowSoftInputMode != null && currentActivity != null && currentActivity.getWindow() != null) {
            currentActivity.getWindow().setSoftInputMode(this.mOriginalWindowSoftInputMode.intValue());
        }
    }

    private void saveAndSetWindowSoftInputMode() {
        Activity currentActivity = getMiniAppContext().getCurrentActivity();
        if (currentActivity != null && currentActivity.getWindow() != null && currentActivity.getWindow().getAttributes() != null) {
            this.mOriginalWindowSoftInputMode = Integer.valueOf(currentActivity.getWindow().getAttributes().softInputMode);
            currentActivity.getWindow().setSoftInputMode(16);
        }
    }

    public C0J12 getFileChooseHandler() {
        AppbrandSinglePage currentPage;
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) this.mAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
            return currentPage.getFileChooseHandler();
        }
        return null;
    }

    public boolean onBackPressed() {
        if (UIUtils.isKeyboardActive(((KeyBoardHeightService) this.mAppContext.getService(KeyBoardHeightService.class)).getKeyboardHeight())) {
            InputMethodUtil.hideSoftKeyboard(this.mAppContext.getCurrentActivity());
        }
        VideoFullScreenHelper videoFullScreenHelper = this.mHelper;
        if (videoFullScreenHelper != null && videoFullScreenHelper.exitFullScreenManual()) {
            return true;
        }
        ComponentWebViewClient componentWebViewClient = this.mWebViewClient;
        if (componentWebViewClient != null) {
            componentWebViewClient.setLoadUrlByBack(true);
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(this.mWebView)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(this.mWebView);
            return true;
        }
        return false;
    }

    public void onPause() {
        try {
            this.mWebView.onPause();
            restoreWindowSoftInputMode();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.we.nat2", "opau", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_NativeWebView", "onPause", e);
        }
    }

    public void onResume() {
        try {
            this.mWebView.onResume();
            saveAndSetWindowSoftInputMode();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.we.nat2", "ores3", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_NativeWebView", "onResume", e);
        }
    }

    public void removeView() throws JSONException {
        WebViewWrapper webViewWrapper = this.mWebView;
        if (webViewWrapper != null) {
            webViewWrapper.setWebChromeClient(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(this.mWebView, null);
            try {
                this.mWebView.destroy();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.com3.na.we.nat2", "remv", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("tma_NativeWebView", th);
            }
        }
        this.mParentView.hasChild = false;
        cleanWebView();
        unMonitorRenderSize();
        restoreWindowSoftInputMode();
    }

    public void initWebView() throws JSONException, NumberFormatException {
        IBaseBundleVersionInfo currentVersionInfo;
        boolean z;
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 2.0f);
        addView(this.mWebView, new FrameLayout.LayoutParams(-1, -1));
        addView(this.mProgressBarView, new FrameLayout.LayoutParams(-1, iDip2Px));
        this.mProgressBarView.hide();
        setProgressBarColor(this.mCurrentProgressColor);
        WebSettings settings = this.mWebView.getSettings();
        BaseBundleModel baseBundle = ((JsRuntimeService) this.mAppContext.getService(JsRuntimeService.class)).getBaseBundle();
        if (baseBundle == null || (currentVersionInfo = baseBundle.getVersionInfo()) == null) {
            currentVersionInfo = MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo();
        }
        AppbrandWebSettingsUtil.setDefaultSetting(currentVersionInfo, settings);
        AppbrandWebSettingsUtil.enableZoomSupport(settings);
        AppbrandWebSettingsUtil.setDomStorageEnabled(settings);
        AppbrandWebSettingsUtil.setSafeBrowsingEnable(settings);
        if (DebugUtil.debug() || ChannelUtil.isLocalTest()) {
            if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
                z = false;
            } else {
                z = true;
            }
            WebView.setWebContentsDebuggingEnabled(z);
        }
        this.mWebView.setWebChromeClient(new NativeWebViewChromeClientFlavor(this, getMiniAppContext()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(this.mWebView, this.mWebViewClient);
        addBridge();
        ((WebViewManager) this.mAppContext.getService(WebViewManager.class)).addWebComponent(this);
        ((JsRuntimeService) this.mAppContext.getService(JsRuntimeService.class)).notifyWebViewReady(this.mWebViewId);
        this.mDomainInterceptor = new WebViewDomainInterceptor(this.mAppContext, this.mWebView, new WebViewDomainInterceptor.ErrorPageListener() { // from class: com.tt.miniapp.component.nativeview.webview.NativeWebView.3
            @Override // com.tt.miniapp.component.nativeview.webview.WebViewDomainInterceptor.ErrorPageListener
            public void callbackErrorMessage(String str, WebViewDomainInterceptor.ErrorPageListener.ErrorType errorType) throws JSONException {
                Uri uri = Uri.parse(str);
                if (errorType == WebViewDomainInterceptor.ErrorPageListener.ErrorType.DOMAIN_INVALID) {
                    NativeWebView.this.callbackWebViewErrorIntercepted(str, String.format("domain `%s` is not in allow list", uri.getHost()), 5, "D");
                } else if (errorType == WebViewDomainInterceptor.ErrorPageListener.ErrorType.SCHEMA_INVALID) {
                    NativeWebView.this.callbackWebViewErrorIntercepted(str, String.format("not support protocol: %s", uri.getScheme()), 6, "D");
                } else {
                    if (errorType != WebViewDomainInterceptor.ErrorPageListener.ErrorType.HOST_NOT_SUPPORT_SCHEMA) {
                        return;
                    }
                    NativeWebView.this.callbackWebViewErrorIntercepted(str, String.format("host does not support schema: %s", str), 7, "D");
                }
            }

            @Override // com.tt.miniapp.component.nativeview.webview.WebViewDomainInterceptor.ErrorPageListener
            public void onLoadErrorPage(String str, String str2, boolean z2) {
                NativeWebView nativeWebView = NativeWebView.this;
                nativeWebView.loadUnsafeTipPage(nativeWebView.mWebView, str, str2, z2);
            }
        });
        this.mWebViewAuthProcess = new WebViewAuthProcess(this.mAppContext, this.mWebView, this.mRouteId);
    }

    public boolean com_tt_miniapp_component_nativeview_webview_NativeWebView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_NativeWebView", "onTouchEvent ", Boolean.valueOf(zOnTouchEvent));
        }
        return zOnTouchEvent;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_NativeWebView", "dispatchTouchEvent ", Boolean.valueOf(zDispatchTouchEvent));
        }
        return zDispatchTouchEvent;
    }

    public boolean interceptUrlByDomainCheck(String str) {
        WebViewDomainInterceptor webViewDomainInterceptor;
        if (isAlreadyDisplayErrorPage(str) || (webViewDomainInterceptor = this.mDomainInterceptor) == null) {
            return false;
        }
        return webViewDomainInterceptor.interceptUrl(str, false);
    }

    public boolean isAlreadyDisplayErrorPage(String str) {
        if (str != null) {
            if (str.startsWith(getUnsafePageUrl()) || str.startsWith("file:///android_asset/error-page.html")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        if (windowInsets != null) {
            setPadding(0, 0, 0, Math.max(0, windowInsets.getSystemWindowInsetBottom()));
            return windowInsets.consumeSystemWindowInsets();
        }
        return windowInsets;
    }

    public void setProgressBarColor(String str) {
        try {
            String strRgbaToFullARGBStr = UIUtils.rgbaToFullARGBStr(str, this.mCurrentProgressColor);
            if (!TextUtils.isEmpty(strRgbaToFullARGBStr)) {
                this.mCurrentProgressColor = strRgbaToFullARGBStr;
                this.mProgressBarView.setProgressDrawable(new ClipDrawable(new ColorDrawable(UIUtils.parseColor(strRgbaToFullARGBStr)), 3, 1));
            }
        } catch (IllegalColorException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.we.nat2", "sepro2barcol", "com/bytedance/bdp/bdpbase/util/IllegalColorException", ProfileManager.VERSION);
            BdpLogger.e("tma_NativeWebView", e);
        }
    }

    public void addView(ParamsProvider paramsProvider) {
        if (this.mParentView != null && this.mRender != null) {
            try {
                JSONObject jSONObjectAsJsonObj = paramsProvider.asJsonObj();
                this.mParentView.addView(this, new AbsoluteLayout.LayoutParams(this.mRender.getRenderWidth(), this.mRender.getRenderHeight(), -this.mParentView.getWebScrollX(), -this.mParentView.getWebScrollY()));
                setProgressBarColor(jSONObjectAsJsonObj.optString("progressBarColor"));
                monitorRenderSize();
                this.mParentView.hasChild = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.we.nat2", "av", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.printStacktrace(e);
            }
        }
    }

    public void updateView(ParamsProvider paramsProvider) {
        try {
            JSONObject jSONObjectAsJsonObj = paramsProvider.asJsonObj();
            String strOptString = jSONObjectAsJsonObj.optString("src");
            if (!TextUtils.isEmpty(strOptString)) {
                loadUrl(strOptString, false);
            }
            if (jSONObjectAsJsonObj.has("progressBarColor")) {
                setProgressBarColor(jSONObjectAsJsonObj.optString("progressBarColor"));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.we.nat2", "uv", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_NativeWebView", "updateView error ", e);
        }
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        this.mWebView.evaluateJavascript(str, valueCallback);
    }

    public void bind(AbsoluteLayout absoluteLayout, WebViewManager.IRender iRender) {
        this.mParentView = absoluteLayout;
        this.mRender = iRender;
        this.mWebViewClient.setWebViewCallback(new WebViewCallback() { // from class: com.tt.miniapp.component.nativeview.webview.NativeWebView.2
            @Override // com.tt.miniapp.component.nativeview.webview.NativeWebView.WebViewCallback
            public void onPageFinished(WebView webView, String str) throws JSONException {
                if (!NativeWebView.this.isAlreadyDisplayErrorPage(str)) {
                    NativeWebView.this.callbackWebViewEvent(str, "onWebViewFinishLoad");
                }
                CookieManager.getInstance().flush();
            }

            @Override // com.tt.miniapp.component.nativeview.webview.NativeWebView.WebViewCallback
            public void onPageStart(WebView webView, String str, Bitmap bitmap) throws JSONException {
                NativeWebView.this.callbackWebViewEvent(str, "onWebViewStartLoad");
            }

            @Override // com.tt.miniapp.component.nativeview.webview.NativeWebView.WebViewCallback
            public void onPageError(WebView webView, int i, String str, String str2) throws JSONException {
                NativeWebView.this.callbackWebViewError(str2, String.format("load url error: errMsg: %s, errCode: %s", "load error", Integer.valueOf(i)), 9, "D");
            }
        });
    }

    public boolean interceptUrlByHost(Context context, String str) {
        return ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).interceptOpenWebUrl(context, str);
    }

    public static boolean com_tt_miniapp_component_nativeview_webview_NativeWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(NativeWebView nativeWebView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(nativeWebView.com_tt_miniapp_component_nativeview_webview_NativeWebView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, nativeWebView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.we.nat2", "com_tt_miniapp_component_nativeview_webview_NativeWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void callbackWebViewEvent(String str, String str2) throws JSONException {
        if (this.mRender == null) {
            return;
        }
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("embedId", Integer.valueOf(getWebViewId()));
        jsonBuilder.put("src", str);
        ((WebViewManager) this.mAppContext.getService(WebViewManager.class)).publish(this.mRender.getWebViewId(), str2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build()));
    }

    public void loadUrl(String str, boolean z) {
        this.mWebViewClient.setClearHistory(z);
        if (interceptUrlByHost(getContext(), str)) {
            ((MiniAppViewService) this.mAppContext.getService(MiniAppViewService.class)).goBackOrFinish();
        } else {
            if (interceptUrlByDomainCheck(str)) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.mWebView, str);
        }
    }

    private void startWebBrowser(Context context, String str, boolean z) {
        ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openWebBrowser(context, str, z);
    }

    public void callbackWebViewError(String str, String str2, int i, String str3) throws JSONException {
        if (this.mRender == null) {
            return;
        }
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("embedId", Integer.valueOf(getWebViewId()));
        jsonBuilder.put("src", str);
        jsonBuilder.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
        jsonBuilder.put("errorType", str3);
        jsonBuilder.put("errorCode", Integer.valueOf(i));
        ((WebViewManager) this.mAppContext.getService(WebViewManager.class)).publish(this.mRender.getWebViewId(), "onWebViewError", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build()));
    }

    public void callbackWebViewErrorIntercepted(String str, String str2, int i, String str3) throws JSONException {
        if (this.mRender == null) {
            return;
        }
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("embedId", Integer.valueOf(getWebViewId()));
        jsonBuilder.put("src", str);
        jsonBuilder.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
        jsonBuilder.put("errorType", str3);
        jsonBuilder.put("errorCode", Integer.valueOf(i));
        jsonBuilder.put("isIntercepted", Boolean.TRUE);
        ((WebViewManager) this.mAppContext.getService(WebViewManager.class)).publish(this.mRender.getWebViewId(), "onWebViewError", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build()));
    }

    public void loadUnsafeTipPage(WebView webView, String str, String str2, boolean z) {
        String unsafePageUrl = getUnsafePageUrl();
        try {
            if (!TextUtils.isEmpty(unsafePageUrl)) {
                StringBuilder sb = new StringBuilder(unsafePageUrl);
                sb.append("?");
                sb.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
                Uri uri = Uri.parse(str);
                int iHashCode = str2.hashCode();
                if (iHashCode != 290602151) {
                    if (iHashCode == 1224424441 && str2.equals("webview")) {
                        Set<String> apiWhiteList = ((SandboxAppService) this.mAppContext.getService(SandboxAppService.class)).getApiWhiteList();
                        if (apiWhiteList != null && apiWhiteList.contains("webview_error")) {
                            sb.append("&cp_open_unconfig_domain=");
                            sb.append(Uri.encode(str));
                        } else {
                            String host = uri.getHost();
                            String strSubstring = str.substring(0, str.indexOf(host) + host.length());
                            sb.append("&unconfig_domain=");
                            sb.append(Uri.encode(strSubstring));
                        }
                    }
                } else if (str2.equals("webview_schema")) {
                    String scheme = uri.getScheme();
                    int iIndexOf = str.indexOf(63);
                    sb.append("&unconfig_schema=");
                    sb.append(Uri.encode(scheme));
                    sb.append("&unconfig_schema_path=");
                    if (iIndexOf != -1) {
                        str = str.substring(0, iIndexOf);
                    }
                    sb.append(str);
                }
                if (webView != null) {
                    if (z) {
                        webView.evaluateJavascript(String.format("window.location.replace('%s')", sb.toString()), null);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, sb.toString());
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.we.nat2", "louns1tip1pag", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("tma_NativeWebView", e);
            }
            if (webView != null) {
                StringBuilder sb2 = new StringBuilder(unsafePageUrl);
                sb2.append("?");
                sb2.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
                if (z) {
                    webView.evaluateJavascript(String.format("window.location.replace('%s')", sb2.toString()), null);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, sb2.toString());
                }
            }
        }
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        startWebBrowser(getContext(), str, true);
    }

    public NativeWebView(Context context, int i, String str, AbsoluteLayout absoluteLayout, WebViewManager.IRender iRender, BdpAppContext bdpAppContext) throws JSONException, NumberFormatException {
        super(context);
        this.mCurrentProgressColor = "#51a0d8";
        this.mDownAreaMaxX = DensityUtil.dip2px(getContext(), 80.0f);
        this.mSwipBackMinDx = DensityUtil.dip2px(getContext(), 60.0f);
        this.mSwipBackMaxDy = DensityUtil.dip2px(getContext(), 320.0f);
        this.y_init = 0.0f;
        this.dy = 0.0f;
        this.x_init = -1.0f;
        this.dx = 0.0f;
        this.mOnLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.tt.miniapp.component.nativeview.webview.NativeWebView.4
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                NativeWebView nativeWebView = NativeWebView.this;
                if (nativeWebView.mRender != null && nativeWebView.mParentView != null) {
                    ViewGroup.LayoutParams layoutParams = nativeWebView.getLayoutParams();
                    if (layoutParams instanceof AbsoluteLayout.LayoutParams) {
                        if (layoutParams.width != NativeWebView.this.mRender.getRenderWidth() || layoutParams.height != NativeWebView.this.mRender.getRenderHeight()) {
                            if (DebugUtil.DEBUGLOG) {
                                BdpLogger.d("tma_NativeWebView", "onLayoutChange", "width", Integer.valueOf(layoutParams.width), "height", Integer.valueOf(layoutParams.height), "windowWidth", Integer.valueOf(NativeWebView.this.mRender.getRenderWidth()), "windowHeight", Integer.valueOf(NativeWebView.this.mRender.getRenderHeight()));
                            }
                            layoutParams.width = NativeWebView.this.mRender.getRenderWidth();
                            layoutParams.height = NativeWebView.this.mRender.getRenderHeight();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(NativeWebView.this, layoutParams);
                        }
                    }
                }
            }
        };
        this.mRouteId = str;
        this.mWebViewId = i;
        WebViewWrapper webViewWrapper = new WebViewWrapper(context);
        this.mWebView = webViewWrapper;
        webViewWrapper.setDownloadListener(this);
        this.mAppContext = bdpAppContext;
        this.mWebView.getSettings().setMediaPlaybackRequiresUserGesture(ComponentConfig.Companion.getMediaPlaybackRequiresUserGesture());
        CookieManager.getInstance().setAcceptThirdPartyCookies(this.mWebView, true);
        this.mProgressBarView = new ProgressBarView(context);
        this.mWebViewClient = new ComponentWebViewClient(bdpAppContext);
        initWebView();
        saveAndSetWindowSoftInputMode();
        bind(absoluteLayout, iRender);
    }
}
