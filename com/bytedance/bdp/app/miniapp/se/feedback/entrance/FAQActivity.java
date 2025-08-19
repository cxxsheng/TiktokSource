package com.bytedance.bdp.app.miniapp.se.feedback.entrance;

import X.C0J9Z;
import X.C489210J0i;
import X.C492630JDm;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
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
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.app.miniapp.se.feedback.entrance.FAQActivity;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.tt.miniapp.AppbrandConstant;
import com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity;
import com.tt.miniapp.component.nativeview.webview.WebviewSafeUtil;
import com.tt.miniapp.container.ImmersedStatusBarHelper;
import com.tt.miniapp.manager.UserInfoManagerFlavor;
import com.tt.miniapp.util.NetUtil;
import com.tt.miniapp.view.ErrorView;
import com.tt.miniapp.view.LoadingView;
import com.tt.miniapp.view.swipeback.IWebviewSwipeback;
import com.tt.miniapp.view.webcore.webclient.BaseWebViewClient;
import com.tt.miniapp.view.webcore.webclient.WebRenderProcessGoneCallback;
import com.tt.miniapphost.util.UIUtils;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class FAQActivity extends TriggerMiniAppOnStopBaseActivity implements C0J9Z, IWebviewSwipeback {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f7424m = 0;
    public FeedbackParam a;
    public volatile String b;
    public AtomicBoolean c;
    public WebView e;
    public FrameLayout f;
    public WebSettings g;
    public ErrorView h;
    public LoadingView i;
    public String j;
    public final Object d = new Object();
    public boolean k = false;
    public boolean l = false;

    @Override // com.tt.miniapp.view.swipeback.IWebviewSwipeback
    public final boolean canGoBack() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(this.e);
    }

    @Override // com.tt.miniapp.view.swipeback.IWebviewSwipeback
    public final void goBack() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(this.e);
    }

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
        this.g.setJavaScriptEnabled(false);
        this.e.onPause();
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.fee2.ent.faq", "com_bytedance_bdp_app_miniapp_se_feedback_entrance_FAQActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void startLoading() {
        this.e.setVisibility(4);
        this.h.setVisibility(4);
        this.k = false;
        this.i.setVisibility(0);
        this.i.startLoading();
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (getSupportFragmentManager().getBackStackEntryCount() == 1) {
            finish();
        } else if (GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(this.e)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(this.e);
        } else {
            if (getSupportFragmentManager().popBackStackImmediate()) {
                return;
            }
            super.onBackPressed();
        }
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.f, this.e);
        this.e.destroy();
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null) {
            ((AuthorizationService) bdpAppContext.getService(AuthorizationService.class)).getAuthorizeManager().removeInjectActivity(this);
        }
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.g.setJavaScriptEnabled(true);
        this.e.onResume();
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null) {
            ((AuthorizationService) bdpAppContext.getService(AuthorizationService.class)).getAuthorizeManager().setMInjectActivity(this);
        }
    }

    public final String W3() {
        AtomicBoolean atomicBoolean;
        if (TextUtils.isEmpty(this.b) && (atomicBoolean = this.c) != null && atomicBoolean.get()) {
            synchronized (this.d) {
                if (TextUtils.isEmpty(this.b)) {
                    try {
                        this.d.wait(1500L);
                        return this.b;
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.ent.faq", "gopidsy", "java/lang/InterruptedException", ProfileManager.VERSION);
                        BdpLogger.e("tma_FAQActivity", "", e);
                        return CharacterUtils.empty();
                    }
                }
            }
        }
        return this.b;
    }

    public final void init() throws JSONException {
        this.f = (FrameLayout) findViewById(R.id.nlx);
        WebView webView = new WebView(this);
        this.e = webView;
        this.f.addView(webView, 0, new ViewGroup.LayoutParams(-1, -1));
        LoadingView loadingView = new LoadingView(this);
        this.i = loadingView;
        this.f.addView(loadingView, 1, new ViewGroup.LayoutParams(-1, -1));
        ErrorView errorView = new ErrorView(this);
        this.h = errorView;
        this.f.addView(errorView, 2, new ViewGroup.LayoutParams(-1, -1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), ResUtils.getColor(R.color.__res_0x7f0602cd));
        ImmersedStatusBarHelper.ImmersedStatusBarConfig immersedStatusBarConfig = new ImmersedStatusBarHelper.ImmersedStatusBarConfig();
        immersedStatusBarConfig.setFitsSystemWindows(true);
        ImmersedStatusBarHelper immersedStatusBarHelper = new ImmersedStatusBarHelper(this, immersedStatusBarConfig);
        immersedStatusBarHelper.setup(true);
        immersedStatusBarHelper.setUseLightStatusBarInternal(true);
        WebView webView2 = this.e;
        BaseWebViewClient baseWebViewClient = new BaseWebViewClient() { // from class: X.0JRx
            public final boolean LIZ(WebView webView3, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("url: ");
                sb.append(str);
                BdpLogger.i("tma_FAQActivity", StringBuilderCache.release(sb));
                if (!WebviewSafeUtil.INSTANCE.isHttpUrl(str) && !DebugUtil.debug()) {
                    this.LIZ.showErrorView(1);
                    return true;
                }
                this.LIZ.j = str;
                return super.shouldOverrideUrlLoading(webView3, str);
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView3, String str) {
                if (C0WN4.LIZIZ(webView3, HostLancetType.WebViewLancet)) {
                    return LIZJ(this, webView3, str);
                }
                if (LIZJ(this, webView3, str)) {
                    return true;
                }
                try {
                    return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView3, str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.fee2.ent.FAQActivity$2", "com_bytedance_bdp_app_miniapp_se_feedback_entrance_FAQActivity$2_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                    return false;
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedSslError(WebView webView3, SslErrorHandler sslErrorHandler, SslError sslError) {
                this.LIZ.X3(sslError.getUrl());
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView3, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                if (webResourceRequest.isForMainFrame()) {
                    this.LIZ.X3(webResourceRequest.getUrl().toString());
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedHttpError(WebView webView3, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (webResourceRequest.isForMainFrame()) {
                    this.LIZ.X3(webResourceRequest.getUrl().toString());
                }
            }

            public static boolean LIZIZ(C496380JRx c496380JRx, WebView webView3, String str) {
                if (C0WN4.LIZIZ(webView3, HostLancetType.SecLinkLancet)) {
                    return c496380JRx.LIZ(webView3, str);
                }
                if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
                    System.nanoTime();
                    boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView3, str);
                    System.nanoTime();
                    if (zShouldOverrideUrlLoading) {
                        return true;
                    }
                }
                return c496380JRx.LIZ(webView3, str);
            }

            public static boolean LIZJ(C496380JRx c496380JRx, WebView webView3, String str) {
                if (C0WN4.LIZIZ(webView3, HostLancetType.MultiPlatformLancet)) {
                    return LIZIZ(c496380JRx, webView3, str);
                }
                boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView3, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c496380JRx.getClass().getCanonicalName());
                sb.append("@");
                sb.append(c496380JRx.hashCode());
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                sb2.append(!zShouldOverrideUrlLoading);
                sb2.append(" url: ");
                sb2.append(str);
                StringBuilderCache.release(sb2);
                if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView3, str)) {
                    return true;
                }
                return LIZIZ(c496380JRx, webView3, str);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView3, int i, String str, String str2) {
                this.LIZ.X3(str2);
            }
        };
        baseWebViewClient.setWebRenderProcessGoneCallback(new WebRenderProcessGoneCallback() { // from class: X.0J9X
            @Override // com.tt.miniapp.view.webcore.webclient.WebRenderProcessGoneCallback
            public final void processGone(WebView webView3, boolean z) {
                BdpAppContext bdpAppContext = this.LIZ.mAppContext;
                if (bdpAppContext != null) {
                    ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).onRenderProcessGone(Boolean.valueOf(z));
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView2, baseWebViewClient);
        this.e.setWebChromeClient(new WebChromeClient() { // from class: X.0J9W
            @Override // android.webkit.WebChromeClient
            public final void onProgressChanged(WebView webView3, int i) {
                super.onProgressChanged(webView3, i);
                if (i == 0) {
                    this.LIZ.startLoading();
                    return;
                }
                if (i != 100) {
                    return;
                }
                FAQActivity fAQActivity = this.LIZ;
                if (fAQActivity.k) {
                    return;
                }
                fAQActivity.h.setVisibility(4);
                fAQActivity.i.setVisibility(4);
                fAQActivity.i.stopLoading();
                fAQActivity.e.setVisibility(0);
            }
        });
        WebSettings settings = this.e.getSettings();
        this.g = settings;
        settings.setJavaScriptEnabled(true);
        this.g.setAllowFileAccess(false);
        this.g.setAllowContentAccess(false);
        this.g.setTextZoom(100);
        this.g.setUseWideViewPort(true);
        this.g.setLoadWithOverviewMode(true);
        this.g.setCacheMode(2);
        this.g.setSupportZoom(true);
        this.g.setBuiltInZoomControls(true);
        this.g.setDisplayZoomControls(false);
        this.e.addJavascriptInterface(new C492630JDm(this.mAppContext, this.e, this, this), "ttJSCore");
        this.g.setAllowFileAccess(true);
        this.g.setJavaScriptCanOpenWindowsAutomatically(true);
        this.g.setLoadsImagesAutomatically(true);
        this.g.setDefaultTextEncodingName("utf-8");
        this.h.setOnRetrySpanClickListener(new ErrorView.OnRetrySpanClickListener() { // from class: X.0J9Y
            @Override // com.tt.miniapp.view.ErrorView.OnRetrySpanClickListener
            public final void onClick() {
                this.LIZ.startLoading();
                this.LIZ.e.reload();
            }
        });
        startLoading();
    }

    public final void X3(String str) {
        if (this.e != null && str.startsWith(this.j)) {
            if (!NetUtil.isNetworkAvailable(this)) {
                showErrorView(0);
            } else {
                showErrorView(1);
            }
        }
    }

    public final void showErrorView(int i) {
        this.e.setVisibility(4);
        this.i.setVisibility(4);
        this.i.stopLoading();
        this.h.setErrorCode(i);
        this.h.setVisibility(0);
        this.k = true;
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d24b3);
        overridePendingTransition(UIUtils.getSlideInAnimation(), R.anim.microapp_i_stay_out);
        this.j = getIntent().getStringExtra("key_direct_url");
        C489210J0i.LIZIZ();
        Intent intent = getIntent();
        if (intent != null) {
            this.a = (FeedbackParam) intent.getParcelableExtra("key_request_param");
            this.l = intent.getBooleanExtra("has_video", false);
        }
        if (this.a != null && this.mAppContext != null) {
            this.c = new AtomicBoolean(true);
            final UserInfoManager userInfoManager = (UserInfoManager) this.mAppContext.getService(UserInfoManager.class);
            userInfoManager.requestOpenIdAsync().map((ICnCall<NetResult<String>, N>) new ICnCall<NetResult<String>, Object>() { // from class: X.0J9V
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(NetResult<String> netResult, Flow flow) {
                    IAppInfo appInfo;
                    String str = netResult.data;
                    if (str != null) {
                        this.LIZIZ.b = str;
                        AtomicBoolean atomicBoolean = this.LIZIZ.c;
                        if (atomicBoolean != null) {
                            atomicBoolean.set(false);
                        }
                    } else {
                        if (TextUtils.isEmpty(this.LIZIZ.b)) {
                            UserInfoManagerFlavor.UserInfo hostClientUserInfo = userInfoManager.getHostClientUserInfo();
                            BdpAppContext bdpAppContext = this.LIZIZ.mAppContext;
                            if (bdpAppContext != null) {
                                appInfo = bdpAppContext.getAppInfo();
                            } else {
                                BdpLogger.e("tma_FAQActivity", "miniAppContext is null");
                                appInfo = null;
                            }
                            String appId = "";
                            if (appInfo != null) {
                                appId = appInfo.getAppId();
                            }
                            this.LIZIZ.b = String.format("%s/%s/%s", BdpAppInfoUtil.getInstance().getAppId(), appId, hostClientUserInfo.userId);
                        }
                        AtomicBoolean atomicBoolean2 = this.LIZIZ.c;
                        if (atomicBoolean2 != null) {
                            atomicBoolean2.set(false);
                        }
                    }
                    synchronized (this.LIZIZ.d) {
                        this.LIZIZ.d.notify();
                    }
                    return null;
                }
            }).start(null);
        }
        init();
        if (TextUtils.isEmpty(this.j)) {
            String feedbackPage = AppbrandConstant.OpenApi.getInst().getFeedbackPage();
            this.j = feedbackPage;
            if (this.l) {
                String string = Uri.parse(feedbackPage).buildUpon().appendQueryParameter("has_video", ProfileManager.VERSION).toString();
                this.j = string;
                BdpLogger.d("tma_FAQActivity", string);
            }
        }
        if (DebugUtil.isLocalTest()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.e, this.j, DebugUtil.getDevRequestHeader());
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.e, this.j);
        }
    }
}
