package com.bytedance.sdk.openadsdk.playable.model;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.playable.ActionProxy;
import com.bytedance.sdk.openadsdk.playable.JsEventProxy;
import com.bytedance.sdk.openadsdk.playable.NetType;
import com.bytedance.sdk.openadsdk.playable.PlayableHub;
import com.bytedance.sdk.openadsdk.playable.PlayablePlugin;
import com.bytedance.sdk.openadsdk.playable.PlayablePreloadListener;
import com.bytedance.sdk.openadsdk.playable.PreloadManager;
import com.bytedance.sdk.openadsdk.playable.callback.ExtraActivityResult;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class PreloadCustomerPlayableModel implements PreloadManager.IPreloadModel {
    public ExtraActivityResult activityResult;
    public boolean isPreload;
    public ActionProxy mActionProxy;
    public Context mApplicationContext;
    public Activity mContext;
    public WebView mCustomerWebView;
    public JsEventProxy mJsEventProxy;
    public PlayableMeta mMaterialMeta;
    public PreloadManager.IPlayableBindController mPlayableBindController;
    public PlayablePlugin mPlayablePlugin;
    public PlayablePreloadListener mPreloadListener;
    public PlayablePlugin.SceneType mSceneType;
    public PreloadManager.WEB_VIEW_STATUS mStatus;
    public String mUrl;
    public boolean mWebViewSuc = true;
    public ViewGroup viewGroup;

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
        return this.mCustomerWebView;
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public boolean isPreload() {
        return this.isPreload;
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public void destroyModel() {
        PlayablePlugin playablePlugin = this.mPlayablePlugin;
        if (playablePlugin != null) {
            playablePlugin.clear();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public PreloadManager.WEB_VIEW_STATUS getStatus() {
        if (!this.mWebViewSuc) {
            return PreloadManager.WEB_VIEW_STATUS.STATUS_ERROR;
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
        if (this.mCustomerWebView == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.mCustomerWebView, this.mUrl);
        PlayablePlugin playablePlugin = this.mPlayablePlugin;
        if (playablePlugin != null) {
            playablePlugin.reportUrlLoadStart(this.mUrl);
        }
        this.mStatus = PreloadManager.WEB_VIEW_STATUS.STATUS_LOADING;
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public void unbindController() {
        this.mPlayableBindController.onUnBind();
        if (this.isPreload) {
            resetStatus();
        } else {
            destroyModel();
        }
    }

    private void resetStatus() {
        if (this.mCustomerWebView == null) {
            return;
        }
        this.mWebViewSuc = true;
        PlayablePlugin playablePlugin = this.mPlayablePlugin;
        if (playablePlugin != null) {
            playablePlugin.resetAll();
            this.mPlayablePlugin.setUrl(this.mUrl);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.mCustomerWebView, this.mMaterialMeta.getUrl());
        PlayablePlugin playablePlugin2 = this.mPlayablePlugin;
        if (playablePlugin2 != null) {
            playablePlugin2.reportUrlLoadStart(this.mUrl);
        }
        this.mStatus = PreloadManager.WEB_VIEW_STATUS.STATUS_LOADING;
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public void preloadStart() {
        if (!this.isPreload || this.mCustomerWebView == null) {
            return;
        }
        try {
            this.viewGroup = (ViewGroup) this.mContext.findViewById(R.id.content);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.mo.PreloadCustomerPlayableModel", "preloadStart", "java/lang/Throwable", ProfileManager.VERSION);
        }
        ViewGroup viewGroup = this.viewGroup;
        if (viewGroup != null && (viewGroup instanceof ViewGroup)) {
            this.mCustomerWebView.setVisibility(4);
            this.viewGroup.addView(this.mCustomerWebView);
        }
        startUrl();
    }

    private void initPlayablePlugin() throws JSONException {
        if (this.mPlayablePlugin != null) {
            return;
        }
        ActionProxy actionProxy = new ActionProxy() { // from class: com.bytedance.sdk.openadsdk.playable.model.PreloadCustomerPlayableModel.1
            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public NetType getNetType() {
                ActionProxy actionProxy2 = PreloadCustomerPlayableModel.this.mActionProxy;
                if (actionProxy2 != null) {
                    return actionProxy2.getNetType();
                }
                return super.getNetType();
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public void onSendReward() {
                ActionProxy actionProxy2 = PreloadCustomerPlayableModel.this.mActionProxy;
                if (actionProxy2 != null) {
                    actionProxy2.onSendReward();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public void onDownloadApp(JSONObject jSONObject) {
                ActionProxy actionProxy2 = PreloadCustomerPlayableModel.this.mActionProxy;
                if (actionProxy2 != null) {
                    actionProxy2.onDownloadApp(jSONObject);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public void onPreventTouchEvent(boolean z) {
                ActionProxy actionProxy2 = PreloadCustomerPlayableModel.this.mActionProxy;
                if (actionProxy2 != null) {
                    actionProxy2.onPreventTouchEvent(z);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public void onReportEventV1(JSONObject jSONObject) {
                ActionProxy actionProxy2 = PreloadCustomerPlayableModel.this.mActionProxy;
                if (actionProxy2 != null) {
                    actionProxy2.onReportEventV1(jSONObject);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public void onSubscribeApp(JSONObject jSONObject) {
                ActionProxy actionProxy2 = PreloadCustomerPlayableModel.this.mActionProxy;
                if (actionProxy2 != null) {
                    actionProxy2.onSubscribeApp(jSONObject);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public void onUserClose(JSONObject jSONObject) {
                ActionProxy actionProxy2 = PreloadCustomerPlayableModel.this.mActionProxy;
                if (actionProxy2 != null) {
                    actionProxy2.onUserClose(jSONObject);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public void onUserOpenAdLandPageLinks(JSONObject jSONObject) {
                ActionProxy actionProxy2 = PreloadCustomerPlayableModel.this.mActionProxy;
                if (actionProxy2 != null) {
                    actionProxy2.onUserOpenAdLandPageLinks(jSONObject);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public void onUserReportAd(JSONObject jSONObject) {
                ActionProxy actionProxy2 = PreloadCustomerPlayableModel.this.mActionProxy;
                if (actionProxy2 != null) {
                    actionProxy2.onUserReportAd(jSONObject);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public boolean onDownloadMedia(JSONObject jSONObject) {
                PreloadCustomerPlayableModel preloadCustomerPlayableModel = PreloadCustomerPlayableModel.this;
                ExtraActivityResult extraActivityResult = preloadCustomerPlayableModel.activityResult;
                if (extraActivityResult != null) {
                    return extraActivityResult.onDownloadMedia(jSONObject);
                }
                ActionProxy actionProxy2 = preloadCustomerPlayableModel.mActionProxy;
                if (actionProxy2 != null) {
                    return actionProxy2.onDownloadMedia(jSONObject);
                }
                return super.onDownloadMedia(jSONObject);
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public void onOpenCamera(Intent intent) {
                PreloadCustomerPlayableModel preloadCustomerPlayableModel = PreloadCustomerPlayableModel.this;
                ExtraActivityResult extraActivityResult = preloadCustomerPlayableModel.activityResult;
                if (extraActivityResult != null) {
                    extraActivityResult.onOpenCamera(intent);
                    return;
                }
                ActionProxy actionProxy2 = preloadCustomerPlayableModel.mActionProxy;
                if (actionProxy2 == null) {
                    return;
                }
                actionProxy2.onOpenCamera(intent);
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public void onPickPhoto(Intent intent) {
                PreloadCustomerPlayableModel preloadCustomerPlayableModel = PreloadCustomerPlayableModel.this;
                ExtraActivityResult extraActivityResult = preloadCustomerPlayableModel.activityResult;
                if (extraActivityResult != null) {
                    extraActivityResult.onPickPhoto(intent);
                    return;
                }
                ActionProxy actionProxy2 = preloadCustomerPlayableModel.mActionProxy;
                if (actionProxy2 == null) {
                    return;
                }
                actionProxy2.onPickPhoto(intent);
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public void onReportEvent(String str, JSONObject jSONObject) {
                ActionProxy actionProxy2 = PreloadCustomerPlayableModel.this.mActionProxy;
                if (actionProxy2 != null) {
                    actionProxy2.onReportEvent(str, jSONObject);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public void onPlayableLoadFaild(int i, String str) {
                PreloadCustomerPlayableModel preloadCustomerPlayableModel = PreloadCustomerPlayableModel.this;
                preloadCustomerPlayableModel.mWebViewSuc = false;
                ActionProxy actionProxy2 = preloadCustomerPlayableModel.mActionProxy;
                if (actionProxy2 != null) {
                    actionProxy2.onPlayableLoadFaild(i, str);
                }
                PreloadManager.IPlayableBindController iPlayableBindController = PreloadCustomerPlayableModel.this.mPlayableBindController;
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
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.mo.PreloadCustomerPlayableModel", "initPlayablePlugin", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        PlayablePlugin playablePluginCreateWith = PlayablePlugin.createWith(this.mApplicationContext, this.mCustomerWebView, this.mJsEventProxy, actionProxy, this.mSceneType);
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
        }
        PlayablePreloadListener playablePreloadListener = this.mPreloadListener;
        if (playablePreloadListener != null) {
            playablePreloadListener.onBindJsBridge(this.mCustomerWebView, this.mPlayablePlugin);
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
    public void bindController(PreloadManager.IPlayableBindController iPlayableBindController) {
        WebView webView = this.mCustomerWebView;
        if (webView == null) {
            return;
        }
        this.mPlayableBindController = iPlayableBindController;
        iPlayableBindController.onBind(webView);
    }

    public void sendMuteEvent(boolean z) {
        if (getStatus() == PreloadManager.WEB_VIEW_STATUS.STATUS_ERROR) {
            z = true;
        }
        PlayablePlugin playablePlugin = this.mPlayablePlugin;
        if (playablePlugin != null) {
            playablePlugin.setIsMute(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public void onPlayablePageFinished(WebView webView, String str) {
        PreloadManager.IPlayableBindController iPlayableBindController;
        this.mStatus = PreloadManager.WEB_VIEW_STATUS.STATUS_FINISH;
        PlayablePlugin playablePlugin = this.mPlayablePlugin;
        if (playablePlugin != null) {
            playablePlugin.reportUrlLoadFinish(str);
        }
        if (this.isPreload && this.mCustomerWebView.getParent() != null && this.mCustomerWebView.getParent() == this.viewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.mCustomerWebView.getParent(), this.mCustomerWebView);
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

    public void initModel(Activity activity, PlayableMeta playableMeta, boolean z, WebView webView, ActionProxy actionProxy, JsEventProxy jsEventProxy, PlayablePreloadListener playablePreloadListener, PlayablePlugin.SceneType sceneType) throws JSONException {
        this.isPreload = z;
        this.mStatus = PreloadManager.WEB_VIEW_STATUS.STATUS_NEW;
        this.mContext = activity;
        this.mApplicationContext = activity.getApplicationContext();
        this.mSceneType = sceneType;
        this.mCustomerWebView = webView;
        this.mMaterialMeta = playableMeta;
        this.mUrl = playableMeta.getUrl();
        this.mActionProxy = actionProxy;
        this.mJsEventProxy = jsEventProxy;
        this.mPreloadListener = playablePreloadListener;
        initPlayablePlugin();
    }
}
