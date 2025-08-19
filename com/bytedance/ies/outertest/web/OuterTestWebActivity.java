package com.bytedance.ies.outertest.web;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C12HK;
import X.C12HV;
import X.C19769412Gj;
import X.C19769512Gk;
import X.C19770212Gr;
import X.InterfaceC19768712Gc;
import X.RunnableC1882600yyt;
import android.content.res.Configuration;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS14S0010000_3;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class OuterTestWebActivity extends AppCompatActivity {

    /* renamed from: m, reason: collision with root package name */
    public static final HashSet<String> f7596m;
    public int b;
    public boolean d;
    public View e;
    public boolean f;
    public int g;
    public final C12HV h;
    public final TransmitHandler i;
    public final Function0<Unit> j;
    public JsBridge2 k;
    public HashMap l;
    public String a = "";
    public String c = "";

    public final View _$_findCachedViewById(int i) {
        if (this.l == null) {
            this.l = new HashMap();
        }
        View view = (View) this.l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.l.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        C19770212Gr.LIZ(hashSet, AFLambdaS397S0000000_39.get$arr$(181));
        f7596m = hashSet;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((WebView) _$_findCachedViewById(R.id.web_view)).onPause();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 128);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        X3(true);
    }

    public OuterTestWebActivity() {
        C12HK c12hkLIZJ;
        InterfaceC19768712Gc interfaceC19768712GcLIZ = C19769512Gk.LIZ();
        if (interfaceC19768712GcLIZ != null) {
            c12hkLIZJ = interfaceC19768712GcLIZ.LIZJ();
        } else {
            c12hkLIZJ = null;
        }
        this.h = c12hkLIZJ;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OuterTestWebActivity_<init>_handler");
        this.i = transmitHandler;
        this.j = new ALambdaS870S0100000_39(this, 381);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0yyt] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0yyt] */
    public final void W3() {
        TransmitHandler transmitHandler = this.i;
        Function0<Unit> runnableC1882600yyt = this.j;
        if (runnableC1882600yyt != null) {
            runnableC1882600yyt = new RunnableC1882600yyt(runnableC1882600yyt);
        }
        QmiHandler.removeCallbacks2(transmitHandler, (Runnable) runnableC1882600yyt);
        TransmitHandler transmitHandler2 = this.i;
        Function0<Unit> runnableC1882600yyt2 = this.j;
        if (runnableC1882600yyt2 != null) {
            runnableC1882600yyt2 = new RunnableC1882600yyt(runnableC1882600yyt2);
        }
        transmitHandler2.postDelayed((Runnable) runnableC1882600yyt2, 500L);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (this.g == 1) {
            finish();
        } else if (_$_findCachedViewById(R.id.web_view) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack((WebView) _$_findCachedViewById(R.id.web_view))) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack((WebView) _$_findCachedViewById(R.id.web_view));
        } else {
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        ((WebView) _$_findCachedViewById(R.id.web_view)).onResume();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        X3(false);
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.out.web.OuterTestWebActivity", "com_bytedance_ies_outertest_web_OuterTestWebActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.out.web.OuterTestWebActivity", "com_bytedance_ies_outertest_web_OuterTestWebActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0yyt] */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        TransmitHandler transmitHandler = this.i;
        Function0<Unit> runnableC1882600yyt = this.j;
        if (runnableC1882600yyt != null) {
            runnableC1882600yyt = new RunnableC1882600yyt(runnableC1882600yyt);
        }
        QmiHandler.removeCallbacks2(transmitHandler, (Runnable) runnableC1882600yyt);
        JsBridge2 jsBridge2 = this.k;
        if (jsBridge2 != null) {
            jsBridge2.release();
        }
        WebView webView = (WebView) _$_findCachedViewById(R.id.web_view);
        if (webView != null) {
            ViewParent parent = webView.getParent();
            if (parent != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, webView);
            }
            webView.stopLoading();
            WebSettings settings = webView.getSettings();
            Intrinsics.checkExpressionValueIsNotNull(settings, "it.settings");
            settings.setJavaScriptEnabled(false);
            webView.clearHistory();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(webView);
            webView.destroy();
        }
        super.onDestroy();
    }

    public final void X3(boolean z) {
        C19769412Gj.LIZIZ("outertest_jsb_call", "outertest_web_page_event", null, null, String.valueOf(z), 12);
        JSONObject jSONObject = new JSONObject();
        C19770212Gr.LIZ(jSONObject, new ALambdaS14S0010000_3(z, 4));
        JsBridge2 jsBridge2 = this.k;
        if (jsBridge2 != null) {
            jsBridge2.LJI("outertest_web_page_event", jSONObject);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, configuration);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.out.web.OuterTestWebActivity", "INVOKESPECIAL_com_bytedance_ies_outertest_web_OuterTestWebActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0493  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1181
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.outertest.web.OuterTestWebActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), OuterTestWebActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
