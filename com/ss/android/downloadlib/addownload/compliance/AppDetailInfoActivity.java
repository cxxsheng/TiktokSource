package com.ss.android.downloadlib.addownload.compliance;

import X.C0WN4;
import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.downloadlib.DownloadDispatcher;
import com.ss.android.downloadlib.addownload.CommonDownloadHandler;
import com.ss.android.downloadlib.addownload.compliance.ComplianceResult;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import org.json.JSONException;

/* loaded from: classes35.dex */
public class AppDetailInfoActivity extends Activity {
    public static final String TAG = "AppDetailInfoActivity";
    public long cid;
    public int downloadStatus;
    public long infoId;
    public ImageView ivBack;
    public LinearLayout llDownload;
    public TextView llDownloadTv;
    public String permissionClassifyUrl;
    public TextView tvEmpty;
    public WebView webView;

    public boolean com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity__onStart$___twin___() {
        super.onStart();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public void com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity__onStop$___twin___() {
        super.onStop();
        finish();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        EventSender.sendDialogClickEvent("lp_app_detail_click_close", this.cid);
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        EventSender.sendDialogClickEvent("lp_app_detail_click_close", this.cid);
        finish();
    }

    public static void com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(AppDetailInfoActivity appDetailInfoActivity) {
        com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(appDetailInfoActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(appDetailInfoActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.add1.com6.AppDetailInfoActivity", "com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(AppDetailInfoActivity appDetailInfoActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(appDetailInfoActivity);
        appDetailInfoActivity.com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity__onResume$___twin___();
    }

    public static void com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(AppDetailInfoActivity appDetailInfoActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(appDetailInfoActivity);
        appDetailInfoActivity.com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity__onStart$___twin___();
    }

    private void removeJavascriptInterfacesSafe(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.add1.com6.AppDetailInfoActivity", "removeJavascriptInterfacesSafe", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(AppDetailInfoActivity appDetailInfoActivity) {
        appDetailInfoActivity.com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(appDetailInfoActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dow1.add1.com6.AppDetailInfoActivity", "com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        INVOKESPECIAL_com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3789);
        int intExtra = getIntent().getIntExtra("app_show_compliance_dialog_scene", 0);
        String stringExtra = getIntent().getStringExtra("download_url");
        if (initData(intExtra)) {
            initView(intExtra, stringExtra);
        } else {
            AppDownloadUtils.safeFinish(this);
        }
    }

    private boolean initData(int i) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        this.infoId = getIntent().getLongExtra("app_info_id", 0L);
        this.downloadStatus = getIntent().getIntExtra("app_download_status", 0);
        if (z) {
            this.cid = getIntent().getLongExtra("feed_compliance_cid", 0L);
            String stringExtra = getIntent().getStringExtra("compliance_permission_url");
            this.permissionClassifyUrl = stringExtra;
            if (TextUtils.isEmpty(stringExtra)) {
                return false;
            }
        } else {
            ComplianceResult.AuthInfo authInfo = ComplianceResultCache.getInstance().getAuthInfo(this.infoId);
            this.cid = ComplianceResultCache.getInstance().getCId(this.infoId);
            if (authInfo == null || TextUtils.isEmpty(authInfo.getPermissionClassifyUrl())) {
                return false;
            }
            this.permissionClassifyUrl = authInfo.getPermissionClassifyUrl();
        }
        return true;
    }

    public static void start(Activity activity, long j) {
        Intent intent = new Intent(activity, (Class<?>) AppDetailInfoActivity.class);
        intent.putExtra("app_info_id", j);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }

    public static void INVOKESPECIAL_com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com6.AppDetailInfoActivity", "INVOKESPECIAL_com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    private void setButtonText(TextView textView, int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "setButtonText", "按钮文案获取失败,默认设置为立即下载");
                        textView.setText(R.string.__res_0x7f111df6);
                        return;
                    } else {
                        textView.setText(R.string.__res_0x7f111df4);
                        return;
                    }
                }
                textView.setText(R.string.__res_0x7f111df3);
                return;
            }
            textView.setText(R.string.__res_0x7f111df5);
            return;
        }
        textView.setText(R.string.__res_0x7f111df6);
    }

    private void initView(final int i, final String str) throws JSONException {
        this.ivBack = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.mu4);
        this.tvEmpty = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id._18p_res_0x7f0ab734);
        this.webView = (WebView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.s_d_res_0x7f0a7ede);
        this.llDownload = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.pg5);
        this.llDownloadTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.pha);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.ivBack, new View.OnClickListener() { // from class: X.11cu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        if (i == 2) {
            setButtonText(this.llDownloadTv, this.downloadStatus);
        } else {
            this.llDownloadTv.setText(R.string.__res_0x7f111df6);
        }
        if (this.permissionClassifyUrl.isEmpty()) {
            this.webView.setVisibility(8);
            this.tvEmpty.setVisibility(0);
        } else {
            WebSettings settings = this.webView.getSettings();
            settings.setDefaultFontSize(16);
            settings.setCacheMode(-1);
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setMixedContentMode(0);
            settings.setLoadWithOverviewMode(true);
            settings.setUseWideViewPort(true);
            settings.setSupportZoom(true);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            settings.setSavePassword(false);
            settings.setAllowFileAccess(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(this.webView, new WebViewClient() { // from class: com.ss.android.downloadlib.addownload.compliance.AppDetailInfoActivity.1
                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                    return com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(this, webView, webResourceRequest);
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView, String str2) {
                    return com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading(this, webView, str2);
                }

                private boolean shouldOverrideUrlLoading(Uri uri) {
                    String scheme = uri.getScheme();
                    if (!"http".equals(scheme) && !"https".equals(scheme)) {
                        return true;
                    }
                    return false;
                }

                @Override // android.webkit.WebViewClient
                public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                    super.onRenderProcessGone(webView, renderProcessGoneDetail);
                    return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
                }

                public boolean com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1__shouldOverrideUrlLoading$___twin___(WebView webView, WebResourceRequest webResourceRequest) {
                    return shouldOverrideUrlLoading(webResourceRequest.getUrl());
                }

                public boolean com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1__shouldOverrideUrlLoading$___twin___(WebView webView, String str2) {
                    return shouldOverrideUrlLoading(Uri.parse(str2));
                }

                public static boolean com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(AnonymousClass1 anonymousClass1, WebView webView, String str2) {
                    if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
                        return anonymousClass1.com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1__shouldOverrideUrlLoading$___twin___(webView, str2);
                    }
                    if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
                        System.nanoTime();
                        boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str2);
                        System.nanoTime();
                        if (zShouldOverrideUrlLoading) {
                            return true;
                        }
                    }
                    return anonymousClass1.com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1__shouldOverrideUrlLoading$___twin___(webView, str2);
                }

                public static boolean com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading(AnonymousClass1 anonymousClass1, WebView webView, String str2) {
                    if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
                        return com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(anonymousClass1, webView, str2);
                    }
                    boolean zCom_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading = com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(anonymousClass1, webView, str2);
                    if (zCom_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading) {
                        return true;
                    }
                    try {
                        return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.dow1.add1.com6.AppDetailInfoActivity$1", "com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                        return zCom_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading;
                    }
                }

                public static boolean com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(AnonymousClass1 anonymousClass1, WebView webView, WebResourceRequest webResourceRequest) {
                    String string;
                    if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                        return anonymousClass1.com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1__shouldOverrideUrlLoading$___twin___(webView, webResourceRequest);
                    }
                    IWebApiProcessorV2 iWebApiProcessorV2BusinessMutiPlatformSafeCall = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall();
                    Uri url = webResourceRequest.getUrl();
                    if (url != null) {
                        string = url.toString();
                    } else {
                        string = null;
                    }
                    boolean zShouldOverrideUrlLoading = iWebApiProcessorV2BusinessMutiPlatformSafeCall.shouldOverrideUrlLoading(webView, string);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(anonymousClass1.getClass().getCanonicalName());
                    sb.append("@");
                    sb.append(anonymousClass1.hashCode());
                    StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                    sb2.append(!zShouldOverrideUrlLoading);
                    sb2.append(" originUrl: ");
                    sb2.append(url);
                    StringBuilderCache.release(sb2);
                    if (zShouldOverrideUrlLoading) {
                        return true;
                    }
                    if (url != null && TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, url.toString())) {
                        return true;
                    }
                    return anonymousClass1.com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1__shouldOverrideUrlLoading$___twin___(webView, webResourceRequest);
                }

                public static boolean com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(AnonymousClass1 anonymousClass1, WebView webView, String str2) {
                    if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                        return com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(anonymousClass1, webView, str2);
                    }
                    boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(anonymousClass1.getClass().getCanonicalName());
                    sb.append("@");
                    sb.append(anonymousClass1.hashCode());
                    StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                    sb2.append(!zShouldOverrideUrlLoading);
                    sb2.append(" url: ");
                    sb2.append(str2);
                    StringBuilderCache.release(sb2);
                    if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, str2)) {
                        return true;
                    }
                    return com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity$1_com_bytedance_ies_security_lancet_web_SecLinkLancet_shouldOverrideUrlLoading(anonymousClass1, webView, str2);
                }
            });
            removeJavascriptInterfacesSafe(this.webView);
            this.webView.setScrollBarStyle(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.webView, this.permissionClassifyUrl);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.llDownload, new View.OnClickListener() { // from class: X.11cv
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                this.a.lambda$initView$1(i, str, view);
            }
        });
    }

    public static boolean com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(AppDetailInfoActivity appDetailInfoActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), appDetailInfoActivity.getClass().getName(), null);
        }
        return appDetailInfoActivity.com_ss_android_downloadlib_addownload_compliance_AppDetailInfoActivity__onKeyDown$___twin___(i, keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(int i, String str, View view) throws JSONException {
        EventSender.sendDialogClickEvent("lp_app_detail_click_download", this.cid);
        if (i == 2) {
            CommonDownloadHandler commonDownloadHandler = DownloadDispatcher.getInstance().getCommonDownloadHandler(str);
            if (commonDownloadHandler != null) {
                commonDownloadHandler.handleDownload(3);
            } else {
                AdLpComplianceManager.getInstance().toastMessageWhenNoDownloadHandler();
            }
        } else {
            AdLpComplianceManager.getInstance().startDownload(this.cid);
        }
        AppDownloadUtils.safeFinish(this);
        AppDownloadUtils.safeFinish(AdLpComplianceManager.getInstance().popDialogActivity());
    }

    public static void start(Activity activity, String str, long j, long j2, int i, String str2, int i2) {
        Intent intent = new Intent(activity, (Class<?>) AppDetailInfoActivity.class);
        intent.putExtra("app_info_id", j2);
        intent.putExtra("compliance_permission_url", str);
        intent.putExtra("feed_compliance_cid", j);
        intent.putExtra("app_show_compliance_dialog_scene", i);
        intent.putExtra("download_url", str2);
        intent.putExtra("app_download_status", i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }
}
