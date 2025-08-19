package com.bytedance.bdp.app.miniapp.se.permission;

import X.C1261510ip8;
import X.C1261570ipE;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.se.permission.PrivacyAgreementActivity;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.tt.miniapp.AppbrandConstant;
import com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity;
import com.tt.miniapp.util.NetUtil;
import com.tt.miniapp.view.ErrorView;
import com.tt.miniapp.view.LoadingView;
import com.tt.miniapp.view.webcore.webclient.BaseWebViewClient;
import com.tt.miniapp.view.webcore.webclient.WebRenderProcessGoneCallback;
import com.tt.miniapphost.util.UIUtils;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class PrivacyAgreementActivity extends TriggerMiniAppOnStopBaseActivity {
    public FrameLayout a;
    public WebView b;
    public LoadingView c;
    public ErrorView d;
    public WebSettings e;
    public String f;
    public boolean g;
    public BdpTitleBar h;

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity
    public final boolean isAutoSizeChangeAdapter() {
        return WindowAdapterUtil.isLargeScreenAndABOpen();
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.microapp_i_slide_in_no, UIUtils.getSlideOutAnimation());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        WebView webView = this.b;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
            webView = null;
        }
        webView.onPause();
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapphost.view.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        AuthorizationService authorizationService;
        AuthorizeManager authorizeManager;
        super.onDestroy();
        FrameLayout frameLayout = this.a;
        WebView webView = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebViewContainer");
            frameLayout = null;
        }
        WebView webView2 = this.b;
        if (webView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
            webView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, webView2);
        WebView webView3 = this.b;
        if (webView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
        } else {
            webView = webView3;
        }
        webView.destroy();
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null && (authorizationService = (AuthorizationService) bdpAppContext.getService(AuthorizationService.class)) != null && (authorizeManager = authorizationService.getAuthorizeManager()) != null) {
            authorizeManager.removeInjectActivity(this);
        }
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        WebView webView = this.b;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
            webView = null;
        }
        webView.onResume();
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null) {
            ((AuthorizationService) bdpAppContext.getService(AuthorizationService.class)).getAuthorizeManager().setMInjectActivity(this);
        }
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.per.PrivacyAgreementActivity", "com_bytedance_bdp_app_miniapp_se_permission_PrivacyAgreementActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.ap.m.se.per.PrivacyAgreementActivity", "com_bytedance_bdp_app_miniapp_se_permission_PrivacyAgreementActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void startLoading() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_PrivacyAgreementActivity", "start loading");
        }
        WebView webView = this.b;
        LoadingView loadingView = null;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
            webView = null;
        }
        webView.setVisibility(4);
        ErrorView errorView = this.d;
        if (errorView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mErrorView");
            errorView = null;
        }
        errorView.setVisibility(4);
        this.g = false;
        LoadingView loadingView2 = this.c;
        if (loadingView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
            loadingView2 = null;
        }
        loadingView2.setVisibility(0);
        LoadingView loadingView3 = this.c;
        if (loadingView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
        } else {
            loadingView = loadingView3;
        }
        loadingView.startLoading();
    }

    public final void init() throws JSONException {
        int dimension;
        View viewFindViewById = findViewById(R.id.q10);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        this.a = (FrameLayout) viewFindViewById;
        ErrorView errorView = null;
        if (!getIntent().getBooleanExtra("key_show_title_bar", false)) {
            dimension = 0;
        } else {
            BdpTitleBar.Companion companion = BdpTitleBar.Companion;
            ALambdaS895S0100000_11 aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(this, 17);
            companion.getClass();
            BdpTitleBar bdpTitleBarLIZ = BdpTitleBar.Companion.LIZ(this, true, aLambdaS895S0100000_11);
            bdpTitleBarLIZ.getDrawableStyle().setBackIconDrawable(ResUtils.getDrawable(R.drawable.__res_0x7f0809b9));
            bdpTitleBarLIZ.setLeftViewState(BdpTitleBar.LeftViewState.BACK);
            bdpTitleBarLIZ.setTitleBarBackGroundColor(-1);
            bdpTitleBarLIZ.setCapsuleContainerVisibility(false);
            bdpTitleBarLIZ.setFeedbackIconVisibility(false);
            bdpTitleBarLIZ.LJII(false);
            this.h = bdpTitleBarLIZ;
            FrameLayout frameLayout = this.a;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWebViewContainer");
                frameLayout = null;
            }
            frameLayout.addView(this.h, 0, new ViewGroup.LayoutParams(-1, -2));
            dimension = (int) getResources().getDimension(R.dimen.__res_0x7f0707c5);
        }
        this.b = new WebView(this);
        FrameLayout frameLayout2 = this.a;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebViewContainer");
            frameLayout2 = null;
        }
        WebView webView = this.b;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
            webView = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        marginLayoutParams.topMargin = dimension;
        frameLayout2.addView(webView, 0, marginLayoutParams);
        this.c = new LoadingView(this);
        FrameLayout frameLayout3 = this.a;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebViewContainer");
            frameLayout3 = null;
        }
        LoadingView loadingView = this.c;
        if (loadingView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
            loadingView = null;
        }
        frameLayout3.addView(loadingView, 1, new ViewGroup.LayoutParams(-1, -1));
        this.d = new ErrorView(this);
        FrameLayout frameLayout4 = this.a;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebViewContainer");
            frameLayout4 = null;
        }
        ErrorView errorView2 = this.d;
        if (errorView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mErrorView");
            errorView2 = null;
        }
        frameLayout4.addView(errorView2, 2, new ViewGroup.LayoutParams(-1, -1));
        WebView webView2 = this.b;
        if (webView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
            webView2 = null;
        }
        BaseWebViewClient baseWebViewClient = new BaseWebViewClient() { // from class: X.0JS0
            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView3, String str) {
                String title;
                if (C0WN4.LIZIZ(webView3, HostLancetType.WebViewClientLancet)) {
                    super.onPageFinished(webView3, str);
                } else {
                    WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView3).loadNewUrl(str);
                    super.onPageFinished(webView3, str);
                }
                BdpTitleBar bdpTitleBar = this.LIZ.h;
                if (bdpTitleBar != null && webView3 != null && (title = webView3.getTitle()) != null) {
                    bdpTitleBar.setTitle(title, false);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(error, "error");
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error:");
                    sb.append(error);
                    BdpLogger.d("tma_PrivacyAgreementActivity_onReceivedSslError", StringBuilderCache.release(sb));
                }
                PrivacyAgreementActivity privacyAgreementActivity = this.LIZ;
                String url = error.getUrl();
                Intrinsics.checkNotNullExpressionValue(url, "error.url");
                privacyAgreementActivity.handleNetError(url);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
                if (request.isForMainFrame()) {
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("request:");
                        sb.append(request);
                        sb.append(", errResponse:");
                        sb.append(errorResponse);
                        BdpLogger.d("tma_PrivacyAgreementActivity_onReceivedHttpError", StringBuilderCache.release(sb));
                    }
                    PrivacyAgreementActivity privacyAgreementActivity = this.LIZ;
                    String string = request.getUrl().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
                    privacyAgreementActivity.handleNetError(string);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(error, "error");
                if (request.isForMainFrame()) {
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("request:");
                        sb.append(request);
                        sb.append(", error:");
                        sb.append(error);
                        BdpLogger.d("tma_PrivacyAgreementActivity_onReceivedError", StringBuilderCache.release(sb));
                    }
                    PrivacyAgreementActivity privacyAgreementActivity = this.LIZ;
                    String string = request.getUrl().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
                    privacyAgreementActivity.handleNetError(string);
                }
            }

            @Override // android.webkit.WebViewClient
            @Deprecated(message = "Deprecated in Java")
            public final void onReceivedError(WebView view, int i, String description, String failingUrl) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("errorCode:");
                    sb.append(i);
                    sb.append(", description:");
                    sb.append(description);
                    sb.append(", failingUrl:");
                    sb.append(failingUrl);
                    BdpLogger.d("tma_PrivacyAgreementActivity_onReceivedError", StringBuilderCache.release(sb));
                }
                this.LIZ.handleNetError(failingUrl);
            }
        };
        baseWebViewClient.setWebRenderProcessGoneCallback(new WebRenderProcessGoneCallback() { // from class: X.0J98
            @Override // com.tt.miniapp.view.webcore.webclient.WebRenderProcessGoneCallback
            public final void processGone(WebView webView3, boolean z) {
                LaunchScheduler launchScheduler;
                BdpAppContext bdpAppContext = this.LIZ.mAppContext;
                if (bdpAppContext != null && (launchScheduler = (LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)) != null) {
                    launchScheduler.onRenderProcessGone(Boolean.valueOf(z));
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView2, baseWebViewClient);
        WebView webView3 = this.b;
        if (webView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
            webView3 = null;
        }
        webView3.setWebChromeClient(new WebChromeClient() { // from class: X.0J95
            @Override // android.webkit.WebChromeClient
            public final void onProgressChanged(WebView view, int i) {
                Intrinsics.checkNotNullParameter(view, "view");
                super.onProgressChanged(view, i);
                if (i == 0) {
                    this.LIZ.startLoading();
                    return;
                }
                if (i != 100) {
                    return;
                }
                PrivacyAgreementActivity privacyAgreementActivity = this.LIZ;
                if (privacyAgreementActivity.g) {
                    return;
                }
                privacyAgreementActivity.getClass();
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_PrivacyAgreementActivity", "show webview content");
                }
                ErrorView errorView3 = privacyAgreementActivity.d;
                WebView webView4 = null;
                if (errorView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mErrorView");
                    errorView3 = null;
                }
                errorView3.setVisibility(4);
                LoadingView loadingView2 = privacyAgreementActivity.c;
                if (loadingView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
                    loadingView2 = null;
                }
                loadingView2.setVisibility(4);
                LoadingView loadingView3 = privacyAgreementActivity.c;
                if (loadingView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
                    loadingView3 = null;
                }
                loadingView3.stopLoading();
                WebView webView5 = privacyAgreementActivity.b;
                if (webView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWebView");
                } else {
                    webView4 = webView5;
                }
                webView4.setVisibility(0);
            }
        });
        WebView webView4 = this.b;
        if (webView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
            webView4 = null;
        }
        WebSettings settings = webView4.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "mWebView.settings");
        this.e = settings;
        settings.setJavaScriptEnabled(true);
        WebSettings webSettings = this.e;
        if (webSettings == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebSettings");
            webSettings = null;
        }
        webSettings.setTextZoom(100);
        WebSettings webSettings2 = this.e;
        if (webSettings2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebSettings");
            webSettings2 = null;
        }
        webSettings2.setUseWideViewPort(true);
        WebSettings webSettings3 = this.e;
        if (webSettings3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebSettings");
            webSettings3 = null;
        }
        webSettings3.setLoadWithOverviewMode(true);
        WebSettings webSettings4 = this.e;
        if (webSettings4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebSettings");
            webSettings4 = null;
        }
        webSettings4.setCacheMode(2);
        WebSettings webSettings5 = this.e;
        if (webSettings5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebSettings");
            webSettings5 = null;
        }
        webSettings5.setDefaultTextEncodingName("utf-8");
        WebView webView5 = this.b;
        if (webView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
            webView5 = null;
        }
        webView5.addJavascriptInterface(new Object() { // from class: X.0J96
            @JavascriptInterface
            public final void invoke(String str, String str2, String str3) {
                if (str != null) {
                    PrivacyAgreementActivity privacyAgreementActivity = this.LIZ;
                    if (Intrinsics.areEqual(str, "closeFeedBackPage")) {
                        privacyAgreementActivity.finish();
                    } else {
                        if (!DebugUtil.DEBUGLOG) {
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("invoke unsupported event:");
                        sb.append(str);
                        BdpLogger.d("tma_PrivacyAgreementActivity", StringBuilderCache.release(sb));
                    }
                }
            }
        }, "ttJSCore");
        ErrorView errorView3 = this.d;
        if (errorView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mErrorView");
        } else {
            errorView = errorView3;
        }
        errorView.setOnRetrySpanClickListener(new ErrorView.OnRetrySpanClickListener() { // from class: X.0J99
            @Override // com.tt.miniapp.view.ErrorView.OnRetrySpanClickListener
            public final void onClick() {
                this.LIZ.startLoading();
                WebView webView6 = this.LIZ.b;
                if (webView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWebView");
                    webView6 = null;
                }
                webView6.reload();
            }
        });
        startLoading();
    }

    public final void handleNetError(String str) {
        String str2 = this.f;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUrl");
            str2 = null;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null)) {
            if (!NetUtil.isNetworkAvailable(this)) {
                showErrorView(0);
            } else {
                showErrorView(1);
            }
        }
    }

    public final void showErrorView(int i) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_PrivacyAgreementActivity", "show error view");
        }
        WebView webView = this.b;
        ErrorView errorView = null;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
            webView = null;
        }
        webView.setVisibility(4);
        LoadingView loadingView = this.c;
        if (loadingView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
            loadingView = null;
        }
        loadingView.setVisibility(4);
        LoadingView loadingView2 = this.c;
        if (loadingView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
            loadingView2 = null;
        }
        loadingView2.stopLoading();
        ErrorView errorView2 = this.d;
        if (errorView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mErrorView");
            errorView2 = null;
        }
        errorView2.setErrorCode(i);
        ErrorView errorView3 = this.d;
        if (errorView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mErrorView");
        } else {
            errorView = errorView3;
        }
        errorView.setVisibility(0);
        this.g = true;
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        String appId;
        IAppInfo appInfo;
        String name = PrivacyAgreementActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d24c0);
        overridePendingTransition(UIUtils.getSlideInAnimation(), R.anim.microapp_i_stay_out);
        String stringExtra = getIntent().getStringExtra("key_url");
        String str = null;
        if (stringExtra == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AppbrandConstant.OpenApi.getInst().getPrivacyProtocolPage());
            BdpAppContext bdpAppContext = this.mAppContext;
            if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null) {
                appId = appInfo.getAppId();
            } else {
                appId = null;
            }
            sb.append(appId);
            stringExtra = StringBuilderCache.release(sb);
            if (stringExtra == null) {
                stringExtra = "";
            }
        }
        this.f = stringExtra;
        init();
        WebView webView = this.b;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
            webView = null;
        }
        String str2 = this.f;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUrl");
        } else {
            str = str2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PrivacyAgreementActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
