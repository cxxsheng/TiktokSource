package com.bytedance.sdk.account.twice_verify;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C811140Vl7;
import X.C817750Vvm;
import X.C817800Vvr;
import X.InterfaceC303130Bng;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.IBridgeAuthenticator;
import com.bytedance.sdk.bridge.auth.AbsBridgeAuthenticator;
import com.bytedance.sdk.bridge.js.JsBridgeManager;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes13.dex */
public class TwiceVerifyWebActivity extends AppCompatActivity {
    public static String e = "/passport/authentication/index/";
    public WebView a;
    public C817800Vvr b;
    public View c;
    public String d = "";

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        finish();
        InterfaceC303130Bng interfaceC303130Bng = C811140Vl7.LIZJ().LIZJ;
        if (interfaceC303130Bng != null) {
            interfaceC303130Bng.onError(2, "user close");
        }
    }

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

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.a = null;
        if (this.b != null) {
            C817800Vvr c817800Vvr = this.b;
            c817800Vvr.LIZIZ = null;
            if (c817800Vvr.LIZ != null) {
                JsBridgeManager.INSTANCE.unregisterJsBridgeWithWebView(c817800Vvr, c817800Vvr.LIZ);
            }
            this.b = null;
        }
        C811140Vl7.LIZJ().LIZJ = null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.ac.twice_verify.TwiceVerifyWebActivity", "com_bytedance_sdk_account_twice_verify_TwiceVerifyWebActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.sd.ac.twice_verify.TwiceVerifyWebActivity", "com_bytedance_sdk_account_twice_verify_TwiceVerifyWebActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        setFinishOnTouchOutside(false);
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getLayoutParams();
        layoutParams.gravity = 80;
        layoutParams.width = UIUtils.getScreenWidth(this);
        if (C811140Vl7.LIZJ().LIZLLL != null) {
            C811140Vl7.LIZJ().LIZLLL.getClass();
        }
        layoutParams.height = (int) UIUtils.dip2Px(this, 304.0f);
        if ("block-sms".equals(this.d)) {
            layoutParams.height = (int) UIUtils.dip2Px(this, 290.0f);
        } else if ("block-upsms".equals(this.d)) {
            layoutParams.height = (int) UIUtils.dip2Px(this, 304.0f);
        } else if ("block-password".equals(this.d)) {
            layoutParams.height = (int) UIUtils.dip2Px(this, 272.0f);
        }
        getWindowManager().updateViewLayout(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, layoutParams);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00c1);
        String strAddCommonParams = "";
        if (C811140Vl7.LIZJ().LIZIZ != null) {
            C811140Vl7.LIZJ().LIZIZ.showLoading("");
        }
        if (C817750Vvm.LIZJ == null) {
            synchronized (C817750Vvm.class) {
                if (C817750Vvm.LIZJ == null) {
                    C817750Vvm.LIZJ = new C817750Vvm();
                }
            }
        }
        C817750Vvm c817750Vvm = C817750Vvm.LIZJ;
        c817750Vvm.getClass();
        try {
            if (!c817750Vvm.LIZ) {
                IBridgeAuthenticator<String> jsBridgeAuthenticator = JsBridgeManager.INSTANCE.getJsBridgeAuthenticator();
                if (jsBridgeAuthenticator != null && (jsBridgeAuthenticator instanceof AbsBridgeAuthenticator)) {
                    ((AbsBridgeAuthenticator) jsBridgeAuthenticator).add(C817750Vvm.LIZ());
                }
                c817750Vvm.LIZ = true;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.sd.ac.twice_verify.js.TwiceVerifyBridgeAuthFilter", "addAuthFilterToChainInNeed", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        if (this.a == null) {
            WebView webView = (WebView) findViewById(R.id.webview);
            this.a = webView;
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
        }
        C811140Vl7.LIZJ().getClass();
        if (!TextUtils.isEmpty(null)) {
            C811140Vl7.LIZJ().getClass();
            e = null;
        }
        if (C811140Vl7.LIZJ().LIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C811140Vl7.LIZJ().LIZIZ.host());
            sb.append(e);
            strAddCommonParams = AppLog.addCommonParams(StringBuilderCache.release(sb), false);
        }
        StringBuilder sb2 = new StringBuilder(strAddCommonParams);
        String stringExtra = getIntent().getStringExtra("mobile");
        if (!TextUtils.isEmpty(stringExtra)) {
            sb2.append("&mobile=");
            sb2.append(stringExtra);
        }
        String stringExtra2 = getIntent().getStringExtra("decision_config");
        this.d = stringExtra2;
        if (!TextUtils.isEmpty(stringExtra2)) {
            sb2.append("&decision_config=");
            sb2.append(this.d);
        }
        if (this.b == null) {
            this.b = new C817800Vvr(this, this.a);
        }
        Serializable serializableExtra = getIntent().getSerializableExtra(MiPushMessage.KEY_EXTRA);
        if (serializableExtra != null && (serializableExtra instanceof Map)) {
            for (Map.Entry entry : ((Map) serializableExtra).entrySet()) {
                sb2.append("&");
                sb2.append((String) entry.getKey());
                sb2.append("=");
                sb2.append((String) entry.getValue());
            }
        }
        C811140Vl7.LIZJ().getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.a, sb2.toString());
        this.c = findViewById(R.id._0su_res_0x7f0aae6d);
        if (C811140Vl7.LIZJ().LIZLLL != null) {
            Drawable drawable = getResources().getDrawable(R.drawable.__res_0x7f0802fa);
            DrawableCompat.wrap(drawable);
            DrawableCompat.setTint(drawable, C811140Vl7.LIZJ().LIZLLL.LIZ);
            this.c.setBackgroundDrawable(drawable);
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
}
