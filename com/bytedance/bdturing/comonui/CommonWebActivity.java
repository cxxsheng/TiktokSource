package com.bytedance.bdturing.comonui;

import O.O;
import X.C0WBE;
import X.C0WBV;
import X.C0WCC;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C823650WCq;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.TuringVerifyWebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class CommonWebActivity extends AppCompatActivity implements View.OnClickListener {
    public static final /* synthetic */ int g = 0;
    public View a;
    public String b;
    public String c;
    public TuringVerifyWebView d;
    public String e = "";
    public final C823650WCq f = new C0WCC() { // from class: X.0WCq
        @Override // X.C0WCC
        public final void LIZJ() {
            this.LIZ.closePage();
        }

        @Override // X.C0WCC
        public final void LJII() throws JSONException {
            TuringVerifyWebView turingVerifyWebView = this.LIZ.d;
            if (turingVerifyWebView != null) {
                turingVerifyWebView.LJII();
            }
        }

        @Override // X.C0WCC
        public final void LJIIL(String str) {
            this.LIZ.e = str;
        }
    };

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        closePage();
    }

    public final void closePage() {
        Intent intent = new Intent();
        intent.putExtra("web_result", this.e);
        setResult(1, intent);
        finish();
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
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        String str = this.e;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "common_web_close");
            jSONObject.put("custom", O.C("webResult=", str));
            EventReport.onEvent("turing_verify_sdk", jSONObject, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "commonWebClose", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdt.comonui.CommonWebActivity", "com_bytedance_bdturing_comonui_CommonWebActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bdt.comonui.CommonWebActivity", "com_bytedance_bdturing_comonui_CommonWebActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void com_bytedance_bdturing_comonui_CommonWebActivity__onClick$___twin___(View view) {
        if (view.getId() == R.id.iv_back) {
            closePage();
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
        int i;
        String str;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0174);
        this.b = getIntent().getStringExtra(MiPushMessage.KEY_TITLE);
        String stringExtra = getIntent().getStringExtra("url");
        this.c = stringExtra;
        String str2 = this.b;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "common_web_show");
            jSONObject.put("custom", O.C("title:", str2, ";url:", stringExtra));
            EventReport.onEvent("turing_verify_sdk", jSONObject, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "commonWebShow", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        View viewFindViewById = findViewById(R.id.wd4);
        this.a = viewFindViewById;
        if (TextUtils.isEmpty(this.b)) {
            i = 8;
        } else {
            i = 0;
        }
        viewFindViewById.setVisibility(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.iv_back), this);
        TextView textView = (TextView) findViewById(R.id.tv_title);
        if (!TextUtils.isEmpty(this.b)) {
            str = this.b;
        } else {
            str = "";
        }
        textView.setText(str);
        this.d = (TuringVerifyWebView) findViewById(R.id._497_res_0x7f0aca5f);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.d.LJI(new C0WBE() { // from class: X.0WBZ
            @Override // X.C0WBE
            public final void LJJLL() throws JSONException {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("key", "common_web_load_success");
                    jSONObject2.put("duration", jCurrentTimeMillis2);
                    EventReport.onEvent("turing_verify_sdk", jSONObject2, null);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.bdt.EventReport", "commonWebLoadSuccess", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }

            @Override // X.C0WBE
            public final void LJJLIIIJLLLLLLLZ(int i2, String str3) throws JSONException {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("key", "common_web_load_fail");
                    jSONObject2.put("custom", "errorCode:" + i2 + ";errorMessage:" + str3);
                    EventReport.onEvent("turing_verify_sdk", jSONObject2, null);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.bdt.EventReport", "commonWebLoadFail", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }

            @Override // X.C0WBE
            public final void LIZ(int i2, String str3, String str4) throws JSONException {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("key", "common_web_error");
                    jSONObject2.put("custom", O.C("errorCode:", Integer.valueOf(i2), ";errorMessage:", str4, ";url=", str3));
                    EventReport.onEvent("turing_verify_sdk", jSONObject2, null);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.bdt.EventReport", "commonWebError", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        }, false, null);
        new C0WBV(this.f, this.d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.d, this.c);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void W3(CommonWebActivity commonWebActivity, View view) {
        String simpleName;
        commonWebActivity.com_bytedance_bdturing_comonui_CommonWebActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(commonWebActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bdt.comonui.CommonWebActivity", "com_bytedance_bdturing_comonui_CommonWebActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
