package com.ss.android.ugc.aweme.miniapp.webviewpage;

import X.C0WN4;
import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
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
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.miniapp.webviewpage.independent.jsbridge.FeedBackJsBridge;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.tt.miniapp.AppbrandConstant;
import com.tt.miniapp.component.nativeview.webview.WebviewSafeUtil;
import com.tt.miniapp.util.ChannelUtil;
import com.tt.miniapp.util.NetUtil;
import com.tt.miniapp.view.ErrorView;
import com.tt.miniapp.view.LoadingView;
import com.tt.miniapp.view.swipeback.SwipeBackActivity;
import com.tt.miniapp.view.webcore.webclient.BaseWebViewClient;
import com.tt.miniapphost.util.UIUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class MiniAppIsoWebViewActivity extends SwipeBackActivity {
    public WebView a;
    public FrameLayout b;
    public ErrorView c;
    public LoadingView d;
    public String e;
    public String f;
    public WebSettings g;
    public String h;
    public boolean i;

    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.microapp_i_slide_in_no, UIUtils.getSlideOutAnimation());
    }

    public MiniAppIsoWebViewActivity() {
        String strEmpty = CharacterUtils.empty();
        Intrinsics.checkNotNullExpressionValue(strEmpty, "empty(...)");
        this.e = strEmpty;
        String strEmpty2 = CharacterUtils.empty();
        Intrinsics.checkNotNullExpressionValue(strEmpty2, "empty(...)");
        this.f = strEmpty2;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        WebSettings webSettings = this.g;
        if (webSettings != null) {
            webSettings.setJavaScriptEnabled(false);
        }
        WebView webView = this.a;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
            webView = null;
        }
        webView.onPause();
    }

    @Override // com.tt.miniapphost.view.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (getSupportFragmentManager().getBackStackEntryCount() == 1) {
            finish();
            return;
        }
        WebView webView = this.a;
        WebView webView2 = null;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
            webView = null;
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(webView)) {
            WebView webView3 = this.a;
            if (webView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWebView");
            } else {
                webView2 = webView3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(webView2);
            return;
        }
        if (getSupportFragmentManager().popBackStackImmediate()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        FrameLayout frameLayout = this.b;
        WebView webView = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebViewContainer");
            frameLayout = null;
        }
        WebView webView2 = this.a;
        if (webView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
            webView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, webView2);
        WebView webView3 = this.a;
        if (webView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
        } else {
            webView = webView3;
        }
        webView.destroy();
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        WebSettings webSettings = this.g;
        if (webSettings != null) {
            webSettings.setJavaScriptEnabled(true);
        }
        WebView webView = this.a;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
            webView = null;
        }
        webView.onResume();
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.web5.min107", "com_ss_android_ugc_aweme_miniapp_webviewpage_MiniAppIsoWebViewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.m.web5.min107", "com_ss_android_ugc_aweme_miniapp_webviewpage_MiniAppIsoWebViewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void startLoading() {
        WebView webView = this.a;
        LoadingView loadingView = null;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
            webView = null;
        }
        webView.setVisibility(4);
        ErrorView errorView = this.c;
        if (errorView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mErrorView");
            errorView = null;
        }
        errorView.setVisibility(4);
        this.i = false;
        LoadingView loadingView2 = this.d;
        if (loadingView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
            loadingView2 = null;
        }
        loadingView2.setVisibility(0);
        LoadingView loadingView3 = this.d;
        if (loadingView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
        } else {
            loadingView = loadingView3;
        }
        loadingView.startLoading();
    }

    public static String W3(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(", is null, ");
        sb.append("initData");
        sb.append("() failed.");
        return StringBuilderCache.release(sb);
    }

    public final void X3(String str) {
        String str2 = this.h;
        if (str2 != null && StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null)) {
            if (!NetUtil.isNetworkAvailable(this)) {
                showErrorView(0);
            } else {
                showErrorView(1);
            }
        }
    }

    public final void showErrorView(int i) {
        WebView webView = this.a;
        ErrorView errorView = null;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
            webView = null;
        }
        webView.setVisibility(4);
        LoadingView loadingView = this.d;
        if (loadingView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
            loadingView = null;
        }
        loadingView.setVisibility(4);
        LoadingView loadingView2 = this.d;
        if (loadingView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
            loadingView2 = null;
        }
        loadingView2.stopLoading();
        ErrorView errorView2 = this.c;
        if (errorView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mErrorView");
            errorView2 = null;
        }
        errorView2.setErrorCode(i);
        ErrorView errorView3 = this.c;
        if (errorView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mErrorView");
        } else {
            errorView = errorView3;
        }
        errorView.setVisibility(0);
        this.i = true;
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        Uri data;
        Uri data2;
        Uri data3;
        FrameLayout frameLayout;
        boolean z;
        String name = MiniAppIsoWebViewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d011f);
        overridePendingTransition(UIUtils.getSlideInAnimation(), R.anim.microapp_i_stay_out);
        Intent intent = getIntent();
        String str = "";
        WebView webView = null;
        if (intent != null) {
            try {
                if (intent.getStringExtra(Constants.APP_ID) == null && ((data3 = intent.getData()) == null || data3.getQueryParameter(Constants.APP_ID) == null)) {
                    BdpLogger.i("MiniAppIsoWebViewActivity", W3("mAppID"));
                } else {
                    String stringExtra = intent.getStringExtra("bridge_type");
                    if (stringExtra == null && ((data2 = intent.getData()) == null || (stringExtra = data2.getQueryParameter("bridge_type")) == null)) {
                        BdpLogger.i("MiniAppIsoWebViewActivity", W3("mJsBridgeType"));
                    } else {
                        this.e = stringExtra;
                        String stringExtra2 = intent.getStringExtra("direct_url");
                        if (stringExtra2 == null && ((data = intent.getData()) == null || (stringExtra2 = data.getQueryParameter("direct_url")) == null)) {
                            stringExtra2 = "";
                        }
                        Uri.Builder builderBuildUpon = Uri.parse(stringExtra2).buildUpon();
                        String stringExtra3 = intent.getStringExtra("event_params");
                        if (stringExtra3 == null) {
                            Uri data4 = intent.getData();
                            if (data4 != null) {
                                stringExtra3 = data4.getQueryParameter("event_params");
                            } else {
                                stringExtra3 = null;
                            }
                        }
                        String string = builderBuildUpon.appendQueryParameter("event_params", stringExtra3).toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        this.f = string;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.web5.min107", "ind", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("MiniAppIsoWebViewActivity", e);
            }
        } else {
            BdpLogger.i("MiniAppIsoWebViewActivity", W3("intent"));
        }
        getWindow().setSoftInputMode(32);
        View viewFindViewById = findViewById(R.id.npf);
        if (viewFindViewById instanceof FrameLayout) {
            frameLayout = (FrameLayout) viewFindViewById;
        } else {
            frameLayout = null;
        }
        if (frameLayout != null) {
            this.b = frameLayout;
            this.a = new WebView(this);
            FrameLayout frameLayout2 = this.b;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWebViewContainer");
                frameLayout2 = null;
            }
            WebView webView2 = this.a;
            if (webView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWebView");
                webView2 = null;
            }
            frameLayout2.addView(webView2, 0, new ViewGroup.LayoutParams(-1, -1));
            this.d = new LoadingView(this);
            FrameLayout frameLayout3 = this.b;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWebViewContainer");
                frameLayout3 = null;
            }
            LoadingView loadingView = this.d;
            if (loadingView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
                loadingView = null;
            }
            frameLayout3.addView(loadingView, 1, new ViewGroup.LayoutParams(-1, -1));
            this.c = new ErrorView(this);
            FrameLayout frameLayout4 = this.b;
            if (frameLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWebViewContainer");
                frameLayout4 = null;
            }
            ErrorView errorView = this.c;
            if (errorView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mErrorView");
                errorView = null;
            }
            frameLayout4.addView(errorView, 2, new ViewGroup.LayoutParams(-1, -1));
            WebView webView3 = this.a;
            if (webView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWebView");
                webView3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView3, new BaseWebViewClient() { // from class: com.ss.android.ugc.aweme.miniapp.webviewpage.MiniAppIsoWebViewActivity$createWebViewClient$baseClient$1
                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideUrlLoading(WebView webView4, String str2) {
                    if (C0WN4.LIZIZ(webView4, HostLancetType.WebViewLancet)) {
                        return LIZJ(this, webView4, str2);
                    }
                    if (LIZJ(this, webView4, str2)) {
                        return true;
                    }
                    try {
                        return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView4, str2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.web5.MiniAppIsoWebViewActivity$createWebViewClient$baseClient$1", "com_ss_android_ugc_aweme_miniapp_webviewpage_MiniAppIsoWebViewActivity$createWebViewClient$baseClient$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                        return false;
                    }
                }

                public final boolean LIZ(WebView view, String url) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(url, "url");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("url: ");
                    sb.append(url);
                    BdpLogger.i("MiniAppIsoWebViewActivity", StringBuilderCache.release(sb));
                    if (!WebviewSafeUtil.INSTANCE.isHttpUrl(url) && !DebugUtil.debug()) {
                        this.LIZ.showErrorView(1);
                        return true;
                    }
                    this.LIZ.h = url;
                    return super.shouldOverrideUrlLoading(view, url);
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(handler, "handler");
                    Intrinsics.checkNotNullParameter(error, "error");
                    MiniAppIsoWebViewActivity miniAppIsoWebViewActivity = this.LIZ;
                    String url = error.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
                    miniAppIsoWebViewActivity.X3(url);
                }

                public static boolean LIZIZ(MiniAppIsoWebViewActivity$createWebViewClient$baseClient$1 miniAppIsoWebViewActivity$createWebViewClient$baseClient$1, WebView webView4, String str2) {
                    if (C0WN4.LIZIZ(webView4, HostLancetType.SecLinkLancet)) {
                        return miniAppIsoWebViewActivity$createWebViewClient$baseClient$1.LIZ(webView4, str2);
                    }
                    if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
                        System.nanoTime();
                        boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView4, str2);
                        System.nanoTime();
                        if (zShouldOverrideUrlLoading) {
                            return true;
                        }
                    }
                    return miniAppIsoWebViewActivity$createWebViewClient$baseClient$1.LIZ(webView4, str2);
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (request.isForMainFrame()) {
                        MiniAppIsoWebViewActivity miniAppIsoWebViewActivity = this.LIZ;
                        String string2 = request.getUrl().toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        miniAppIsoWebViewActivity.X3(string2);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
                    if (request.isForMainFrame()) {
                        MiniAppIsoWebViewActivity miniAppIsoWebViewActivity = this.LIZ;
                        String string2 = request.getUrl().toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        miniAppIsoWebViewActivity.X3(string2);
                    }
                }

                public static boolean LIZJ(MiniAppIsoWebViewActivity$createWebViewClient$baseClient$1 miniAppIsoWebViewActivity$createWebViewClient$baseClient$1, WebView webView4, String str2) {
                    if (C0WN4.LIZIZ(webView4, HostLancetType.MultiPlatformLancet)) {
                        return LIZIZ(miniAppIsoWebViewActivity$createWebViewClient$baseClient$1, webView4, str2);
                    }
                    boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView4, str2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(miniAppIsoWebViewActivity$createWebViewClient$baseClient$1.getClass().getCanonicalName());
                    sb.append("@");
                    sb.append(miniAppIsoWebViewActivity$createWebViewClient$baseClient$1.hashCode());
                    StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                    sb2.append(!zShouldOverrideUrlLoading);
                    sb2.append(" url: ");
                    sb2.append(str2);
                    StringBuilderCache.release(sb2);
                    if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView4, str2)) {
                        return true;
                    }
                    return LIZIZ(miniAppIsoWebViewActivity$createWebViewClient$baseClient$1, webView4, str2);
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView view, int i, String description, String failingUrl) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(description, "description");
                    Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
                    this.LIZ.X3(failingUrl);
                }
            });
            WebView webView4 = this.a;
            if (webView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWebView");
                webView4 = null;
            }
            webView4.setWebChromeClient(new WebChromeClient() { // from class: com.ss.android.ugc.aweme.miniapp.webviewpage.MiniAppIsoWebViewActivity$createWebChromeClient$1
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
                    MiniAppIsoWebViewActivity miniAppIsoWebViewActivity = this.LIZ;
                    if (miniAppIsoWebViewActivity.i) {
                        return;
                    }
                    ErrorView errorView2 = miniAppIsoWebViewActivity.c;
                    WebView webView5 = null;
                    if (errorView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mErrorView");
                        errorView2 = null;
                    }
                    errorView2.setVisibility(4);
                    LoadingView loadingView2 = miniAppIsoWebViewActivity.d;
                    if (loadingView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
                        loadingView2 = null;
                    }
                    loadingView2.setVisibility(4);
                    LoadingView loadingView3 = miniAppIsoWebViewActivity.d;
                    if (loadingView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
                        loadingView3 = null;
                    }
                    loadingView3.stopLoading();
                    WebView webView6 = miniAppIsoWebViewActivity.a;
                    if (webView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mWebView");
                    } else {
                        webView5 = webView6;
                    }
                    webView5.setVisibility(0);
                }
            });
            if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
                z = false;
            } else {
                z = true;
            }
            WebView.setWebContentsDebuggingEnabled(z);
            WebView webView5 = this.a;
            if (webView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWebView");
                webView5 = null;
            }
            WebSettings settings = webView5.getSettings();
            Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
            settings.setJavaScriptEnabled(true);
            settings.setTextZoom(100);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            settings.setCacheMode(2);
            settings.setSupportZoom(true);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            WebView webView6 = this.a;
            if (webView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWebView");
                webView6 = null;
            }
            String bridgeType = this.e;
            Intent intent2 = getIntent();
            Intrinsics.checkNotNullParameter(webView6, "webView");
            Intrinsics.checkNotNullParameter(bridgeType, "bridgeType");
            if (Intrinsics.areEqual(bridgeType, "feed_back") && intent2 != null) {
                FeedBackJsBridge feedBackJsBridge = new FeedBackJsBridge(this, intent2, webView6);
                WebView webView7 = this.a;
                if (webView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWebView");
                    webView7 = null;
                }
                webView7.addJavascriptInterface(feedBackJsBridge, "ttJSCore");
            }
            settings.setAllowFileAccess(true);
            settings.setJavaScriptCanOpenWindowsAutomatically(true);
            settings.setLoadsImagesAutomatically(true);
            settings.setDefaultTextEncodingName("utf-8");
            this.g = settings;
            ErrorView errorView2 = this.c;
            if (errorView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mErrorView");
                errorView2 = null;
            }
            errorView2.setOnRetrySpanClickListener(new ErrorView.OnRetrySpanClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.webviewpage.MiniAppIsoWebViewActivity$initErrorView$1
                @Override // com.tt.miniapp.view.ErrorView.OnRetrySpanClickListener
                public final void onClick() {
                    this.LIZ.startLoading();
                    WebView webView8 = this.LIZ.a;
                    if (webView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mWebView");
                        webView8 = null;
                    }
                    webView8.reload();
                }
            });
            startLoading();
        }
        String feedbackPage = this.f;
        if (feedbackPage.length() == 0) {
            String bridgeType2 = this.e;
            Intrinsics.checkNotNullParameter(bridgeType2, "bridgeType");
            if (!Intrinsics.areEqual(bridgeType2, "feed_back")) {
                feedbackPage = "";
            } else {
                feedbackPage = AppbrandConstant.OpenApi.getInst().getFeedbackPage();
                if (feedbackPage != null) {
                }
            }
            str = feedbackPage;
        } else {
            str = feedbackPage;
        }
        if (DebugUtil.isLocalTest()) {
            WebView webView8 = this.a;
            if (webView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWebView");
            } else {
                webView = webView8;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, DebugUtil.getDevRequestHeader());
            return;
        }
        WebView webView9 = this.a;
        if (webView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebView");
        } else {
            webView = webView9;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MiniAppIsoWebViewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
