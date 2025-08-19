package com.bytedance.bdturing.comonui;

import O.O;
import X.AbstractC825440WJn;
import X.ActivityC826010WLs;
import X.C08NZ;
import X.C0WBE;
import X.C0WBQ;
import X.C0WBV;
import X.C0WC0;
import X.C0WCC;
import X.C0WJB;
import X.C0WJP;
import X.C0WJS;
import X.C0WJV;
import X.C0WJY;
import X.C0WK6;
import X.C0WM7;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C296590Bd8;
import X.C825370WJg;
import X.C825590WKc;
import X.C825650WKi;
import X.C825670WKk;
import X.ComponentCallbacksC823540WCf;
import android.content.ComponentCallbacks;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.TuringVerifyWebView;
import com.bytedance.bdturing.comonui.CommonWebActivity;
import com.bytedance.bdturing.comonui.VerifyConfirmDialogActivity;
import com.bytedance.bdturing.livedetect.pty.TuringPTYManager;
import com.bytedance.bdturing.setting.DefaultSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class VerifyConfirmDialogActivity extends ActivityC826010WLs implements C0WM7 {
    public static int p = 3;
    public PermissionAlertDialog d;
    public boolean e;
    public C0WK6 f;
    public C0WBV g;
    public TuringVerifyWebView h;
    public CardView i;
    public boolean j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final C0WJP f7451m = new C0WCC() { // from class: X.0WJP
        @Override // X.C0WCC
        public final void LIZJ() {
            this.LIZ.finish();
        }

        @Override // X.C0WCC
        public final void LJII() throws JSONException {
            TuringVerifyWebView turingVerifyWebView = this.LIZ.h;
            if (turingVerifyWebView != null) {
                turingVerifyWebView.LJII();
            }
        }

        @Override // X.C0WCC
        public final void LJIILIIL(String str, String str2) {
            if (!TextUtils.isEmpty(str2)) {
                VerifyConfirmDialogActivity verifyConfirmDialogActivity = this.LIZ;
                Intent intent = new Intent(verifyConfirmDialogActivity, (Class<?>) CommonWebActivity.class);
                intent.putExtra("url", str2);
                intent.putExtra(MiPushMessage.KEY_TITLE, str);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(verifyConfirmDialogActivity, intent, 9999);
            }
        }

        @Override // X.C0WCC
        public final void LJIILLIIL(int i, String str) {
            VerifyConfirmDialogActivity verifyConfirmDialogActivity = this.LIZ;
            verifyConfirmDialogActivity.l = str;
            if (i == 0 && verifyConfirmDialogActivity.Y3()) {
                verifyConfirmDialogActivity.W3(verifyConfirmDialogActivity);
            } else {
                VerifyConfirmDialogActivity.p = i;
                verifyConfirmDialogActivity.finish();
            }
        }

        @Override // X.C0WCC
        public final void LJIIIIZZ(int i, int i2, final boolean z) {
            int i3;
            int i4;
            final int i5 = i2;
            final int i6 = i;
            final VerifyConfirmDialogActivity verifyConfirmDialogActivity = this.LIZ;
            if (!verifyConfirmDialogActivity.j) {
                if (z) {
                    Point pointLJI = C0WJV.LJI(verifyConfirmDialogActivity);
                    i6 = pointLJI.x;
                    i5 = pointLJI.y;
                }
                final ViewGroup.LayoutParams layoutParams = verifyConfirmDialogActivity.h.getLayoutParams();
                if (verifyConfirmDialogActivity.k && (i3 = layoutParams.width) > 0 && (i4 = layoutParams.height) > 0) {
                    verifyConfirmDialogActivity.h.LJIIIZ(i6, i5, i3, i4);
                    verifyConfirmDialogActivity.k = false;
                } else {
                    TimonTransmit.android_view_View_post(verifyConfirmDialogActivity.h, new Runnable() { // from class: X.0WJQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            CardView cardView;
                            VerifyConfirmDialogActivity verifyConfirmDialogActivity2 = verifyConfirmDialogActivity;
                            if (!verifyConfirmDialogActivity2.j && verifyConfirmDialogActivity2.h != null) {
                                TimonTransmit.android_app_Activity_runOnUiThread(verifyConfirmDialogActivity2, new C0WJR(verifyConfirmDialogActivity2));
                                if (z && (cardView = verifyConfirmDialogActivity.i) != null) {
                                    cardView.setRadius(0.0f);
                                }
                                ViewGroup.LayoutParams layoutParams2 = layoutParams;
                                layoutParams2.width = i6;
                                layoutParams2.height = i5;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(verifyConfirmDialogActivity.h, layoutParams2);
                                verifyConfirmDialogActivity.h.setVisibility(0);
                            }
                        }
                    });
                }
            }
        }
    };
    public int n = -1;
    public final ComponentCallbacksC823540WCf o = new ComponentCallbacks() { // from class: X.0WCf
        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration configuration) throws JSONException {
            int i = configuration.orientation;
            int i2 = 2;
            if (i != 1 && i != 2 && i != this.a.n) {
                return;
            }
            this.a.n = i;
            if (i != 1) {
                i2 = 1;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("orientation", i2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.comonui.VerifyConfirmDialogActivity$5", "ocon22cha1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            String strLIZIZ = C0WC0.LIZIZ("bytedcert.orientation_changing", jSONObject, "bytedcert.orientation_changing");
            VerifyConfirmDialogActivity verifyConfirmDialogActivity = this.a;
            verifyConfirmDialogActivity.k = true;
            C0WBV c0wbv = verifyConfirmDialogActivity.g;
            if (c0wbv != null) {
                c0wbv.LIZ(strLIZIZ);
            }
            EventReport.LJJIZ(i2, this.a.f);
        }
    };

    public final boolean Y3() {
        AbstractC825440WJn abstractC825440WJn;
        C0WK6 c0wk6 = this.f;
        if ((c0wk6 != null && (abstractC825440WJn = c0wk6.LJIILL) != null && (abstractC825440WJn instanceof C825370WJg)) || Z3()) {
            return true;
        }
        return false;
    }

    public final boolean Z3() {
        C0WK6 c0wk6 = this.f;
        if (c0wk6 != null && c0wk6.LJIIJJI == ImSdkSlowDbOpCostLimitSettings.DEFAULT && "live_h5".equals(c0wk6.LJIIL)) {
            return true;
        }
        return false;
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        PermissionAlertDialog permissionAlertDialog = this.d;
        if (permissionAlertDialog != null) {
            permissionAlertDialog.dismiss();
            this.d = null;
        }
        overridePendingTransition(0, 0);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (this.f == null || !Y3() || this.f.LIZIZ()) {
            p = 3;
            super.onBackPressed();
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

    @Override // X.ActivityC826010WLs, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdt.comonui.VerifyConfirmDialogActivity", "com_bytedance_bdturing_comonui_VerifyConfirmDialogActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bdt.comonui.VerifyConfirmDialogActivity", "com_bytedance_bdturing_comonui_VerifyConfirmDialogActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0WM7
    public final void l3() throws JSONException {
        EventReport.LIZ(4, this.f);
        EventReport.LJIILLIIL(false, this.f);
        String string = getString(R.string.__res_0x7f118d68);
        String string2 = getString(R.string.__res_0x7f118d65);
        C296590Bd8 c296590Bd8 = new C296590Bd8();
        c296590Bd8.LIZ = string;
        c296590Bd8.LIZIZ = string2;
        c296590Bd8.LIZJ = getString(R.string.__res_0x7f118d66);
        c296590Bd8.LIZLLL = getString(R.string.__res_0x7f118d67);
        PermissionAlertDialog permissionAlertDialog = new PermissionAlertDialog(this, c296590Bd8, false, new C08NZ() { // from class: X.0WJX
            @Override // X.C08NZ
            public final void LIZ() {
                VerifyConfirmDialogActivity.p = 5;
                this.LIZ.finish();
            }

            @Override // X.C08NZ
            public final void onCancel() {
                VerifyConfirmDialogActivity.p = 5;
                this.LIZ.finish();
            }

            @Override // X.C08NZ
            public final void LIZIZ() {
                this.LIZ.d.dismiss();
                VerifyConfirmDialogActivity verifyConfirmDialogActivity = this.LIZ;
                verifyConfirmDialogActivity.getClass();
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", verifyConfirmDialogActivity.getPackageName(), null));
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(verifyConfirmDialogActivity, intent, 1);
            }
        });
        this.d = permissionAlertDialog;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(permissionAlertDialog);
    }

    @Override // X.ActivityC826010WLs, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        AbstractC825440WJn abstractC825440WJn;
        super.onDestroy();
        int i = p;
        C0WK6 c0wk6 = this.f;
        String str = this.l;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "confirm_dialog_close");
            jSONObject.put("result", i);
            jSONObject.put("custom", O.C("url=", str));
            EventReport.onEvent("turing_verify_sdk", jSONObject, c0wk6);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "confirmDialogClose", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.j = true;
        int i2 = p;
        String str2 = this.l;
        C0WK6 c0wk62 = this.f;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("key", "confirm_result");
            jSONObject2.put("result", i2);
            jSONObject2.put("custom", str2);
            EventReport.onEvent("turing_verify_sdk", jSONObject2, c0wk62);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bdt.EventReport", "confirmResult", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        C0WJY c0wjy = C0WBQ.LIZ.LJ;
        if (c0wjy != null) {
            if (i2 == 0) {
                if (Z3() && TextUtils.isEmpty(str2)) {
                    C0WJB c0wjb = c0wjy.LIZIZ;
                    if (c0wjb != null) {
                        c0wjb.LIZ(2, null);
                    }
                    c0wjy.LIZJ.LJ = null;
                    return;
                }
                AbstractC825440WJn abstractC825440WJn2 = c0wjy.LIZ;
                abstractC825440WJn2.LJII = true;
                abstractC825440WJn2.LJIILIIL = str2;
                C825670WKk c825670WKk = c0wjy.LIZJ;
                C0WK6 c0wk63 = c825670WKk.LJFF;
                if (c0wk63 != null && (abstractC825440WJn = c0wk63.LJIILL) != null) {
                    abstractC825440WJn.LJII = true;
                }
                c825670WKk.LJ(abstractC825440WJn2, c0wjy.LIZIZ);
                c0wjy.LIZJ.LJ = null;
                return;
            }
            if (i2 == 2) {
                if (Z3()) {
                    C0WJB c0wjb2 = c0wjy.LIZIZ;
                    if (c0wjb2 != null) {
                        c0wjb2.LIZ(2, null);
                    }
                    c0wjy.LIZJ.LJ = null;
                    return;
                }
                c0wjy.LIZJ.LJ(c0wjy.LIZ, c0wjy.LIZIZ);
                c0wjy.LIZJ.LJ = null;
                return;
            }
            C0WJB c0wjb3 = c0wjy.LIZIZ;
            if (c0wjb3 != null) {
                c0wjb3.LIZ(2, null);
            }
            c0wjy.LIZJ.LJ = null;
        }
    }

    @Override // X.C0WM7
    public final void LLILIL(int i) throws JSONException {
        int i2;
        if (i == 2) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        EventReport.LIZ(i2, this.f);
        EventReport.LJIILLIIL(true, this.f);
        p = 0;
        finish();
    }

    @Override // X.C0WM7
    public final void onDenied(int i) throws JSONException {
        if (this.e) {
            return;
        }
        int i2 = 2;
        if (i == 1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, getString(R.string.__res_0x7f11b404), 0));
        } else {
            if (i == 2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, getString(R.string.__res_0x7f11b405), 0));
            } else if (i == 2) {
            }
            i2 = 3;
        }
        EventReport.LIZ(i2, this.f);
        p = 5;
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        String region;
        String strOptString;
        String string;
        JSONObject jSONObjectOptJSONObject;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d05a3);
        C825670WKk c825670WKk = C0WBQ.LIZ;
        this.f = c825670WKk.LJFF;
        String strOptString2 = null;
        if (Y3()) {
            TuringPTYManager.LIZIZ().LIZLLL(getApplicationContext(), null, VerifyConfirmDialogActivity.class.getName());
            TuringPTYManager.LIZIZ().LJI();
            boolean zLJFF = TuringPTYManager.LIZIZ().LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initPTYInNeed:success=");
            sb.append(zLJFF);
            StringBuilderCache.release(sb);
            EventReport.LJIIJJI(getClass().getName(), zLJFF);
            EventReport.LJFF(zLJFF, this.f);
        } else {
            EventReport.LJFF(true, this.f);
        }
        this.h = (TuringVerifyWebView) findViewById(R.id._3_e_res_0x7f0ac492);
        this.i = (CardView) findViewById(R.id.z4__res_0x7f0aaa03);
        this.b = (ImageView) findViewById(R.id.loading);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.h.LJI(new C0WBE() { // from class: X.0WBa
            @Override // X.C0WBE
            public final void LJJLL() throws JSONException {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                C0WK6 c0wk6 = this.LIZIZ.f;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", "confirm_dialog_load_success");
                    jSONObject.put("duration", jCurrentTimeMillis2);
                    EventReport.onEvent("turing_verify_sdk", jSONObject, c0wk6);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "confirmDialogLoadSuccess", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            @Override // X.C0WBE
            public final void LJJLIIIJLLLLLLLZ(int i, String str) throws JSONException {
                C0WK6 c0wk6 = this.LIZIZ.f;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", "confirm_dialog_load_fail");
                    jSONObject.put("custom", "errorCode:" + i + ";errorMessage:" + str);
                    EventReport.onEvent("turing_verify_sdk", jSONObject, c0wk6);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "confirmDialogLoadFail", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                VerifyConfirmDialogActivity.p = 2;
                this.LIZIZ.finish();
            }

            @Override // X.C0WBE
            public final void LIZ(int i, String str, String str2) throws JSONException {
                C0WK6 c0wk6 = this.LIZIZ.f;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", "confirm_dialog_error");
                    jSONObject.put("custom", O.C("errorCode:", Integer.valueOf(i), ";errorMessage:", str2, ";url=", str));
                    EventReport.onEvent("turing_verify_sdk", jSONObject, c0wk6);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "confirmDialogError", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }, true, this.f);
        this.g = new C0WBV(this.f7451m, this.h);
        BdTuringConfig bdTuringConfig = c825670WKk.LIZ;
        String str = "";
        if (bdTuringConfig == null) {
            region = "";
        } else {
            region = bdTuringConfig.getRegionType().getName();
        }
        StringBuilder sb2 = new StringBuilder();
        C825650WKi c825650WKi = C825650WKi.LIZ;
        Intrinsics.checkNotNullParameter(region, "region");
        JSONObject jSONObjectOptJSONObject2 = C825650WKi.LJ("common").optJSONObject("popup_url");
        if (jSONObjectOptJSONObject2 != null) {
            strOptString = jSONObjectOptJSONObject2.optString(region);
        } else {
            strOptString = null;
        }
        if (TextUtils.isEmpty(strOptString)) {
            JSONObject jSONObjectOptJSONObject3 = DefaultSettings.LIZIZ.optJSONObject("common");
            if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("popup_url")) != null) {
                strOptString2 = jSONObjectOptJSONObject.optString(region);
            }
            strOptString = strOptString2;
        }
        C0WK6 c0wk6 = this.f;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "pop_h5_url");
            jSONObject.put("custom", "popupUrl:" + strOptString + ";region:" + region);
            EventReport.onEvent("turing_verify_sdk", jSONObject, c0wk6);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "popH5Url", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (TextUtils.isEmpty(strOptString)) {
            string = sb2.toString();
        } else {
            C825650WKi c825650WKi2 = C825650WKi.LIZ;
            String strLIZLLL = C825650WKi.LIZLLL("verify");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strOptString);
            sb3.append("?");
            sb2.append(StringBuilderCache.release(sb3));
            C0WJV.LIZ(sb2, strLIZLLL);
            C825590WKc.LIZ(this, sb2);
            C0WJV.LIZIZ(sb2, 1, "use_dialog_size_v2");
            C0WK6 c0wk62 = this.f;
            if (c0wk62 != null) {
                str = c0wk62.LJIILJJIL;
            }
            C0WJV.LIZJ(sb2, "verify_data", str);
            string = sb2.toString();
        }
        if (TextUtils.isEmpty(string)) {
            finish();
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.h, string);
            TimonTransmit.android_app_Activity_runOnUiThread(this, new C0WJS(this));
        }
        registerComponentCallbacks(this.o);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        if (1 == i) {
            if (ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") == 0) {
                p = 0;
                finish();
            } else {
                this.e = true;
                ActivityCompat.requestPermissions(this, new String[]{"android.permission.CAMERA"}, 1);
            }
        } else if (i == 9999 && intent != null) {
            String stringExtra = intent.getStringExtra("web_result");
            if (!TextUtils.isEmpty(stringExtra)) {
                try {
                    String strLIZIZ = C0WC0.LIZIZ("bytedcert.new_web_result", new JSONObject(stringExtra), "bytedcert.new_web_result");
                    C0WBV c0wbv = this.g;
                    if (c0wbv != null) {
                        c0wbv.LIZ(strLIZIZ);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdt.comonui.VerifyConfirmDialogActivity", "sendResultDataToWeb", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
