package com.bytedance.bdturing.livedetect;

import X.AbstractC825440WJn;
import X.C0W8J;
import X.C0WL7;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C823620WCn;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.livedetect.TuringLiveDetectWebActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class TuringLiveDetectWebActivity extends AppCompatActivity implements View.OnClickListener {
    public WebView a;
    public TextView b;
    public String c;
    public boolean d;
    public long e;
    public long f;
    public final C823620WCn g = new WebChromeClient() { // from class: X.0WCn
        @Override // android.webkit.WebChromeClient
        public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            String strMessage;
            TuringLiveDetectWebActivity turingLiveDetectWebActivity = this.LIZ;
            turingLiveDetectWebActivity.getClass();
            if (C0WL7.LIZ().equals(turingLiveDetectWebActivity.c)) {
                TuringLiveDetectWebActivity turingLiveDetectWebActivity2 = this.LIZ;
                if (!turingLiveDetectWebActivity2.d) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    TuringLiveDetectWebActivity turingLiveDetectWebActivity3 = this.LIZ;
                    turingLiveDetectWebActivity2.f = jCurrentTimeMillis - turingLiveDetectWebActivity3.e;
                    if (consoleMessage != null) {
                        strMessage = consoleMessage.message();
                    } else {
                        strMessage = "";
                    }
                    turingLiveDetectWebActivity3.d = "loadProtocolSuc".equals(strMessage);
                }
            }
            return super.onConsoleMessage(consoleMessage);
        }
    };
    public final C0W8J h = new WebViewClient() { // from class: X.0W8J
        @Override // android.webkit.WebViewClient
        public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
        }

        @Override // android.webkit.WebViewClient
        public final void onLoadResource(WebView webView, String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoadResource:");
            sb.append(str);
            StringBuilderCache.release(sb);
            super.onLoadResource(webView, str);
        }

        public final WebResourceResponse LIZ(WebView webView, String str) {
            if (str.toLowerCase().contains("/favicon.ico")) {
                try {
                    return new WebResourceResponse("image/png", null, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.TuringLiveDetectWebActivity$2", "com_bytedance_bdturing_livedetect_TuringLiveDetectWebActivity$2__shouldInterceptRequest$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            TuringLiveDetectWebActivity turingLiveDetectWebActivity = this.LIZ;
            turingLiveDetectWebActivity.getClass();
            if (!C0WL7.LIZ().equals(turingLiveDetectWebActivity.c)) {
                TuringLiveDetectWebActivity turingLiveDetectWebActivity2 = this.LIZ;
                if (!turingLiveDetectWebActivity2.d) {
                    turingLiveDetectWebActivity2.d = true;
                    turingLiveDetectWebActivity2.f = System.currentTimeMillis() - this.LIZ.e;
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            if (!NetWorkMonitorGlobalConfig.isReady()) {
                return LIZ(webView, str);
            }
            InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str, null, webView, null, null, InterceptActionEnum.CONTINUE));
            if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
                return interceptContextOnShouldInterceptRequestUrl.getResponse();
            }
            if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
                throw interceptContextOnShouldInterceptRequestUrl.getException();
            }
            return LIZ(interceptContextOnShouldInterceptRequestUrl.getWebView(), interceptContextOnShouldInterceptRequestUrl.getRequest());
        }
    };

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdt.liv283.TuringLiveDetectWebActivity", "com_bytedance_bdturing_livedetect_TuringLiveDetectWebActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bdt.liv283.TuringLiveDetectWebActivity", "com_bytedance_bdturing_livedetect_TuringLiveDetectWebActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        int i;
        super.onDestroy();
        if (C0WL7.LIZ().equals(this.c)) {
            boolean z = this.d;
            long j = this.f;
            AbstractC825440WJn request = LiveDetectService.getInstance().getRequest();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", "live_agreement_load_result");
                jSONObject.put("duration", j);
                if (z) {
                    i = 0;
                } else {
                    i = 1;
                }
                jSONObject.put("result", i);
                EventReport.onEvent("turing_verify_sdk", jSONObject, request);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "agreementPageLoadResult", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void com_bytedance_bdturing_livedetect_TuringLiveDetectWebActivity__onClick$___twin___(View view) {
        if (view.getId() == R.id.iv_back) {
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            W3(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            W3(this, view);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0177);
        this.d = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.iv_back), this);
        this.b = (TextView) findViewById(R.id.tv_title);
        WebView webView = (WebView) findViewById(R.id._49p_res_0x7f0aca4c);
        this.a = webView;
        WebSettings settings = webView.getSettings();
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setSupportZoom(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowFileAccess(false);
        settings.setLoadsImagesAutomatically(true);
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("utf-8");
        settings.setCacheMode(2);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setTextZoom(100);
        try {
            this.a.setOverScrollMode(2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdt.liv283.TuringLiveDetectWebActivity", "inv", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        this.a.setScrollContainer(false);
        this.a.setHorizontalScrollBarEnabled(false);
        this.a.setVerticalScrollBarEnabled(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(this.a, this.h);
        this.a.setWebChromeClient(this.g);
        this.c = getIntent().getStringExtra("url");
        this.b.setText(getIntent().getStringExtra(MiPushMessage.KEY_TITLE));
        String str = this.c;
        if (!TextUtils.isEmpty(str) && (C0WL7.LIZ().equals(str) || C0WL7.LIZIZ().equals(str))) {
            this.e = System.currentTimeMillis();
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.a, this.c);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, "illegal params error", 0));
            finish();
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

    public static void W3(TuringLiveDetectWebActivity turingLiveDetectWebActivity, View view) {
        String simpleName;
        turingLiveDetectWebActivity.com_bytedance_bdturing_livedetect_TuringLiveDetectWebActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(turingLiveDetectWebActivity.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.TuringLiveDetectWebActivity", "com_bytedance_bdturing_livedetect_TuringLiveDetectWebActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void X3(Activity activity, String str, String str2) {
        Intent intent = new Intent(activity, (Class<?>) TuringLiveDetectWebActivity.class);
        intent.putExtra("url", str);
        intent.putExtra(MiPushMessage.KEY_TITLE, str2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }
}
