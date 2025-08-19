package com.bytedance.sdk.openadsdk.playable.model;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.playable.PlayablePlugin;
import com.bytedance.sdk.openadsdk.playable.PlayablePreloadListener;
import com.bytedance.sdk.openadsdk.playable.PreloadManager;
import com.bytedance.sdk.openadsdk.playable.callback.ExtraActivityResult;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class PreloadSimpleModel implements PreloadManager.IPreloadModel {
    public boolean isPreload;
    public Context mApplicationContext;
    public Activity mContext;
    public PlayableMeta mMaterialMeta;
    public WebView mOutSideWebView;
    public PreloadManager.IPlayableBindController mPlayableBindController;
    public PlayablePreloadListener mPreloadListener;
    public PreloadManager.WEB_VIEW_STATUS mStatus;
    public String mUrl;
    public boolean mWebViewSuc = true;
    public ViewGroup viewGroup;

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public PlayablePlugin getPlayablePlugin() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public void reportResRequest(String str) {
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public void reportResRequestHitLocal(String str) {
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public void setExtraActivityResult(ExtraActivityResult extraActivityResult) {
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public PlayableMeta getPlayableMeta() {
        return this.mMaterialMeta;
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public WebView getWebView() {
        return this.mOutSideWebView;
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public boolean isPreload() {
        return this.isPreload;
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public void onPause() {
        WebView webView = this.mOutSideWebView;
        if (webView != null) {
            webView.onPause();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public void onResume() {
        WebView webView = this.mOutSideWebView;
        if (webView != null) {
            webView.onResume();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public PreloadManager.WEB_VIEW_STATUS getStatus() {
        if (!this.mWebViewSuc) {
            return PreloadManager.WEB_VIEW_STATUS.STATUS_ERROR;
        }
        return this.mStatus;
    }

    private void initView() {
        PlayablePreloadListener playablePreloadListener = this.mPreloadListener;
        if (playablePreloadListener != null) {
            playablePreloadListener.onBindJsBridge(this.mOutSideWebView, null);
        }
        preloadStart();
        startUrl();
    }

    private void resetStatus() {
        if (this.mOutSideWebView == null) {
            return;
        }
        this.mWebViewSuc = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.mOutSideWebView, this.mMaterialMeta.getUrl());
        this.mStatus = PreloadManager.WEB_VIEW_STATUS.STATUS_LOADING;
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public void destroyModel() throws JSONException {
        if (this.mOutSideWebView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.mOutSideWebView, "about:blank");
            this.mOutSideWebView.setWebChromeClient(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(this.mOutSideWebView, null);
            this.mOutSideWebView.destroy();
        }
        this.mOutSideWebView = null;
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public void startUrl() {
        if (this.mOutSideWebView == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.mOutSideWebView, this.mUrl);
        this.mStatus = PreloadManager.WEB_VIEW_STATUS.STATUS_LOADING;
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

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public void preloadStart() {
        if (!this.isPreload || this.mOutSideWebView == null) {
            return;
        }
        try {
            this.viewGroup = (ViewGroup) this.mContext.findViewById(R.id.content);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.pla5.mo.PreloadSimpleModel", "preloadStart", "java/lang/Throwable", ProfileManager.VERSION);
        }
        ViewGroup viewGroup = this.viewGroup;
        if (viewGroup != null && (viewGroup instanceof ViewGroup)) {
            this.mOutSideWebView.setVisibility(4);
            this.viewGroup.addView(this.mOutSideWebView);
        }
        startUrl();
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public void bindController(PreloadManager.IPlayableBindController iPlayableBindController) {
        WebView webView = this.mOutSideWebView;
        if (webView == null) {
            return;
        }
        this.mPlayableBindController = iPlayableBindController;
        iPlayableBindController.onBind(webView);
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public void onPlayablePageFinished(WebView webView, String str) {
        PreloadManager.IPlayableBindController iPlayableBindController;
        this.mStatus = PreloadManager.WEB_VIEW_STATUS.STATUS_FINISH;
        if (this.isPreload && this.mOutSideWebView.getParent() != null && this.mOutSideWebView.getParent() == this.viewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.mOutSideWebView.getParent(), this.mOutSideWebView);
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
        }
    }

    @Override // com.bytedance.sdk.openadsdk.playable.PreloadManager.IPreloadModel
    public void onPlayableReceivedError(WebView webView, int i, String str, String str2) {
        this.mWebViewSuc = false;
    }

    public void initSimpleModel(Activity activity, PlayableMeta playableMeta, boolean z, WebView webView, PlayablePreloadListener playablePreloadListener) {
        this.mContext = activity;
        this.mApplicationContext = activity.getApplicationContext();
        this.mMaterialMeta = playableMeta;
        this.mUrl = playableMeta.getUrl();
        this.isPreload = z;
        this.mPreloadListener = playablePreloadListener;
        this.mStatus = PreloadManager.WEB_VIEW_STATUS.STATUS_NEW;
        this.mOutSideWebView = webView;
        initView();
    }
}
