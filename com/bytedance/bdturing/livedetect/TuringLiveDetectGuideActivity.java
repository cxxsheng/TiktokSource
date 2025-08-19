package com.bytedance.bdturing.livedetect;

import X.AbstractC825440WJn;
import X.ActivityC826010WLs;
import X.C08NZ;
import X.C0WK3;
import X.C0WL7;
import X.C0WM7;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C296590Bd8;
import X.C825650WKi;
import X.RunnableC825310WJa;
import Y.ATListenerS252S0000000_20;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.comonui.PermissionAlertDialog;
import com.bytedance.bdturing.livedetect.TuringLiveDetectGuideActivity;
import com.bytedance.bdturing.livedetect.TuringLiveDetectWebActivity;
import com.bytedance.bdturing.livedetect.pty.TuringPTYManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class TuringLiveDetectGuideActivity extends ActivityC826010WLs implements CompoundButton.OnCheckedChangeListener, View.OnClickListener, C0WM7 {
    public static final /* synthetic */ int r = 0;
    public CheckBox d;
    public TextView e;
    public boolean f;
    public TextView g;
    public String h;
    public String i;
    public TextView j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f7454m;
    public PermissionAlertDialog n;
    public boolean o;
    public AbstractC825440WJn p;
    public final C0WK3 q = new ClickableSpan() { // from class: X.0WK3
        public long a;

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
            textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1664FF"));
        }

        @Override // android.text.style.ClickableSpan
        public final void onClick(View view) {
            if (System.currentTimeMillis() - this.a > 800) {
                this.a = System.currentTimeMillis();
                TuringLiveDetectWebActivity.X3(this.b, C0WL7.LIZ(), this.b.i.replace("《", "").replace("》", ""));
            }
        }
    };

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (C0WL7.LJ()) {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        PermissionAlertDialog permissionAlertDialog = this.n;
        if (permissionAlertDialog != null) {
            permissionAlertDialog.dismiss();
            this.n = null;
        }
        overridePendingTransition(0, 0);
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

    @Override // X.ActivityC826010WLs, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        EventReport.LJIL(!this.f ? 1 : 0, this.p, getClass().getName());
        this.p = null;
        if (!this.f) {
            LiveDetectService.getInstance().onResult(2, null);
        }
    }

    @Override // X.ActivityC826010WLs, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdt.liv283.TuringLiveDetectGuideActivity", "com_bytedance_bdturing_livedetect_TuringLiveDetectGuideActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bdt.liv283.TuringLiveDetectGuideActivity", "com_bytedance_bdturing_livedetect_TuringLiveDetectGuideActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0WM7
    public final void l3() throws JSONException {
        EventReport.LIZ(4, this.p);
        EventReport.LJIILLIIL(false, this.p);
        String string = getString(R.string.__res_0x7f118d68);
        String string2 = getString(R.string.__res_0x7f118d65);
        C296590Bd8 c296590Bd8 = new C296590Bd8();
        c296590Bd8.LIZ = string;
        c296590Bd8.LIZIZ = string2;
        c296590Bd8.LIZJ = getString(R.string.__res_0x7f118d66);
        c296590Bd8.LIZLLL = getString(R.string.__res_0x7f118d67);
        PermissionAlertDialog permissionAlertDialog = new PermissionAlertDialog(this, c296590Bd8, false, new C08NZ() { // from class: X.0WJZ
            @Override // X.C08NZ
            public final void LIZ() {
                this.LIZ.finish();
            }

            @Override // X.C08NZ
            public final void onCancel() {
                this.LIZ.finish();
            }

            @Override // X.C08NZ
            public final void LIZIZ() {
                this.LIZ.n.dismiss();
                TuringLiveDetectGuideActivity turingLiveDetectGuideActivity = this.LIZ;
                turingLiveDetectGuideActivity.getClass();
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", turingLiveDetectGuideActivity.getPackageName(), null));
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(turingLiveDetectGuideActivity, intent, 1);
            }
        });
        this.n = permissionAlertDialog;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(permissionAlertDialog);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Y3(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            Y3(this, view);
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
        EventReport.LIZ(i2, this.p);
        EventReport.LJIILLIIL(true, this.p);
        if (!this.f) {
            this.f = true;
            String str = this.h;
            Intent intent = new Intent(this, (Class<?>) TuringLiveDetectActivity.class);
            intent.putExtra("detail", str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
            finish();
        }
    }

    public void com_bytedance_bdturing_livedetect_TuringLiveDetectGuideActivity__onClick$___twin___(View view) {
        if (view.getId() == R.id._2ln_res_0x7f0ab9e2) {
            W3(this);
        } else if (view.getId() == R.id._2lo_res_0x7f0ab9e3) {
            TuringLiveDetectWebActivity.X3(this, C0WL7.LIZIZ(), getString(R.string.__res_0x7f11b417));
        } else {
            view.getId();
        }
    }

    @Override // X.C0WM7
    public final void onDenied(int i) throws JSONException {
        if (this.o) {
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
        EventReport.LIZ(i2, this.p);
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0176);
        this.l = findViewById(R.id.r6y);
        View viewFindViewById = findViewById(R.id.wae);
        this.f7454m = viewFindViewById;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewFindViewById, new ATListenerS252S0000000_20(5));
        View viewFindViewById2 = findViewById(R.id.iuc);
        this.k = viewFindViewById2;
        TimonTransmit.android_view_View_postDelayed(viewFindViewById2, new RunnableC825310WJa(this), 1000L);
        this.b = (ImageView) findViewById(R.id.loading);
        CheckBox checkBox = (CheckBox) findViewById(R.id.c8__res_0x7f0a1916);
        this.d = checkBox;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(checkBox, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, this);
        this.e = (TextView) findViewById(R.id._2ln_res_0x7f0ab9e2);
        this.g = (TextView) findViewById(R.id._2lm_res_0x7f0ab9e1);
        this.j = (TextView) findViewById(R.id._2lo_res_0x7f0ab9e3);
        C825650WKi c825650WKi = C825650WKi.LIZ;
        String strLJFF = C825650WKi.LJFF("agreement_title");
        this.i = strLJFF;
        if (TextUtils.isEmpty(strLJFF)) {
            this.i = getString(R.string.__res_0x7f11b408);
        }
        StringBuilder sb = new StringBuilder();
        String string = getString(R.string.__res_0x7f11b406);
        sb.append(string);
        sb.append(this.i);
        String string2 = sb.toString();
        SpannableString spannableString = new SpannableString(string2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, this.q, string.length(), string2.length(), 33);
        this.g.setText(spannableString);
        this.g.setHighlightColor(0);
        this.g.setMovementMethod(LinkMovementMethod.getInstance());
        this.e.setEnabled(this.d.isChecked());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, this);
        this.h = getIntent().getStringExtra("detail");
        this.p = LiveDetectService.getInstance().getRequest();
        if (TextUtils.isEmpty(this.h)) {
            finish();
        }
        TuringPTYManager.LIZIZ().LIZLLL(getApplicationContext(), null, TuringLiveDetectGuideActivity.class.getName());
        TuringPTYManager.LIZIZ().LJI();
        boolean zLJFF = TuringPTYManager.LIZIZ().LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initPTYInNeed:success=");
        sb2.append(zLJFF);
        StringBuilderCache.release(sb2);
        EventReport.LJIIJJI(getClass().getName(), zLJFF);
        EventReport.LJJ(this.p, getClass().getName(), zLJFF);
        LiveDetectService.getInstance().setOnVerify(true);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        this.e.setEnabled(z);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void Y3(TuringLiveDetectGuideActivity turingLiveDetectGuideActivity, View view) {
        String simpleName;
        turingLiveDetectGuideActivity.com_bytedance_bdturing_livedetect_TuringLiveDetectGuideActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(turingLiveDetectGuideActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.TuringLiveDetectGuideActivity", "com_bytedance_bdturing_livedetect_TuringLiveDetectGuideActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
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
                if (!this.f) {
                    this.f = true;
                    String str = this.h;
                    Intent intent2 = new Intent(this, (Class<?>) TuringLiveDetectActivity.class);
                    intent2.putExtra("detail", str);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent2);
                    finish();
                }
            } else {
                this.o = true;
                ActivityCompat.requestPermissions(this, new String[]{"android.permission.CAMERA"}, 1);
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
