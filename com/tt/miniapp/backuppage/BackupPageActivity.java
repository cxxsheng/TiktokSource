package com.tt.miniapp.backuppage;

import X.C1261510ip8;
import X.C1261570ipE;
import android.content.res.Resources;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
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
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.net.impl.CpRequestHelper;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.language.LanguageUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.AppbrandConstant;
import com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.container.ImmersedStatusBarHelper;
import com.tt.miniapp.util.NetUtil;
import com.tt.miniapp.view.ErrorView;
import com.tt.miniapp.view.LoadingView;
import com.tt.miniapp.view.webcore.webclient.BaseWebViewClient;
import com.tt.miniapp.view.webcore.webclient.WebRenderProcessGoneCallback;
import com.tt.miniapphost.util.JsonBuilder;
import com.tt.miniapphost.util.UIUtils;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class BackupPageActivity extends TriggerMiniAppOnStopBaseActivity {
    public static final Companion Companion = new Companion();
    public ErrorView errorView;
    public boolean haveLoadUrlError;
    public LoadingView loadingView;
    public String schema;
    public BdpTitleBar titleBar;
    public String url;
    public WebSettings webSettings;
    public WebView webView;
    public FrameLayout webViewContainer;

    public static final class Companion {
    }

    public boolean com_tt_miniapp_backuppage_BackupPageActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_tt_miniapp_backuppage_BackupPageActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_tt_miniapp_backuppage_BackupPageActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException, Resources.NotFoundException {
        com_tt_miniapp_backuppage_BackupPageActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_tt_miniapp_backuppage_BackupPageActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_tt_miniapp_backuppage_BackupPageActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapphost.view.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_tt_miniapp_backuppage_BackupPageActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_backuppage_BackupPageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    private final WebChromeClient createWebChromeClient() {
        return new WebChromeClient() { // from class: com.tt.miniapp.backuppage.BackupPageActivity.createWebChromeClient.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView view, int i) {
                Intrinsics.checkNotNullParameter(view, "view");
                super.onProgressChanged(view, i);
                if (i == 0) {
                    BackupPageActivity.this.startLoading();
                } else {
                    if (i != 100) {
                        return;
                    }
                    BackupPageActivity backupPageActivity = BackupPageActivity.this;
                    if (backupPageActivity.haveLoadUrlError) {
                        return;
                    }
                    backupPageActivity.showWebViewContent();
                }
            }
        };
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity
    public boolean isAutoSizeChangeAdapter() {
        return WindowAdapterUtil.isLargeScreenAndABOpen();
    }

    private final WebViewClient createWebViewClient() {
        BaseWebViewClient baseWebViewClient = new BaseWebViewClient() { // from class: com.tt.miniapp.backuppage.BackupPageActivity$createWebViewClient$baseClient$1
            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(error, "error");
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error:");
                    sb.append(error);
                    BdpLogger.d("BackupPageActivity_onReceivedSslError", StringBuilderCache.release(sb));
                }
                BackupPageActivity backupPageActivity = this.this$0;
                String url = error.getUrl();
                Intrinsics.checkNotNullExpressionValue(url, "error.url");
                backupPageActivity.handleNetError(url);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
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
                        BdpLogger.d("BackupPageActivity_onReceivedHttpError", StringBuilderCache.release(sb));
                    }
                    BackupPageActivity backupPageActivity = this.this$0;
                    String string = request.getUrl().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
                    backupPageActivity.handleNetError(string);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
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
                        BdpLogger.d("BackupPageActivity_onReceivedError", StringBuilderCache.release(sb));
                    }
                    BackupPageActivity backupPageActivity = this.this$0;
                    String string = request.getUrl().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
                    backupPageActivity.handleNetError(string);
                }
            }

            @Override // android.webkit.WebViewClient
            @Deprecated(message = "Deprecated in Java")
            public void onReceivedError(WebView view, int i, String description, String failingUrl) {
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
                    BdpLogger.d("BackupPageActivity_onReceivedError", StringBuilderCache.release(sb));
                }
                this.this$0.handleNetError(failingUrl);
            }
        };
        baseWebViewClient.setWebRenderProcessGoneCallback(new WebRenderProcessGoneCallback() { // from class: com.tt.miniapp.backuppage.BackupPageActivity.createWebViewClient.1
            @Override // com.tt.miniapp.view.webcore.webclient.WebRenderProcessGoneCallback
            public void processGone(WebView webView, boolean z) {
                LaunchScheduler launchScheduler;
                BdpAppContext bdpAppContext = BackupPageActivity.this.mAppContext;
                if (bdpAppContext != null && (launchScheduler = (LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)) != null) {
                    launchScheduler.onRenderProcessGone(Boolean.valueOf(z));
                }
            }
        });
        return baseWebViewClient;
    }

    private final void initErrorView() {
        ErrorView errorView = this.errorView;
        if (errorView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
            errorView = null;
        }
        errorView.setOnRetrySpanClickListener(new ErrorView.OnRetrySpanClickListener() { // from class: com.tt.miniapp.backuppage.BackupPageActivity.initErrorView.1
            @Override // com.tt.miniapp.view.ErrorView.OnRetrySpanClickListener
            public final void onClick() {
                BackupPageActivity.this.startLoading();
                WebView webView = BackupPageActivity.this.webView;
                if (webView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("webView");
                    webView = null;
                }
                webView.reload();
            }
        });
    }

    public void com_tt_miniapp_backuppage_BackupPageActivity__onResume$___twin___() {
        super.onResume();
        WebView webView = this.webView;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        webView.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        WebView webView = this.webView;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        webView.onPause();
    }

    private final void initWindow() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), ResUtils.getColor(R.color.__res_0x7f0602cd));
        ImmersedStatusBarHelper.ImmersedStatusBarConfig immersedStatusBarConfig = new ImmersedStatusBarHelper.ImmersedStatusBarConfig();
        immersedStatusBarConfig.setFitsSystemWindows(true);
        ImmersedStatusBarHelper immersedStatusBarHelper = new ImmersedStatusBarHelper(this, immersedStatusBarConfig);
        immersedStatusBarHelper.setup(true);
        immersedStatusBarHelper.setUseLightStatusBarInternal(true);
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, android.app.Activity
    public void finish() {
        LaunchScheduler launchScheduler;
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null && (launchScheduler = (LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)) != null) {
            launchScheduler.tryFinishApp(1000, ExitReason.LAUNCH_ERROR, BuiltinFetcher.BUILTIN_DIR);
        }
        super.finish();
        overridePendingTransition(R.anim.microapp_i_slide_in_no, UIUtils.getSlideOutAnimation());
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        FrameLayout frameLayout = this.webViewContainer;
        WebView webView = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewContainer");
            frameLayout = null;
        }
        WebView webView2 = this.webView;
        if (webView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, webView2);
        WebView webView3 = this.webView;
        if (webView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
        } else {
            webView = webView3;
        }
        webView.destroy();
    }

    private final int initTitleBar() throws Resources.NotFoundException {
        BdpTitleBar.Companion companion = BdpTitleBar.Companion;
        ALambdaS895S0100000_11 aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(this, 103);
        companion.getClass();
        BdpTitleBar bdpTitleBarLIZ = BdpTitleBar.Companion.LIZ(this, true, aLambdaS895S0100000_11);
        bdpTitleBarLIZ.getDrawableStyle().setBackIconDrawable(ResUtils.getDrawable(R.drawable.__res_0x7f0809b9));
        bdpTitleBarLIZ.setLeftViewState(BdpTitleBar.LeftViewState.NONE);
        bdpTitleBarLIZ.setTitleBarBackGroundColor(-1);
        bdpTitleBarLIZ.setCapsuleContainerVisibility(true);
        bdpTitleBarLIZ.setFeedbackIconVisibility(false);
        bdpTitleBarLIZ.setMoreIconClickAble(false);
        bdpTitleBarLIZ.LJII(false);
        bdpTitleBarLIZ.setLightBackground(true);
        this.titleBar = bdpTitleBarLIZ;
        FrameLayout frameLayout = this.webViewContainer;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewContainer");
            frameLayout = null;
        }
        frameLayout.addView(this.titleBar, 0, new ViewGroup.LayoutParams(-1, -2));
        return (int) getResources().getDimension(R.dimen.__res_0x7f0707c5);
    }

    private final void initWebView() throws JSONException {
        WebView webView = this.webView;
        WebView webView2 = null;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, createWebViewClient());
        WebView webView3 = this.webView;
        if (webView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView3 = null;
        }
        webView3.setWebChromeClient(createWebChromeClient());
        WebView webView4 = this.webView;
        if (webView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView4 = null;
        }
        WebSettings settings = webView4.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "webView.settings");
        GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(settings, CpRequestHelper.buildRequestUserAgent(this.mAppContext));
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setTextZoom(100);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setCacheMode(2);
        settings.setDefaultTextEncodingName("utf-8");
        this.webSettings = settings;
        WebView webView5 = this.webView;
        if (webView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
        } else {
            webView2 = webView5;
        }
        webView2.addJavascriptInterface(new InnerJsBridge(), "ttJSCore");
    }

    public final void showWebViewContent() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("BackupPageActivity", "show webview content");
        }
        ErrorView errorView = this.errorView;
        WebView webView = null;
        if (errorView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
            errorView = null;
        }
        errorView.setVisibility(4);
        LoadingView loadingView = this.loadingView;
        if (loadingView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            loadingView = null;
        }
        loadingView.setVisibility(4);
        LoadingView loadingView2 = this.loadingView;
        if (loadingView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            loadingView2 = null;
        }
        loadingView2.stopLoading();
        WebView webView2 = this.webView;
        if (webView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
        } else {
            webView = webView2;
        }
        webView.setVisibility(0);
    }

    public final void startLoading() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("BackupPageActivity", "start loading");
        }
        WebView webView = this.webView;
        LoadingView loadingView = null;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        webView.setVisibility(4);
        ErrorView errorView = this.errorView;
        if (errorView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
            errorView = null;
        }
        errorView.setVisibility(4);
        this.haveLoadUrlError = false;
        LoadingView loadingView2 = this.loadingView;
        if (loadingView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            loadingView2 = null;
        }
        loadingView2.setVisibility(0);
        LoadingView loadingView3 = this.loadingView;
        if (loadingView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            loadingView = loadingView3;
        }
        loadingView.startLoading();
    }

    private final void init() throws JSONException, Resources.NotFoundException {
        View viewFindViewById = findViewById(R.id.q10);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        this.webViewContainer = (FrameLayout) viewFindViewById;
        int iInitTitleBar = initTitleBar();
        this.webView = new WebView(this);
        FrameLayout frameLayout = this.webViewContainer;
        ErrorView errorView = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewContainer");
            frameLayout = null;
        }
        WebView webView = this.webView;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        marginLayoutParams.topMargin = iInitTitleBar;
        frameLayout.addView(webView, 0, marginLayoutParams);
        this.loadingView = new LoadingView(this);
        FrameLayout frameLayout2 = this.webViewContainer;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewContainer");
            frameLayout2 = null;
        }
        LoadingView loadingView = this.loadingView;
        if (loadingView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            loadingView = null;
        }
        frameLayout2.addView(loadingView, 1, new ViewGroup.LayoutParams(-1, -1));
        this.errorView = new ErrorView(this);
        FrameLayout frameLayout3 = this.webViewContainer;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewContainer");
            frameLayout3 = null;
        }
        ErrorView errorView2 = this.errorView;
        if (errorView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
        } else {
            errorView = errorView2;
        }
        frameLayout3.addView(errorView, 2, new ViewGroup.LayoutParams(-1, -1));
        initWindow();
        initWebView();
        initErrorView();
        startLoading();
    }

    private final void initUrl() {
        String strRelease;
        String strRelease2;
        String stringExtra = getIntent().getStringExtra("key_url");
        if (stringExtra == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AppbrandConstant.OpenApi.getInst().getOFFLINE_URL());
            sb.append('?');
            sb.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
            stringExtra = StringBuilderCache.release(sb);
            if (stringExtra == null) {
                stringExtra = "";
            }
        }
        this.url = stringExtra;
        String str = null;
        if (StringsKt__StringsKt.contains$default((CharSequence) stringExtra, (CharSequence) "?", false, 2, (Object) null)) {
            StringBuilder sb2 = StringBuilderCache.get();
            String str2 = this.url;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("url");
                str2 = null;
            }
            sb2.append(str2);
            sb2.append("&micro_type=1");
            strRelease = StringBuilderCache.release(sb2);
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            String str3 = this.url;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("url");
                str3 = null;
            }
            sb3.append(str3);
            sb3.append("?micro_type=1");
            strRelease = StringBuilderCache.release(sb3);
        }
        this.url = strRelease;
        String str4 = this.schema;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            str4 = null;
        }
        if (!TextUtils.isEmpty(str4)) {
            String str5 = this.url;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("url");
                str5 = null;
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) str5, (CharSequence) "?", false, 2, (Object) null)) {
                StringBuilder sb4 = StringBuilderCache.get();
                String str6 = this.url;
                if (str6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("url");
                    str6 = null;
                }
                sb4.append(str6);
                sb4.append('&');
                String str7 = this.schema;
                if (str7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("schema");
                } else {
                    str = str7;
                }
                sb4.append(str);
                strRelease2 = StringBuilderCache.release(sb4);
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                String str8 = this.url;
                if (str8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("url");
                    str8 = null;
                }
                sb5.append(str8);
                sb5.append('?');
                String str9 = this.schema;
                if (str9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("schema");
                } else {
                    str = str9;
                }
                sb5.append(str);
                strRelease2 = StringBuilderCache.release(sb5);
            }
            this.url = strRelease2;
        }
    }

    public final class InnerJsBridge {
        public InnerJsBridge() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
        /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r11v1, types: [android.content.Intent] */
        /* JADX WARN: Type inference failed for: r11v3 */
        /* JADX WARN: Type inference failed for: r11v4 */
        @android.webkit.JavascriptInterface
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String invoke(java.lang.String r19, java.lang.String r20, final java.lang.String r21) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 440
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.backuppage.BackupPageActivity.InnerJsBridge.invoke(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
        }
    }

    public static void com_tt_miniapp_backuppage_BackupPageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(BackupPageActivity backupPageActivity) {
        com_tt_miniapp_backuppage_BackupPageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(backupPageActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(backupPageActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.bac23.BackupPageActivity", "com_tt_miniapp_backuppage_BackupPageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapp_backuppage_BackupPageActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(BackupPageActivity backupPageActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(backupPageActivity);
        backupPageActivity.com_tt_miniapp_backuppage_BackupPageActivity__onResume$___twin___();
    }

    public static void com_tt_miniapp_backuppage_BackupPageActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(BackupPageActivity backupPageActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(backupPageActivity);
        backupPageActivity.com_tt_miniapp_backuppage_BackupPageActivity__onStart$___twin___();
    }

    private final void evaluateJS(final String str) {
        WebView webView = this.webView;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        TimonTransmit.android_view_View_post(webView, new Runnable() { // from class: com.tt.miniapp.backuppage.BackupPageActivity.evaluateJS.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WebView webView2 = BackupPageActivity.this.webView;
                if (webView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("webView");
                    webView2 = null;
                }
                webView2.evaluateJavascript(str, null);
            }
        });
    }

    public static void com_tt_miniapp_backuppage_BackupPageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(BackupPageActivity backupPageActivity) {
        backupPageActivity.com_tt_miniapp_backuppage_BackupPageActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(backupPageActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.bac23.BackupPageActivity", "com_tt_miniapp_backuppage_BackupPageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    private final void showErrorView(int i) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("BackupPageActivity", "show error view");
        }
        WebView webView = this.webView;
        ErrorView errorView = null;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        webView.setVisibility(4);
        LoadingView loadingView = this.loadingView;
        if (loadingView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            loadingView = null;
        }
        loadingView.setVisibility(4);
        LoadingView loadingView2 = this.loadingView;
        if (loadingView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            loadingView2 = null;
        }
        loadingView2.stopLoading();
        ErrorView errorView2 = this.errorView;
        if (errorView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
            errorView2 = null;
        }
        errorView2.setErrorCode(i);
        ErrorView errorView3 = this.errorView;
        if (errorView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorView");
        } else {
            errorView = errorView3;
        }
        errorView.setVisibility(0);
        this.haveLoadUrlError = true;
    }

    public void com_tt_miniapp_backuppage_BackupPageActivity__onCreate$___twin___(Bundle bundle) throws JSONException, Resources.NotFoundException {
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d24c0);
        overridePendingTransition(UIUtils.getSlideInAnimation(), R.anim.microapp_i_stay_out);
        String stringExtra = getIntent().getStringExtra("key_schema");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.schema = stringExtra;
        initUrl();
        init();
        String str = null;
        if (DebugUtil.isLocalTest()) {
            WebView webView = this.webView;
            if (webView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
                webView = null;
            }
            String str2 = this.url;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("url");
            } else {
                str = str2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, DebugUtil.getDevRequestHeader());
            return;
        }
        WebView webView2 = this.webView;
        if (webView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView2 = null;
        }
        String str3 = this.url;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("url");
        } else {
            str = str3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView2, str);
    }

    public final void handleNetError(String str) {
        String strRelease;
        String str2 = this.url;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("url");
            str2 = null;
        }
        int i = 0;
        for (int i2 = 0; i2 < str2.length(); i2++) {
            if (str2.charAt(i2) == '.') {
                i++;
            }
        }
        if (i == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('.');
            String str3 = this.url;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("url");
                str3 = null;
            }
            sb.append(str3);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = this.url;
            if (strRelease == null) {
                Intrinsics.throwUninitializedPropertyAccessException("url");
                strRelease = null;
            }
        }
        if (StringsKt__StringsJVMKt.endsWith$default(str, strRelease, false, 2, null)) {
            if (!NetUtil.isNetworkAvailable(this)) {
                showErrorView(0);
            } else {
                showErrorView(1);
            }
        }
    }

    public static void com_tt_miniapp_backuppage_BackupPageActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(BackupPageActivity backupPageActivity, Bundle bundle) throws JSONException, Resources.NotFoundException {
        String name = backupPageActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(backupPageActivity.getSupportFragmentManager());
        }
        backupPageActivity.com_tt_miniapp_backuppage_BackupPageActivity__onCreate$___twin___(bundle);
    }

    public static boolean com_tt_miniapp_backuppage_BackupPageActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(BackupPageActivity backupPageActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), backupPageActivity.getClass().getName(), null);
        }
        return backupPageActivity.com_tt_miniapp_backuppage_BackupPageActivity__onKeyDown$___twin___(i, keyEvent);
    }

    private final void performInvokeHandler(String str, String str2, JSONObject jSONObject) {
        if (str != null) {
            JsonBuilder jsonBuilder = new JsonBuilder();
            jsonBuilder.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
            if (jSONObject != null) {
                jsonBuilder.put("data", jSONObject);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("javascript:invokeHandler(");
            sb.append(str);
            sb.append(", ");
            sb.append(jsonBuilder.build());
            sb.append(')');
            evaluateJS(StringBuilderCache.release(sb));
        }
    }

    public static /* synthetic */ void performInvokeHandler$default(BackupPageActivity backupPageActivity, String str, String str2, JSONObject jSONObject, int i, Object obj) {
        if ((i & 4) != 0) {
            jSONObject = null;
        }
        backupPageActivity.performInvokeHandler(str, str2, jSONObject);
    }
}
