package com.minigame.merge.miniapp.feedback.entrance;

import X.C05HW;
import X.C05HY;
import X.C0JE3;
import X.C0JHA;
import X.C0JS4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C472780IZd;
import X.C473260IaP;
import X.C483410Iqm;
import X.C485420Iu1;
import X.C489180J0f;
import X.C489190J0g;
import X.C492520JDb;
import X.C492540JDd;
import X.C492720JDv;
import X.C493090JFg;
import X.C496360JRv;
import Y.ACListenerS48S0100000_11;
import Y.ARunnableS347S0100000_11;
import android.content.Intent;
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
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.minigame.merge.miniapp.feedback.entrance.FAQActivity;
import com.minigame.merge.miniapp.feedback.entrance.vo.FeedbackParam;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class FAQActivity extends C0JHA implements C0JE3 {
    public static final /* synthetic */ int u = 0;
    public FeedbackParam f;
    public String g;
    public volatile String h;
    public AtomicBoolean i;
    public View k;
    public WebView l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f8299m;
    public WebSettings n;
    public C05HW o;
    public C493090JFg p;
    public boolean q;
    public String r;

    /* renamed from: t, reason: collision with root package name */
    public BdpAppContext f8300t;
    public final Object j = new Object();
    public boolean s = false;

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.mgl_i_slide_none, C496360JRv.LJIIJ());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.n.setJavaScriptEnabled(false);
        this.l.onPause();
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void startLoading() {
        this.k.setVisibility(4);
        this.l.setVisibility(4);
        this.o.setVisibility(4);
        this.s = false;
        this.p.setVisibility(0);
        this.p.a.LIZIZ();
    }

    @Override // X.C0JHA, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (getSupportFragmentManager().getBackStackEntryCount() != 1 && !this.q) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(this.l)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(this.l);
                return;
            } else {
                if (getSupportFragmentManager().popBackStackImmediate()) {
                    return;
                }
                finish();
                return;
            }
        }
        finish();
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        final String stringExtra = getIntent().getStringExtra("snapshot_file_path");
        if (stringExtra != null && !stringExtra.isEmpty()) {
            BdpPool.postIOQuickly(new Runnable() { // from class: X.0JE9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IOUtils.delete(new File(stringExtra));
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.f8299m, this.l);
        this.l.destroy();
        BdpAppContext bdpAppContext = this.f8300t;
        if (bdpAppContext != null) {
            ((AuthorizationService) bdpAppContext.getService(AuthorizationService.class)).getAuthorizeManager().removeInjectActivity(this);
        }
    }

    @Override // X.C0JHA, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        this.n.setJavaScriptEnabled(true);
        this.l.onResume();
        BdpAppContext bdpAppContext = this.f8300t;
        if (bdpAppContext != null) {
            ((AuthorizationService) bdpAppContext.getService(AuthorizationService.class)).getAuthorizeManager().setMInjectActivity(this);
        }
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.fee2.ent.faq", "com_minigame_merge_miniapp_feedback_entrance_FAQActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.mi.me.m.fee2.ent.faq", "com_minigame_merge_miniapp_feedback_entrance_FAQActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final String W3() {
        AtomicBoolean atomicBoolean;
        if (TextUtils.isEmpty(this.h) && (atomicBoolean = this.i) != null && atomicBoolean.get()) {
            synchronized (this.j) {
                if (TextUtils.isEmpty(this.h)) {
                    try {
                        this.j.wait(1500L);
                        return this.h;
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.ent.faq", "gopidsy", "java/lang/InterruptedException", ProfileManager.VERSION);
                        BdpLogger.e("tmg_FAQActivity", "", e);
                        return "";
                    }
                }
            }
        }
        return this.h;
    }

    public final void init() throws JSONException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), Integer.MIN_VALUE);
        getWindow().setStatusBarColor(ResUtils.getColor(R.color.__res_0x7f06134d));
        C492540JDd c492540JDd = new C492540JDd(this, new C492520JDb());
        c492540JDd.LIZIZ(true);
        c492540JDd.LIZ(true);
        this.k = findViewById(R.id.btt);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.q56), new ACListenerS48S0100000_11(this, 36));
        View viewFindViewById = findViewById(R.id.awo);
        viewFindViewById.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS48S0100000_11(this, 37));
        this.f8299m = (FrameLayout) findViewById(R.id.q2v);
        WebView webView = new WebView(this);
        this.l = webView;
        this.f8299m.addView(webView, 0, new ViewGroup.LayoutParams(-1, -1));
        C493090JFg c493090JFg = new C493090JFg(this);
        this.p = c493090JFg;
        this.f8299m.addView(c493090JFg, 1, new ViewGroup.LayoutParams(-1, -1));
        C05HW c05hw = new C05HW(this);
        this.o = c05hw;
        this.f8299m.addView(c05hw, 2, new ViewGroup.LayoutParams(-1, -1));
        WebView webView2 = this.l;
        final BdpAppContext bdpAppContext = this.f8300t;
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView2, new C0JS4(bdpAppContext) { // from class: X.0JRz
            public final boolean LIZ(WebView webView3, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("url: ");
                sb.append(str);
                BdpLogger.i("tmg_FAQActivity", StringBuilderCache.release(sb));
                if (!C495790JPq.LIZIZ(str) && !C0JTV.LIZIZ()) {
                    this.LIZIZ.Y3(1, str);
                    return true;
                }
                this.LIZIZ.r = str;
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
                    CatcherTrace.reportThrowable(th, "c.mi.me.m.fee2.ent.FAQActivity$2", "com_minigame_merge_miniapp_feedback_entrance_FAQActivity$2_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                    return false;
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedSslError(WebView webView3, SslErrorHandler sslErrorHandler, SslError sslError) {
                this.LIZIZ.X3(sslError.getUrl());
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView3, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                if (webResourceRequest.isForMainFrame()) {
                    this.LIZIZ.X3(webResourceRequest.getUrl().toString());
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedHttpError(WebView webView3, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (webResourceRequest.isForMainFrame()) {
                    this.LIZIZ.X3(webResourceRequest.getUrl().toString());
                }
            }

            public static boolean LIZIZ(C496400JRz c496400JRz, WebView webView3, String str) {
                if (C0WN4.LIZIZ(webView3, HostLancetType.SecLinkLancet)) {
                    return c496400JRz.LIZ(webView3, str);
                }
                if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
                    System.nanoTime();
                    boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView3, str);
                    System.nanoTime();
                    if (zShouldOverrideUrlLoading) {
                        return true;
                    }
                }
                return c496400JRz.LIZ(webView3, str);
            }

            public static boolean LIZJ(C496400JRz c496400JRz, WebView webView3, String str) {
                if (C0WN4.LIZIZ(webView3, HostLancetType.MultiPlatformLancet)) {
                    return LIZIZ(c496400JRz, webView3, str);
                }
                boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView3, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c496400JRz.getClass().getCanonicalName());
                sb.append("@");
                sb.append(c496400JRz.hashCode());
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
                return LIZIZ(c496400JRz, webView3, str);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView3, int i, String str, String str2) {
                this.LIZIZ.X3(str2);
            }
        });
        this.l.setWebChromeClient(new WebChromeClient() { // from class: X.0JE7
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
                if (fAQActivity.s) {
                    return;
                }
                fAQActivity.k.setVisibility(4);
                fAQActivity.o.setVisibility(4);
                fAQActivity.p.setVisibility(4);
                fAQActivity.p.a.LIZJ();
                fAQActivity.l.setVisibility(0);
            }
        });
        WebSettings settings = this.l.getSettings();
        this.n = settings;
        settings.setJavaScriptEnabled(true);
        this.n.setTextZoom(100);
        this.n.setUseWideViewPort(true);
        this.n.setLoadWithOverviewMode(true);
        this.n.setCacheMode(2);
        this.n.setSupportZoom(true);
        this.n.setBuiltInZoomControls(true);
        this.n.setDisplayZoomControls(false);
        BdpAppContext bdpAppContext2 = this.f8300t;
        if (bdpAppContext2 != null) {
            WebView webView3 = this.l;
            webView3.addJavascriptInterface(new C492720JDv(bdpAppContext2, webView3, this, this), "ttJSCore");
        }
        this.n.setAllowFileAccess(true);
        this.n.setJavaScriptCanOpenWindowsAutomatically(true);
        this.n.setLoadsImagesAutomatically(true);
        this.n.setDefaultTextEncodingName("utf-8");
        this.n.setDomStorageEnabled(true);
        this.o.setOnRetrySpanClickListener(new C05HY() { // from class: X.0JEB
            @Override // X.C05HY
            public final void onClick() {
                FAQActivity fAQActivity = this.LIZ;
                fAQActivity.startLoading();
                fAQActivity.l.reload();
            }
        });
        startLoading();
        BdpAppContext bdpAppContext3 = this.f8300t;
        if (bdpAppContext3 != null) {
            bdpAppContext3.addLifeObserver(new ILifecycleObserver() { // from class: X.0JE8
                @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
                public final void stateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        BdpLogger.i("tmg_FAQActivity", "finish because microgame restart");
                        this.a.finish();
                    }
                }
            });
        }
    }

    public final void X3(String str) {
        if (this.l != null && str.startsWith(this.r)) {
            if (!NetUtil.isNetworkAvailable(this)) {
                Y3(0, str);
            } else {
                Y3(1, str);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("key_unique_id", this.g);
        bundle.putParcelable("key_request_param", this.f);
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2572);
        overridePendingTransition(C496360JRv.LJIIIZ(), R.anim.minigame_microapp_i_stay_out);
        this.r = getIntent().getStringExtra("key_direct_url");
        this.q = getIntent().getBooleanExtra("key_is_user_func_feedback", false);
        HostAppInfoUtil.getHostApplication();
        C489180J0f.LIZ = new C489190J0g(C485420Iu1.LIZLLL(GameSettings.BDP_FEEDBACK_REPORT));
        if (bundle == null) {
            Intent intent = getIntent();
            if (intent != null) {
                this.g = intent.getStringExtra("key_unique_id");
                this.f = (FeedbackParam) intent.getParcelableExtra("key_request_param");
                this.f8300t = AppContextManager.getAppContextByUniqueId(this.g);
            }
        } else {
            this.f = (FeedbackParam) bundle.getParcelable("key_request_param");
            this.f8300t = AppContextManager.getAppContextByUniqueId(bundle.getString("key_unique_id"));
        }
        init();
        if (TextUtils.isEmpty(this.r)) {
            JSONObject jSONObjectLIZJ = C472780IZd.LIZJ(GameSettings.FEEDBACK_PAGE_LINK.toString());
            if (jSONObjectLIZJ != null) {
                if (this.q) {
                    C483410Iqm.LIZ().getClass();
                    this.r = jSONObjectLIZJ.optString("feature_feedback_page", "https://minigame.zijieapi.com/micro_game_feedback/feedback?id=96547");
                } else {
                    C483410Iqm.LIZ().getClass();
                    this.r = jSONObjectLIZJ.optString("report_feedback_list", "https://minigame.zijieapi.com/feedback/feedback/list");
                }
            } else {
                C483410Iqm.LIZ().getClass();
                this.r = "https://minigame.zijieapi.com/feedback/feedback/list";
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.l, this.r);
        if (this.f != null && this.f8300t != null) {
            this.i = new AtomicBoolean(true);
            BdpPool.execute(new ARunnableS347S0100000_11(this, 58));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void Y3(int i, String str) {
        this.k.setVisibility(0);
        this.l.setVisibility(4);
        this.p.setVisibility(4);
        this.p.a.LIZJ();
        this.o.setErrorCode(i);
        this.o.setVisibility(0);
        this.s = true;
        C473260IaP c473260IaP = new C473260IaP("mp_feedback_web_load_result", this.f8300t, null, null);
        c473260IaP.LIZ.kv("aid", HostAppInfoUtil.getInstance().getAppId());
        c473260IaP.LIZ.kv("app_name", HostAppInfoUtil.getInstance().getAppName());
        c473260IaP.LIZ.kv(Constants.EXTRA_KEY_APP_VERSION, HostAppInfoUtil.getInstance().getVersionCode());
        c473260IaP.LIZ.kv("error_code", Integer.valueOf(i));
        c473260IaP.LIZ.kv("load_result", Boolean.FALSE);
        c473260IaP.LIZ.kv("fail_url", str);
        c473260IaP.LIZ();
    }
}
