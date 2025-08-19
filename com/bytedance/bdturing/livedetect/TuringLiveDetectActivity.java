package com.bytedance.bdturing.livedetect;

import X.AbstractC825440WJn;
import X.ActivityC826010WLs;
import X.C08NZ;
import X.C0QF1;
import X.C0WL7;
import X.C0WM1;
import X.C0WM4;
import X.C0WM9;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C296590Bd8;
import X.C825650WKi;
import X.C826040WLv;
import android.app.AlertDialog;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.comonui.TuringAlertDialog;
import com.bytedance.bdturing.livedetect.TuringLiveDetectActivity;
import com.bytedance.bdturing.livedetect.TuringLiveDetectWebActivity;
import com.bytedance.bdturing.livedetect.pty.TuringPTYManager;
import com.bytedance.bdturing.livedetect.view.LiveDetectView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class TuringLiveDetectActivity extends ActivityC826010WLs {
    public static final /* synthetic */ int y = 0;
    public boolean d;
    public TransmitHandler e;
    public LiveDetectView f;
    public TextView g;
    public TextView h;
    public TextView i;
    public long j;

    /* renamed from: m, reason: collision with root package name */
    public TextView f7452m;
    public String n;
    public String o;
    public String p;
    public TuringAlertDialog q;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public long f7453t;
    public AbstractC825440WJn v;
    public Map<Integer, String> k = new HashMap();
    public int l = 1;
    public boolean r = false;
    public int u = 0;
    public final C0WM1 w = new C0WM1(this);
    public final C0WM4 x = new C0WM4(this);

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (C0WL7.LJ()) {
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.r) {
            return;
        }
        this.f.LJIIIIZZ();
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
                CatcherTrace.reportThrowable(th, "c.b.bdt.liv283.TuringLiveDetectActivity", "com_bytedance_bdturing_livedetect_TuringLiveDetectActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bdt.liv283.TuringLiveDetectActivity", "com_bytedance_bdturing_livedetect_TuringLiveDetectActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void c4() throws JSONException {
        TuringAlertDialog turingAlertDialog = this.q;
        if (turingAlertDialog != null) {
            turingAlertDialog.dismiss();
        }
        String string = getString(R.string.__res_0x7f11b424);
        String string2 = getString(R.string.__res_0x7f11b423);
        C296590Bd8 c296590Bd8 = new C296590Bd8();
        c296590Bd8.LIZ = string;
        c296590Bd8.LIZIZ = string2;
        c296590Bd8.LIZJ = getString(R.string.__res_0x7f11b425);
        c296590Bd8.LIZLLL = getString(R.string.__res_0x7f11b426);
        TuringAlertDialog turingAlertDialog2 = new TuringAlertDialog(this, c296590Bd8, false, new C08NZ() { // from class: X.0WLZ
            @Override // X.C08NZ
            public final void LIZ() throws JSONException {
                EventReport.LJIIZILJ(1, 1, this.LIZ.v);
                this.LIZ.finish();
            }

            @Override // X.C08NZ
            public final void onCancel() throws JSONException {
                EventReport.LJIIZILJ(1, 3, this.LIZ.v);
                this.LIZ.finish();
            }

            @Override // X.C08NZ
            public final void LIZIZ() throws JSONException {
                TuringAlertDialog turingAlertDialog3 = this.LIZ.q;
                if (turingAlertDialog3 != null) {
                    turingAlertDialog3.dismiss();
                }
                EventReport.LJIIZILJ(1, 2, this.LIZ.v);
                this.LIZ.Y3();
            }
        });
        this.q = turingAlertDialog2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(turingAlertDialog2);
        EventReport.LJIIZILJ(1, 0, this.v);
    }

    public final void j4() throws JSONException {
        this.s = System.currentTimeMillis();
        this.r = false;
        AbstractC825440WJn abstractC825440WJn = this.v;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "turing_live_detect_start");
            EventReport.onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "LiveStartDetect", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.screenBrightness = 1.0f;
        window.setAttributes(attributes);
        h4((String) ((HashMap) this.k).get(20));
        this.f.LJII();
    }

    @Override // X.ActivityC826010WLs, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        this.d = true;
        TuringAlertDialog turingAlertDialog = this.q;
        if (turingAlertDialog != null && turingAlertDialog.isShowing()) {
            this.q.dismiss();
            this.q = null;
        }
        LiveDetectView liveDetectView = this.f;
        if (liveDetectView != null) {
            liveDetectView.LJFF();
        }
        QmiHandler.removeCallbacksAndMessages2(this.e, null);
        this.e = null;
        EventReport.LJIL(this.l, this.v, getClass().getName());
        int i = this.l;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f7453t;
        AbstractC825440WJn abstractC825440WJn = this.v;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "live_detect_result");
            jSONObject.put("result", i);
            jSONObject.put("duration", jCurrentTimeMillis);
            EventReport.onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "liveDetectResult", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LiveDetectService.getInstance().onResult(this.l, null);
        this.v = null;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (!this.r) {
            LiveDetectView liveDetectView = this.f;
            if (liveDetectView.d.get() == 3) {
                if (!liveDetectView.a.isAvailable()) {
                    liveDetectView.d.set(1);
                    return;
                }
                liveDetectView.g.LIZ();
                liveDetectView.d.set(2);
                liveDetectView.LIZJ(liveDetectView.d.get());
                liveDetectView.b.LJI();
            }
        }
    }

    public final void Y3() throws JSONException {
        AbstractC825440WJn abstractC825440WJn = this.v;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "turing_live_start_create_session");
            if (!TextUtils.isEmpty("mDecisionDetail:")) {
                jSONObject.put("custom", "mDecisionDetail:");
            }
            EventReport.onEvent("turing_verify_sdk", jSONObject, abstractC825440WJn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "startCreateSession", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (TextUtils.isEmpty(this.n)) {
            finish();
            return;
        }
        try {
            X3();
            AlertDialog alertDialogCreate = new AlertDialog.Builder(this).create();
            this.c = alertDialogCreate;
            alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable());
            this.c.setCanceledOnTouchOutside(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.c);
            this.c.setContentView(R.layout.__res_0x7f0d43c5);
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setDuration(1000L);
            rotateAnimation.setRepeatCount(-1);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            this.c.findViewById(R.id.loading).startAnimation(rotateAnimation);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bdt.liv283.TuringBaseLiveDetectActivity", "showLoadingDlg", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        LiveDetectService.getInstance().createSession(this.n, this.w);
    }

    public final void Z3(Runnable runnable) {
        TransmitHandler transmitHandler = this.e;
        if (transmitHandler != null) {
            transmitHandler.post(runnable);
        }
    }

    public final void h4(String str) {
        if (System.currentTimeMillis() - this.j < 500) {
            return;
        }
        if (str == null) {
            str = "";
        }
        this.j = System.currentTimeMillis();
        this.g.setText(str);
    }

    public final void a4(String[] strArr) throws JSONException {
        String string;
        TuringAlertDialog turingAlertDialog = this.q;
        if (turingAlertDialog != null) {
            turingAlertDialog.dismiss();
        }
        String string2 = "";
        if (strArr == null || strArr.length <= 0 || TextUtils.isEmpty(strArr[0])) {
            string = "";
            if (strArr != null) {
            }
            if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2)) {
                string = getString(R.string.__res_0x7f11b40c);
                string2 = getString(R.string.__res_0x7f11b409);
            }
            C296590Bd8 c296590Bd8 = new C296590Bd8();
            c296590Bd8.LIZ = string;
            c296590Bd8.LIZIZ = string2;
            c296590Bd8.LIZJ = getString(R.string.__res_0x7f11b40a);
            c296590Bd8.LIZLLL = getString(R.string.__res_0x7f11b40b);
            TuringAlertDialog turingAlertDialog2 = new TuringAlertDialog(this, c296590Bd8, false, new C08NZ() { // from class: X.0WK4
                @Override // X.C08NZ
                public final void LIZIZ() throws JSONException {
                    this.LIZ.finish();
                    EventReport.LJIIZILJ(2, 1, this.LIZ.v);
                }

                @Override // X.C08NZ
                public final void onCancel() throws JSONException {
                    this.LIZ.finish();
                    EventReport.LJIIZILJ(2, 3, this.LIZ.v);
                }

                @Override // X.C08NZ
                public final void LIZ() throws JSONException {
                    TuringLiveDetectActivity turingLiveDetectActivity = this.LIZ;
                    turingLiveDetectActivity.getClass();
                    TuringLiveDetectWebActivity.X3(turingLiveDetectActivity, C0WL7.LIZIZ(), turingLiveDetectActivity.getString(R.string.__res_0x7f11b417));
                    EventReport.LJIIZILJ(2, 2, this.LIZ.v);
                }
            });
            this.q = turingAlertDialog2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(turingAlertDialog2);
            EventReport.LJIIZILJ(2, 0, this.v);
        }
        string = strArr[0];
        if (strArr.length > 1 && !TextUtils.isEmpty(strArr[1])) {
            string2 = strArr[1];
        }
        if (TextUtils.isEmpty(string)) {
            string = getString(R.string.__res_0x7f11b40c);
            string2 = getString(R.string.__res_0x7f11b409);
        }
        C296590Bd8 c296590Bd82 = new C296590Bd8();
        c296590Bd82.LIZ = string;
        c296590Bd82.LIZIZ = string2;
        c296590Bd82.LIZJ = getString(R.string.__res_0x7f11b40a);
        c296590Bd82.LIZLLL = getString(R.string.__res_0x7f11b40b);
        TuringAlertDialog turingAlertDialog22 = new TuringAlertDialog(this, c296590Bd82, false, new C08NZ() { // from class: X.0WK4
            @Override // X.C08NZ
            public final void LIZIZ() throws JSONException {
                this.LIZ.finish();
                EventReport.LJIIZILJ(2, 1, this.LIZ.v);
            }

            @Override // X.C08NZ
            public final void onCancel() throws JSONException {
                this.LIZ.finish();
                EventReport.LJIIZILJ(2, 3, this.LIZ.v);
            }

            @Override // X.C08NZ
            public final void LIZ() throws JSONException {
                TuringLiveDetectActivity turingLiveDetectActivity = this.LIZ;
                turingLiveDetectActivity.getClass();
                TuringLiveDetectWebActivity.X3(turingLiveDetectActivity, C0WL7.LIZIZ(), turingLiveDetectActivity.getString(R.string.__res_0x7f11b417));
                EventReport.LJIIZILJ(2, 2, this.LIZ.v);
            }
        });
        this.q = turingAlertDialog22;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(turingAlertDialog22);
        EventReport.LJIIZILJ(2, 0, this.v);
    }

    public final void d4(String[] strArr) throws Resources.NotFoundException {
        String string;
        TuringAlertDialog turingAlertDialog = this.q;
        if (turingAlertDialog != null) {
            turingAlertDialog.dismiss();
        }
        C296590Bd8 c296590Bd8 = new C296590Bd8();
        String string2 = "";
        if (strArr == null || strArr.length <= 0 || TextUtils.isEmpty(strArr[0])) {
            string = "";
            if (strArr != null) {
            }
            if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2)) {
                string = getResources().getString(R.string.__res_0x7f11b412);
                string2 = getResources().getString(R.string.__res_0x7f11b40f);
            }
            c296590Bd8.LIZ = string;
            c296590Bd8.LIZIZ = string2;
            c296590Bd8.LIZJ = getResources().getString(R.string.__res_0x7f11b410);
            c296590Bd8.LIZLLL = getResources().getString(R.string.__res_0x7f11b411);
            TuringAlertDialog turingAlertDialog2 = new TuringAlertDialog(this, c296590Bd8, C0WL7.LJ(), new C08NZ() { // from class: X.0WLY
                @Override // X.C08NZ
                public final void onCancel() {
                    this.LIZ.finish();
                }

                @Override // X.C08NZ
                public final void LIZIZ() throws JSONException {
                    TuringAlertDialog turingAlertDialog3 = this.LIZ.q;
                    if (turingAlertDialog3 != null) {
                        turingAlertDialog3.dismiss();
                    }
                    this.LIZ.Y3();
                }

                @Override // X.C08NZ
                public final void LIZ() {
                    TuringLiveDetectActivity turingLiveDetectActivity = this.LIZ;
                    turingLiveDetectActivity.getClass();
                    TuringLiveDetectWebActivity.X3(turingLiveDetectActivity, C0WL7.LIZIZ(), turingLiveDetectActivity.getString(R.string.__res_0x7f11b417));
                }
            });
            this.q = turingAlertDialog2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(turingAlertDialog2);
        }
        string = strArr[0];
        if (strArr.length > 1 && !TextUtils.isEmpty(strArr[1])) {
            string2 = strArr[1];
        }
        if (TextUtils.isEmpty(string)) {
            string = getResources().getString(R.string.__res_0x7f11b412);
            string2 = getResources().getString(R.string.__res_0x7f11b40f);
        }
        c296590Bd8.LIZ = string;
        c296590Bd8.LIZIZ = string2;
        c296590Bd8.LIZJ = getResources().getString(R.string.__res_0x7f11b410);
        c296590Bd8.LIZLLL = getResources().getString(R.string.__res_0x7f11b411);
        TuringAlertDialog turingAlertDialog22 = new TuringAlertDialog(this, c296590Bd8, C0WL7.LJ(), new C08NZ() { // from class: X.0WLY
            @Override // X.C08NZ
            public final void onCancel() {
                this.LIZ.finish();
            }

            @Override // X.C08NZ
            public final void LIZIZ() throws JSONException {
                TuringAlertDialog turingAlertDialog3 = this.LIZ.q;
                if (turingAlertDialog3 != null) {
                    turingAlertDialog3.dismiss();
                }
                this.LIZ.Y3();
            }

            @Override // X.C08NZ
            public final void LIZ() {
                TuringLiveDetectActivity turingLiveDetectActivity = this.LIZ;
                turingLiveDetectActivity.getClass();
                TuringLiveDetectWebActivity.X3(turingLiveDetectActivity, C0WL7.LIZIZ(), turingLiveDetectActivity.getString(R.string.__res_0x7f11b417));
            }
        });
        this.q = turingAlertDialog22;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(turingAlertDialog22);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException, NumberFormatException {
        long j;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(getWindow(), 8192, 8192);
        this.n = getIntent().getStringExtra("detail");
        this.v = LiveDetectService.getInstance().getRequest();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0175);
        this.b = (ImageView) findViewById(R.id.loading);
        LiveDetectView liveDetectView = (LiveDetectView) findViewById(R.id._1h7_res_0x7f0ab307);
        this.f = liveDetectView;
        liveDetectView.setBoxStateListener(new C0QF1() { // from class: X.0WM8
            @Override // X.C0QF1
            public final void LIZ(Rect rect) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.a.b.getLayoutParams();
                marginLayoutParams.topMargin = rect.centerY() - (this.a.b.getMeasuredHeight() / 2);
                marginLayoutParams.leftMargin = rect.centerX() - (this.a.b.getMeasuredWidth() / 2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.b, marginLayoutParams);
            }
        });
        this.g = (TextView) findViewById(R.id._146_res_0x7f0ab6a5);
        this.h = (TextView) findViewById(R.id._3ea_res_0x7f0abf06);
        this.i = (TextView) findViewById(R.id._3d__res_0x7f0abf05);
        this.f7452m = (TextView) findViewById(R.id._3eb_res_0x7f0abf07);
        LiveDetectView liveDetectView2 = this.f;
        C825650WKi c825650WKi = C825650WKi.LIZ;
        try {
            j = Long.parseLong(C825650WKi.LJFF("timeout"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.ne.AuthHostConfig", "liveDetectTimeOut", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (j <= 0) {
            j = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        liveDetectView2.setDetectTimeOut(j);
        this.f.setDebugInfoCallBack(new C826040WLv(this));
        this.f.setDetectStateCallBack(new C0WM9(this));
        this.f7453t = System.currentTimeMillis();
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "TuringLiveDetectActivity_com_bytedance_bdturing_livedetect_TuringLiveDetectActivity__onCreate$___twin____mUiHandler");
        this.e = transmitHandler;
        boolean zLJFF = TuringPTYManager.LIZIZ().LJFF();
        EventReport.LJJ(this.v, getClass().getName(), zLJFF);
        LiveDetectService.getInstance().setOnVerify(true);
        if (zLJFF) {
            HashMap map = new HashMap();
            try {
                map.put(-1, getResources().getString(R.string.__res_0x7f11b41b));
                map.put(0, getString(R.string.__res_0x7f11b41f));
                map.put(20, getResources().getString(R.string.__res_0x7f11b41b));
                map.put(10, getResources().getString(R.string.__res_0x7f11b416));
                map.put(21, getResources().getString(R.string.__res_0x7f11b41b));
                map.put(22, getResources().getString(R.string.__res_0x7f11b41a));
                map.put(40, getResources().getString(R.string.__res_0x7f11b416));
                map.put(41, getResources().getString(R.string.__res_0x7f11b413));
                map.put(42, getResources().getString(R.string.__res_0x7f11b414));
                map.put(30, getResources().getString(R.string.__res_0x7f11b415));
                map.put(11, getResources().getString(R.string.__res_0x7f11b418));
                map.put(12, getResources().getString(R.string.__res_0x7f11b419));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bdt.liv283.pty.FrameDetectResult", "buildTipsMap", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            this.k = map;
            Y3();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PTY init not finish:pkg_load=");
        sb.append(TuringPTYManager.LIZIZ().LJI.get());
        sb.append(":PTY Env_Available=");
        sb.append(TuringPTYManager.LIZIZ().LJ());
        sb.append(":appFirstLaunch=");
        sb.append(C0WL7.LIZLLL());
        EventReport.LJIILL(30002, this.v, StringBuilderCache.release(sb));
        a4(new String[]{getString(R.string.__res_0x7f11b42a), getString(R.string.__res_0x7f11b429)});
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
