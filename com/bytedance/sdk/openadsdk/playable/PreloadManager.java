package com.bytedance.sdk.openadsdk.playable;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.playable.PlayablePlugin;
import com.bytedance.sdk.openadsdk.playable.callback.ExtraActivityResult;
import com.bytedance.sdk.openadsdk.playable.model.PlayableMeta;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class PreloadManager {
    public static final PreloadManager INSTANCE = new PreloadManager();
    public int PLAYABLE_LANDING_PRELOAD_COUNT_DEFAULT = 3;
    public final LruCache<String, IPreloadModel> mWebViewLruCache = new LruCache<>(1);

    public interface IPlayableBindController {
        void onBind(WebView webView);

        void onHidePlayableLoading(int i);

        void onUnBind();
    }

    public interface IPreloadModel {
        void bindController(IPlayableBindController iPlayableBindController);

        void destroyModel();

        PlayableMeta getPlayableMeta();

        PlayablePlugin getPlayablePlugin();

        WEB_VIEW_STATUS getStatus();

        WebView getWebView();

        boolean isPreload();

        void onPause();

        void onPlayablePageFinished(WebView webView, String str);

        void onPlayableReceivedError(WebView webView, int i, String str, String str2);

        void onPlayableReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse);

        void onResume();

        void preloadStart();

        void reportResRequest(String str);

        void reportResRequestHitLocal(String str);

        void setExtraActivityResult(ExtraActivityResult extraActivityResult);

        void startUrl();

        void unbindController();
    }

    public enum WEB_VIEW_STATUS {
        STATUS_NEW,
        STATUS_LOADING,
        STATUS_FINISH,
        STATUS_ERROR
    }

    public class PreloadWebViewModel implements IPreloadModel {
        public ExtraActivityResult activityResult;
        public final boolean isPreload;
        public ActionProxy mActionProxy;
        public final Context mApplicationContext;
        public Activity mContext;
        public WebView mInnerWebView;
        public JsEventProxy mJsEventProxy;
        public final PlayableMeta mMaterialMeta;
        public IPlayableBindController mPlayableBindController;
        public PlayablePlugin mPlayablePlugin;
        public PlayablePreloadListener mPreloadListener;
        public final PlayablePlugin.SceneType mSceneType;
        public final String mUrl;
        public int mWebRequestHitLocalTimes;
        public int mWebRequestTimes;
        public int mWebViewProgress;
        public ViewGroup viewGroup;
        public boolean mWebViewSuc = true;
        public WEB_VIEW_STATUS mStatus = WEB_VIEW_STATUS.STATUS_NEW;

        public void onStop() {
        }

        @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
        public PlayableMeta getPlayableMeta() {
            return this.mMaterialMeta;
        }

        @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
        public PlayablePlugin getPlayablePlugin() {
            return this.mPlayablePlugin;
        }

        @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
        public WebView getWebView() {
            return this.mInnerWebView;
        }

        @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
        public boolean isPreload() {
            return this.isPreload;
        }

        private void initWebViewSetting() {
            PlayableWebSettings.set(this.mInnerWebView);
        }

        @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
        public WEB_VIEW_STATUS getStatus() {
            if (!this.mWebViewSuc) {
                return WEB_VIEW_STATUS.STATUS_ERROR;
            }
            return this.mStatus;
        }

        @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
        public void onPause() throws JSONException {
            if (this.mPlayablePlugin != null) {
                sendMuteEvent(true);
                this.mPlayablePlugin.onPause();
                this.mPlayablePlugin.setViewable(false);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
        public void onResume() throws JSONException {
            if (this.mPlayablePlugin != null) {
                sendMuteEvent(false);
                this.mPlayablePlugin.onResume();
                this.mPlayablePlugin.setViewable(true);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
        public void startUrl() {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.mInnerWebView, this.mUrl);
            PlayablePlugin playablePlugin = this.mPlayablePlugin;
            if (playablePlugin != null) {
                playablePlugin.reportUrlLoadStart(this.mUrl);
            }
            this.mStatus = WEB_VIEW_STATUS.STATUS_LOADING;
        }

        @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
        public void unbindController() throws JSONException {
            this.mPlayableBindController.onUnBind();
            if (this.isPreload) {
                resetStatus();
            } else {
                destroyModel();
            }
        }

        private void initView() throws JSONException {
            this.mInnerWebView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            initPlayablePlugin();
            initWebViewSetting();
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(this.mInnerWebView, new WebViewClient() { // from class: com.bytedance.sdk.openadsdk.playable.PreloadManager.PreloadWebViewModel.1
                @Override // android.webkit.WebViewClient
                public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                    return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    return com_bytedance_sdk_openadsdk_playable_PreloadManager$PreloadWebViewModel$1_com_ss_android_ugc_aweme_net_lancet_WebLancet_shouldInterceptRequest(this, webView, str);
                }

                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    PreloadWebViewModel.this.onPlayablePageFinished(webView, str);
                }

                public WebResourceResponse com_bytedance_sdk_openadsdk_playable_PreloadManager$PreloadWebViewModel$1__shouldInterceptRequest$___twin___(WebView webView, String str) {
                    WebResourceResponse webResourceResponseOnGeckoFindRes;
                    try {
                        PreloadWebViewModel.this.reportResRequest(str);
                        PlayablePreloadListener playablePreloadListener = PreloadWebViewModel.this.mPreloadListener;
                        if (playablePreloadListener != null) {
                            webResourceResponseOnGeckoFindRes = playablePreloadListener.onGeckoFindRes(webView, str);
                        } else {
                            webResourceResponseOnGeckoFindRes = null;
                        }
                        if (webResourceResponseOnGeckoFindRes != null) {
                            PreloadWebViewModel.this.reportResRequestHitLocal(str);
                            return webResourceResponseOnGeckoFindRes;
                        }
                        return super.shouldInterceptRequest(webView, str);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PreloadManager$PreloadWebViewModel$1", "com_bytedance_sdk_openadsdk_playable_PreloadManager$PreloadWebViewModel$1__shouldInterceptRequest$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                    PreloadWebViewModel.this.onPlayableReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                }

                public static WebResourceResponse com_bytedance_sdk_openadsdk_playable_PreloadManager$PreloadWebViewModel$1_com_ss_android_ugc_aweme_net_lancet_WebLancet_shouldInterceptRequest(AnonymousClass1 anonymousClass1, WebView webView, String str) {
                    if (!NetWorkMonitorGlobalConfig.isReady()) {
                        return anonymousClass1.com_bytedance_sdk_openadsdk_playable_PreloadManager$PreloadWebViewModel$1__shouldInterceptRequest$___twin___(webView, str);
                    }
                    InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str, null, webView, null, null, InterceptActionEnum.CONTINUE));
                    if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
                        return interceptContextOnShouldInterceptRequestUrl.getResponse();
                    }
                    if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
                        throw interceptContextOnShouldInterceptRequestUrl.getException();
                    }
                    return anonymousClass1.com_bytedance_sdk_openadsdk_playable_PreloadManager$PreloadWebViewModel$1__shouldInterceptRequest$___twin___(interceptContextOnShouldInterceptRequestUrl.getWebView(), interceptContextOnShouldInterceptRequestUrl.getRequest());
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i, String str, String str2) {
                    super.onReceivedError(webView, i, str, str2);
                    PreloadWebViewModel.this.onPlayableReceivedError(webView, i, str, str2);
                }
            });
            this.mInnerWebView.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.playable.PreloadManager.PreloadWebViewModel.2
                @Override // android.webkit.WebChromeClient
                public boolean onConsoleMessage(ConsoleMessage consoleMessage) throws JSONException {
                    PlayablePlugin playablePlugin;
                    JSONObject jSONObjectIsEventReportLog = PreloadWebViewModel.this.isEventReportLog(consoleMessage.message());
                    if (jSONObjectIsEventReportLog != null && (playablePlugin = PreloadWebViewModel.this.mPlayablePlugin) != null && playablePlugin.getActionProxy() != null) {
                        PreloadWebViewModel.this.mPlayablePlugin.getActionProxy().onReportEvent(jSONObjectIsEventReportLog.optString("label"), jSONObjectIsEventReportLog.optJSONObject(MiPushMessage.KEY_EXTRA));
                    }
                    return super.onConsoleMessage(consoleMessage);
                }
            });
            preloadStart();
            startUrl();
        }

        private void resetStatus() {
            if (this.mInnerWebView == null) {
                return;
            }
            this.mWebRequestHitLocalTimes = 0;
            this.mWebRequestTimes = 0;
            this.mWebViewSuc = true;
            this.mWebViewProgress = 0;
            PlayablePlugin playablePlugin = this.mPlayablePlugin;
            if (playablePlugin != null) {
                playablePlugin.resetAll();
                this.mPlayablePlugin.setUrl(this.mUrl);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.mInnerWebView, this.mMaterialMeta.getUrl());
            PlayablePlugin playablePlugin2 = this.mPlayablePlugin;
            if (playablePlugin2 != null) {
                playablePlugin2.reportUrlLoadStart(this.mUrl);
            }
            this.mStatus = WEB_VIEW_STATUS.STATUS_LOADING;
        }

        @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
        public void destroyModel() throws JSONException {
            PlayablePlugin playablePlugin = this.mPlayablePlugin;
            if (playablePlugin != null) {
                playablePlugin.clear();
            }
            if (this.mInnerWebView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.mInnerWebView, "about:blank");
                this.mInnerWebView.setWebChromeClient(null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(this.mInnerWebView, null);
                this.mInnerWebView.destroy();
            }
            this.mInnerWebView = null;
        }

        @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
        public void preloadStart() {
            if (!this.isPreload) {
                return;
            }
            try {
                this.viewGroup = (ViewGroup) this.mContext.findViewById(R.id.content);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PreloadManager$PreloadWebViewModel", "preloadStart", "java/lang/Throwable", ProfileManager.VERSION);
            }
            ViewGroup viewGroup = this.viewGroup;
            if (viewGroup != null && (viewGroup instanceof ViewGroup)) {
                this.mInnerWebView.setVisibility(4);
                this.viewGroup.addView(this.mInnerWebView);
            }
        }

        private void initPlayablePlugin() throws JSONException {
            if (this.mPlayablePlugin != null) {
                return;
            }
            ActionProxy actionProxy = new ActionProxy() { // from class: com.bytedance.sdk.openadsdk.playable.PreloadManager.PreloadWebViewModel.3
                @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
                public NetType getNetType() {
                    ActionProxy actionProxy2 = PreloadWebViewModel.this.mActionProxy;
                    if (actionProxy2 != null) {
                        return actionProxy2.getNetType();
                    }
                    return super.getNetType();
                }

                @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
                public void onSendReward() {
                    ActionProxy actionProxy2 = PreloadWebViewModel.this.mActionProxy;
                    if (actionProxy2 != null) {
                        actionProxy2.onSendReward();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
                public void onDownloadApp(JSONObject jSONObject) {
                    ActionProxy actionProxy2 = PreloadWebViewModel.this.mActionProxy;
                    if (actionProxy2 != null) {
                        actionProxy2.onDownloadApp(jSONObject);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
                public void onPreventTouchEvent(boolean z) {
                    ActionProxy actionProxy2 = PreloadWebViewModel.this.mActionProxy;
                    if (actionProxy2 != null) {
                        actionProxy2.onPreventTouchEvent(z);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
                public void onReportEventV1(JSONObject jSONObject) {
                    ActionProxy actionProxy2 = PreloadWebViewModel.this.mActionProxy;
                    if (actionProxy2 != null) {
                        actionProxy2.onReportEventV1(jSONObject);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
                public void onSubscribeApp(JSONObject jSONObject) {
                    ActionProxy actionProxy2 = PreloadWebViewModel.this.mActionProxy;
                    if (actionProxy2 != null) {
                        actionProxy2.onSubscribeApp(jSONObject);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
                public void onUserClose(JSONObject jSONObject) {
                    ActionProxy actionProxy2 = PreloadWebViewModel.this.mActionProxy;
                    if (actionProxy2 != null) {
                        actionProxy2.onUserClose(jSONObject);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
                public void onUserOpenAdLandPageLinks(JSONObject jSONObject) {
                    ActionProxy actionProxy2 = PreloadWebViewModel.this.mActionProxy;
                    if (actionProxy2 != null) {
                        actionProxy2.onUserOpenAdLandPageLinks(jSONObject);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
                public void onUserReportAd(JSONObject jSONObject) {
                    ActionProxy actionProxy2 = PreloadWebViewModel.this.mActionProxy;
                    if (actionProxy2 != null) {
                        actionProxy2.onUserReportAd(jSONObject);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
                public boolean onDownloadMedia(JSONObject jSONObject) {
                    PreloadWebViewModel preloadWebViewModel = PreloadWebViewModel.this;
                    ExtraActivityResult extraActivityResult = preloadWebViewModel.activityResult;
                    if (extraActivityResult != null) {
                        return extraActivityResult.onDownloadMedia(jSONObject);
                    }
                    ActionProxy actionProxy2 = preloadWebViewModel.mActionProxy;
                    if (actionProxy2 != null) {
                        return actionProxy2.onDownloadMedia(jSONObject);
                    }
                    return super.onDownloadMedia(jSONObject);
                }

                @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
                public void onOpenCamera(Intent intent) {
                    PreloadWebViewModel preloadWebViewModel = PreloadWebViewModel.this;
                    ExtraActivityResult extraActivityResult = preloadWebViewModel.activityResult;
                    if (extraActivityResult != null) {
                        extraActivityResult.onOpenCamera(intent);
                        return;
                    }
                    ActionProxy actionProxy2 = preloadWebViewModel.mActionProxy;
                    if (actionProxy2 == null) {
                        return;
                    }
                    actionProxy2.onOpenCamera(intent);
                }

                @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
                public void onPickPhoto(Intent intent) {
                    PreloadWebViewModel preloadWebViewModel = PreloadWebViewModel.this;
                    ExtraActivityResult extraActivityResult = preloadWebViewModel.activityResult;
                    if (extraActivityResult != null) {
                        extraActivityResult.onPickPhoto(intent);
                        return;
                    }
                    ActionProxy actionProxy2 = preloadWebViewModel.mActionProxy;
                    if (actionProxy2 == null) {
                        return;
                    }
                    actionProxy2.onPickPhoto(intent);
                }

                @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
                public void onReportEvent(String str, JSONObject jSONObject) {
                    ActionProxy actionProxy2 = PreloadWebViewModel.this.mActionProxy;
                    if (actionProxy2 != null) {
                        actionProxy2.onReportEvent(str, jSONObject);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
                public void onPlayableLoadFaild(int i, String str) {
                    PreloadWebViewModel preloadWebViewModel = PreloadWebViewModel.this;
                    preloadWebViewModel.mWebViewSuc = false;
                    ActionProxy actionProxy2 = preloadWebViewModel.mActionProxy;
                    if (actionProxy2 != null) {
                        actionProxy2.onPlayableLoadFaild(i, str);
                    }
                    IPlayableBindController iPlayableBindController = PreloadWebViewModel.this.mPlayableBindController;
                    if (iPlayableBindController != null) {
                        iPlayableBindController.onHidePlayableLoading(1);
                    }
                }
            };
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("cid", this.mMaterialMeta.getAdId());
                jSONObject.put("log_extra", this.mMaterialMeta.getExtInfo());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.PreloadManager$PreloadWebViewModel", "initPlayablePlugin", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            PlayablePlugin playablePluginCreateWith = PlayablePlugin.createWith(this.mApplicationContext, this.mInnerWebView, this.mJsEventProxy, actionProxy, this.mSceneType);
            this.mPlayablePlugin = playablePluginCreateWith;
            if (playablePluginCreateWith != null) {
                playablePluginCreateWith.setUrl(this.mUrl);
                playablePluginCreateWith.setIsPreRender(this.isPreload);
                playablePluginCreateWith.setDeviceId(this.mMaterialMeta.getAppInfo().getDeviceId());
                playablePluginCreateWith.setInnerAppName(this.mMaterialMeta.getAppInfo().getInnerAppName());
                playablePluginCreateWith.setAppName(this.mMaterialMeta.getAppInfo().getAppName());
                playablePluginCreateWith.setAppVersion(this.mMaterialMeta.getAppInfo().getAppVersion());
                playablePluginCreateWith.setAdInfo(jSONObject);
                playablePluginCreateWith.setPlayableStyle(this.mMaterialMeta.getPlayableStyle());
                playablePluginCreateWith.setPlayableClick(this.mMaterialMeta.isPlayableClick());
                playablePluginCreateWith.setIsMute(true);
                playablePluginCreateWith.setViewable(false);
                playablePluginCreateWith.setContainerTime(this.mMaterialMeta.getContainerTimeOut());
                playablePluginCreateWith.setJSTime(this.mMaterialMeta.getJSTimeOut());
                playablePluginCreateWith.setTag("embeded_ad");
                Map<String, String> moreAppInfo = this.mMaterialMeta.getMoreAppInfo();
                if (moreAppInfo != null && moreAppInfo.size() > 0) {
                    for (Map.Entry<String, String> entry : moreAppInfo.entrySet()) {
                        this.mPlayablePlugin.addMoreAppInfo(entry.getKey(), entry.getValue());
                    }
                }
                this.mPlayablePlugin.setDensity(PlayableHub.getDensity(this.mContext));
                PlayablePlugin playablePlugin = this.mPlayablePlugin;
                playablePlugin.setScreenWidth(PlayableHub.getScreenWidth(this.mContext));
                playablePlugin.setScreenHeight(PlayableHub.getScreenHeight(this.mContext));
                playablePlugin.setWebViewMarginTop(0);
                playablePlugin.setWebViewMarginLeft(0);
                playablePlugin.setWebViewWidth(PlayableHub.getScreenWidth(this.mContext));
                playablePlugin.setWebViewHeight(PlayableHub.getScreenHeight(this.mContext));
                playablePlugin.setVisibleMarginLeft(0);
                playablePlugin.setVisibleMarginTop(0);
                playablePlugin.setVisibleWidth(PlayableHub.getScreenWidth(this.mContext));
                playablePlugin.setVisibleHeight(PlayableHub.getScreenHeight(this.mContext));
            }
            PlayablePreloadListener playablePreloadListener = this.mPreloadListener;
            if (playablePreloadListener != null) {
                playablePreloadListener.onBindJsBridge(this.mInnerWebView, this.mPlayablePlugin);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
        public void setExtraActivityResult(ExtraActivityResult extraActivityResult) {
            this.activityResult = extraActivityResult;
        }

        @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
        public void reportResRequest(String str) {
            PlayablePlugin playablePlugin = this.mPlayablePlugin;
            if (playablePlugin != null) {
                playablePlugin.reportResRequest(str);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
        public void reportResRequestHitLocal(String str) {
            PlayablePlugin playablePlugin = this.mPlayablePlugin;
            if (playablePlugin != null) {
                playablePlugin.reportResRequestHitLocal(str);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
        public void bindController(IPlayableBindController iPlayableBindController) {
            WebView webView = this.mInnerWebView;
            if (webView == null) {
                return;
            }
            this.mPlayableBindController = iPlayableBindController;
            iPlayableBindController.onBind(webView);
        }

        public void sendMuteEvent(boolean z) {
            if (getStatus() == WEB_VIEW_STATUS.STATUS_ERROR) {
                z = true;
            }
            PlayablePlugin playablePlugin = this.mPlayablePlugin;
            if (playablePlugin != null) {
                playablePlugin.setIsMute(z);
            }
        }

        public JSONObject isEventReportLog(String str) throws JSONException {
            if (TextUtils.isEmpty(str) || !str.startsWith("bytedance://log_event")) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter("label");
                String queryParameter2 = uri.getQueryParameter(MiPushMessage.KEY_EXTRA);
                jSONObject.put("label", queryParameter);
                jSONObject.put(MiPushMessage.KEY_EXTRA, new JSONObject(queryParameter2));
                return jSONObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PreloadManager$PreloadWebViewModel", "isEventReportLog", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return jSONObject;
            }
        }

        @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
        public void onPlayablePageFinished(WebView webView, String str) {
            IPlayableBindController iPlayableBindController;
            this.mStatus = WEB_VIEW_STATUS.STATUS_FINISH;
            PlayablePlugin playablePlugin = this.mPlayablePlugin;
            if (playablePlugin != null) {
                playablePlugin.reportUrlLoadFinish(str);
            }
            if (this.isPreload && this.mInnerWebView.getParent() != null && this.mInnerWebView.getParent() == this.viewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.mInnerWebView.getParent(), this.mInnerWebView);
                this.viewGroup = null;
                this.mContext = null;
            }
            if (this.mWebViewSuc && (iPlayableBindController = this.mPlayableBindController) != null) {
                iPlayableBindController.onHidePlayableLoading(0);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
        public void onPlayableReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            if (webResourceRequest.isForMainFrame()) {
                this.mWebViewSuc = false;
                PlayablePlugin playablePlugin = this.mPlayablePlugin;
                if (playablePlugin != null) {
                    playablePlugin.onWebReceivedHttpError(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
        public void onPlayableReceivedError(WebView webView, int i, String str, String str2) {
            this.mWebViewSuc = false;
            PlayablePlugin playablePlugin = this.mPlayablePlugin;
            if (playablePlugin != null) {
                playablePlugin.onWebReceivedError(i, str, str2);
            }
        }

        public PreloadWebViewModel(Activity activity, PlayableMeta playableMeta, boolean z, ActionProxy actionProxy, JsEventProxy jsEventProxy, PlayablePreloadListener playablePreloadListener, PlayablePlugin.SceneType sceneType) throws JSONException {
            this.isPreload = z;
            this.mContext = activity;
            Context applicationContext = activity.getApplicationContext();
            this.mApplicationContext = applicationContext;
            this.mSceneType = sceneType;
            this.mMaterialMeta = playableMeta;
            this.mUrl = playableMeta.getUrl();
            this.mActionProxy = actionProxy;
            this.mJsEventProxy = jsEventProxy;
            this.mPreloadListener = playablePreloadListener;
            if (this.mInnerWebView == null) {
                this.mInnerWebView = new WebView(applicationContext);
            }
            initView();
        }
    }

    public static PreloadManager getInstance() {
        return INSTANCE;
    }

    public PreloadManager() {
        resizeContainer(0);
    }

    public void setPreloadCount(int i) {
        this.PLAYABLE_LANDING_PRELOAD_COUNT_DEFAULT = i;
    }

    public IPreloadModel getModelFromLruCache(PlayableMeta playableMeta) {
        return this.mWebViewLruCache.snapshot().get(playableMeta.getUrl());
    }

    public synchronized void deleteOldWebView(Map<String, IPreloadModel> map) {
        Map<String, IPreloadModel> mapSnapshot = this.mWebViewLruCache.snapshot();
        for (Map.Entry<String, IPreloadModel> entry : map.entrySet()) {
            String key = entry.getKey();
            IPreloadModel value = entry.getValue();
            if (!mapSnapshot.containsKey(key) && value != null) {
                value.destroyModel();
            }
        }
    }

    public IPreloadModel getPreloadCustomer(IPreloadModel iPreloadModel) {
        IPreloadModel modelFromLruCache = getModelFromLruCache(iPreloadModel.getPlayableMeta());
        int i = this.PLAYABLE_LANDING_PRELOAD_COUNT_DEFAULT;
        if (modelFromLruCache != null && i >= 0) {
            try {
                if (modelFromLruCache.getWebView().getParent() == null) {
                    return modelFromLruCache;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PreloadManager", "getPreloadCustomer", "java/lang/Exception", ProfileManager.VERSION);
                return iPreloadModel;
            }
        }
        return iPreloadModel;
    }

    public IPreloadModel getPreloadSimpleModel(IPreloadModel iPreloadModel) {
        IPreloadModel modelFromLruCache = getModelFromLruCache(iPreloadModel.getPlayableMeta());
        int i = this.PLAYABLE_LANDING_PRELOAD_COUNT_DEFAULT;
        if (modelFromLruCache != null && i >= 0) {
            try {
                if (modelFromLruCache.getWebView().getParent() == null) {
                    return modelFromLruCache;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PreloadManager", "getPreloadSimpleModel", "java/lang/Exception", ProfileManager.VERSION);
                return iPreloadModel;
            }
        }
        return iPreloadModel;
    }

    public void preloadCustomer(final IPreloadModel iPreloadModel) {
        int i = this.PLAYABLE_LANDING_PRELOAD_COUNT_DEFAULT;
        getInstance().resizeContainer(i);
        if (i <= 0 || getModelFromLruCache(iPreloadModel.getPlayableMeta()) != null) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PreloadManager_preloadCustomer");
        transmitHandler.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.playable.PreloadManager.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                iPreloadModel.preloadStart();
                Map<String, IPreloadModel> mapSnapshot = PreloadManager.this.mWebViewLruCache.snapshot();
                PreloadManager.this.mWebViewLruCache.put(iPreloadModel.getPlayableMeta().getUrl(), iPreloadModel);
                PreloadManager.this.deleteOldWebView(mapSnapshot);
            }
        });
    }

    public void preloadSimple(final IPreloadModel iPreloadModel) {
        int i = this.PLAYABLE_LANDING_PRELOAD_COUNT_DEFAULT;
        getInstance().resizeContainer(i);
        if (i <= 0 || getModelFromLruCache(iPreloadModel.getPlayableMeta()) != null) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PreloadManager_preloadSimple");
        transmitHandler.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.playable.PreloadManager.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                iPreloadModel.preloadStart();
                Map<String, IPreloadModel> mapSnapshot = PreloadManager.this.mWebViewLruCache.snapshot();
                PreloadManager.this.mWebViewLruCache.put(iPreloadModel.getPlayableMeta().getUrl(), iPreloadModel);
                PreloadManager.this.deleteOldWebView(mapSnapshot);
            }
        });
    }

    public void resizeContainer(int i) {
        final Map<String, IPreloadModel> mapSnapshot = this.mWebViewLruCache.snapshot();
        if (i <= 0) {
            this.mWebViewLruCache.evictAll();
        } else {
            this.mWebViewLruCache.resize(i);
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PreloadManager_resizeContainer");
        transmitHandler.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.playable.PreloadManager.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                PreloadManager.this.deleteOldWebView(mapSnapshot);
            }
        });
    }

    public IPreloadModel getPreloadModel(Activity activity, PlayableMeta playableMeta, ActionProxy actionProxy, JsEventProxy jsEventProxy, PlayablePreloadListener playablePreloadListener, PlayablePlugin.SceneType sceneType) {
        IPreloadModel modelFromLruCache = getModelFromLruCache(playableMeta);
        int i = this.PLAYABLE_LANDING_PRELOAD_COUNT_DEFAULT;
        if (modelFromLruCache != null && i >= 0) {
            try {
                if (modelFromLruCache.getWebView().getParent() != null) {
                    return new PreloadWebViewModel(activity, playableMeta, false, actionProxy, jsEventProxy, playablePreloadListener, sceneType);
                }
                return modelFromLruCache;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.pla5.PreloadManager", "getPreloadModel", "java/lang/Exception", ProfileManager.VERSION);
                return new PreloadWebViewModel(activity, playableMeta, false, actionProxy, jsEventProxy, playablePreloadListener, sceneType);
            }
        }
        return new PreloadWebViewModel(activity, playableMeta, false, actionProxy, jsEventProxy, playablePreloadListener, sceneType);
    }

    public void preload(final Activity activity, final PlayableMeta playableMeta, final ActionProxy actionProxy, final JsEventProxy jsEventProxy, final PlayablePreloadListener playablePreloadListener, final PlayablePlugin.SceneType sceneType) {
        int i = this.PLAYABLE_LANDING_PRELOAD_COUNT_DEFAULT;
        getInstance().resizeContainer(i);
        if (i <= 0 || getModelFromLruCache(playableMeta) != null) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PreloadManager_preload");
        transmitHandler.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.playable.PreloadManager.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                PreloadWebViewModel preloadWebViewModel = PreloadManager.this.new PreloadWebViewModel(activity, playableMeta, true, actionProxy, jsEventProxy, playablePreloadListener, sceneType);
                Map<String, IPreloadModel> mapSnapshot = PreloadManager.this.mWebViewLruCache.snapshot();
                PreloadManager.this.mWebViewLruCache.put(playableMeta.getUrl(), preloadWebViewModel);
                PreloadManager.this.deleteOldWebView(mapSnapshot);
            }
        });
    }
}
