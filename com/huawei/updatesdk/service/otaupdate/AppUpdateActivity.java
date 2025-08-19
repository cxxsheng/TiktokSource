package com.huawei.updatesdk.service.otaupdate;

import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StrikethroughSpan;
import android.text.style.TextAppearanceSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.huawei.updatesdk.service.appmgr.bean.ApkUpgradeInfo;
import com.huawei.updatesdk.service.c.g;
import com.huawei.updatesdk.service.e.c;
import com.huawei.updatesdk.service.f.a;
import com.huawei.updatesdk.service.otaupdate.c;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* loaded from: classes3.dex */
public class AppUpdateActivity extends Activity implements com.huawei.updatesdk.service.b.b, com.huawei.updatesdk.service.otaupdate.b {
    public AlertDialog b;
    public com.huawei.updatesdk.service.f.a c;
    public com.huawei.updatesdk.service.f.a d;
    public ProgressBar e;
    public TextView f;
    public boolean g;
    public boolean h;
    public ApkUpgradeInfo i;
    public boolean j;
    public boolean k;
    public com.huawei.updatesdk.a.b.b.b l;
    public Intent p;
    public d q;
    public String a = "com.huawei.appmarket";

    /* renamed from: m, reason: collision with root package name */
    public int f8202m = -99;
    public int n = -99;
    public int o = -99;

    public class a implements c.a {
        public a() {
        }

        @Override // com.huawei.updatesdk.service.otaupdate.c.a
        public void a(Boolean bool) {
            if (bool.booleanValue()) {
                try {
                    Intent intent = new Intent("com.huawei.appmarket.intent.action.ThirdUpdateRemindAction");
                    intent.setPackage("com.huawei.appmarket");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(AppUpdateActivity.this, intent);
                } catch (ActivityNotFoundException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("goHiappUpgrade error: ");
                    sb.append(e.toString());
                    com.huawei.updatesdk.a.a.b.a.a.a.d("AppUpdateActivity", StringBuilderCache.release(sb));
                }
            }
            AppUpdateActivity.this.finish();
        }
    }

    public static class b implements DialogInterface.OnDismissListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            Intent intent = new Intent();
            intent.putExtra("dialogstatus", 10001);
            com.huawei.updatesdk.service.otaupdate.d.a().b(intent);
        }
    }

    public static class c implements DialogInterface.OnShowListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            Intent intent = new Intent();
            intent.putExtra("dialogstatus", BuildConfig.VERSION_CODE);
            com.huawei.updatesdk.service.otaupdate.d.a().b(intent);
        }
    }

    public class d extends com.huawei.updatesdk.a.b.c.a {
        public AsyncContext _async_context;

        public d() {
        }

        @Override // com.huawei.updatesdk.a.b.c.a
        public void a(Context context, com.huawei.updatesdk.a.b.c.b bVar) {
            if (bVar.d()) {
                if (AppUpdateActivity.this.c != null) {
                    AppUpdateActivity.this.c.c();
                }
                AppUpdateActivity.this.f();
                String strB = bVar.b();
                String dataString = bVar.c().getDataString();
                if (dataString == null || dataString.length() < 9) {
                    return;
                }
                String strSubstring = dataString.substring(8);
                if ("android.intent.action.PACKAGE_ADDED".equals(strB) && AppUpdateActivity.this.a.equals(strSubstring)) {
                    com.huawei.updatesdk.service.otaupdate.d.a().a(AppUpdateActivity.this.a(6, 0, -1));
                    g.a.a(strSubstring, 1);
                    AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
                    appUpdateActivity.a(appUpdateActivity.i.getPackage_(), AppUpdateActivity.this.i.getDetailId_());
                    if (AppUpdateActivity.this.j) {
                        AppUpdateActivity appUpdateActivity2 = AppUpdateActivity.this;
                        appUpdateActivity2.d(appUpdateActivity2.i);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Intent a(int i, int i2, int i3) {
        Intent intent = new Intent();
        intent.putExtra("downloadStatus", i3);
        intent.putExtra("installState", i);
        intent.putExtra("installType", i2);
        return intent;
    }

    private void a() {
        com.huawei.updatesdk.service.otaupdate.a.a(this, this.q);
        com.huawei.updatesdk.service.b.c.b().b(this);
        com.huawei.updatesdk.a.b.b.b bVar = this.l;
        if (bVar != null) {
            bVar.b();
        }
        f.a((com.huawei.updatesdk.service.otaupdate.b) null);
    }

    private void a(View view) {
        try {
            ScrollView scrollView = (ScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, g.a(this, "scroll_layout"));
            TypedValue typedValue = new TypedValue();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            getTheme().resolveAttribute(R.attr.dialogPreferredPadding, typedValue, true);
            ((WindowManager) getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            int iComplexToDimensionPixelSize = TypedValue.complexToDimensionPixelSize(typedValue.data, displayMetrics);
            scrollView.setPadding(iComplexToDimensionPixelSize, 0, iComplexToDimensionPixelSize, 0);
        } catch (Exception e) {
            com.huawei.updatesdk.a.a.b.a.a.a.d("AppUpdateActivity", e.toString());
        }
    }

    private void a(com.huawei.updatesdk.a.b.c.b bVar) {
        if (this.e == null) {
            return;
        }
        this.e.setProgress(i.a(bVar.a("download_apk_already", 0), bVar.a("download_apk_size", 0)));
        this.f.setText(i.a((int) ((this.e.getProgress() / this.e.getMax()) * 100.0f)));
    }

    private void a(ApkUpgradeInfo apkUpgradeInfo, TextView textView) {
        if (textView == null) {
            return;
        }
        if (apkUpgradeInfo.getDiffSize_() <= 0) {
            textView.setVisibility(8);
            return;
        }
        String strA = i.a(this, apkUpgradeInfo.getLongSize_());
        SpannableString spannableString = new SpannableString(strA);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StrikethroughSpan(), 0, strA.length(), 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new TextAppearanceSpan("HwChinese-medium", 0, (int) textView.getTextSize(), null, null), 0, spannableString.length(), 33);
        textView.setText(spannableString);
    }

    private void a(String str) {
        Intent intent = new Intent("com.huawei.appmarket.intent.action.ThirdUpdateAction");
        intent.setPackage(this.a);
        intent.putExtra("APP_PACKAGENAME", str);
        intent.putExtra("APP_MUST_UPDATE_BTN", this.k);
        try {
            this.h = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this, intent, 1002);
        } catch (ActivityNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("goHiappUpgrade error: ");
            sb.append(e.toString());
            com.huawei.updatesdk.a.a.b.a.a.a.d("AppUpdateActivity", StringBuilderCache.release(sb));
            this.h = true;
            Intent intent2 = new Intent();
            intent2.putExtra("status", 8);
            com.huawei.updatesdk.service.otaupdate.d.a().b(intent2);
            d(this.i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            this.f8202m = 1;
            finish();
            return;
        }
        Intent intent = new Intent("com.huawei.appmarket.appmarket.intent.action.AppDetail.withdetailId");
        intent.setPackage(this.a);
        intent.putExtra("appDetailId", str2);
        intent.putExtra("thirdId", str);
        intent.addFlags(268468224);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
            if (this.j) {
                return;
            }
            finish();
        } catch (ActivityNotFoundException unused) {
            f.a(this);
            f.a(this.a);
            Intent intent2 = new Intent();
            intent2.putExtra("status", 8);
            com.huawei.updatesdk.service.otaupdate.d.a().b(intent2);
            if (this.d != null) {
                this.d.c();
            }
        }
    }

    private void b() {
        com.huawei.updatesdk.service.f.a aVar = this.d;
        if (aVar != null) {
            aVar.a(new b());
            this.d.a(new c());
        }
    }

    private void b(com.huawei.updatesdk.a.b.c.b bVar) {
        Bundle bundleA = bVar.a();
        if (bundleA != null) {
            int i = bundleA.getInt("download_status_param", -1);
            com.huawei.updatesdk.service.otaupdate.d.a().a(a(-1, -1, i));
            if (com.huawei.updatesdk.a.b.b.a.a.b(i)) {
                return;
            }
            f();
            if (com.huawei.updatesdk.a.b.b.a.a.a(i)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, getString(g.b(this, "upsdk_third_app_dl_install_failed")), 0));
                finish();
            }
        }
    }

    private void b(final ApkUpgradeInfo apkUpgradeInfo) {
        final com.huawei.updatesdk.service.f.a aVarA = com.huawei.updatesdk.service.f.a.a(this, null, getString(g.b(this, "upsdk_install")));
        aVarA.a(new com.huawei.updatesdk.service.f.b() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.6
            @Override // com.huawei.updatesdk.service.f.b
            public void a() {
                if (com.huawei.updatesdk.a.a.c.b.b.a(AppUpdateActivity.this)) {
                    AppUpdateActivity.this.e(apkUpgradeInfo);
                    aVarA.c();
                } else {
                    AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(appUpdateActivity, g.b(appUpdateActivity, "upsdk_no_available_network_prompt_toast"), 0));
                    AppUpdateActivity.this.finish();
                }
            }

            @Override // com.huawei.updatesdk.service.f.b
            public void b() {
                aVarA.c();
                if (AppUpdateActivity.this.j) {
                    AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
                    appUpdateActivity.d(appUpdateActivity.i);
                } else {
                    AppUpdateActivity.this.f8202m = 4;
                    AppUpdateActivity.this.finish();
                }
            }
        });
        String string = getString(g.b(this, "upsdk_app_download_info_new"));
        aVarA.a(new a.b() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.7
            @Override // com.huawei.updatesdk.service.f.a.b
            public void a() {
                AppUpdateActivity.this.finish();
            }
        });
        aVarA.a(a.EnumC0165a.CONFIRM, string);
        aVarA.a(new DialogInterface.OnKeyListener() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.8
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i != 4 || keyEvent.getAction() != 0) {
                    return false;
                }
                if (!AppUpdateActivity.this.j) {
                    AppUpdateActivity.this.f8202m = 4;
                    AppUpdateActivity.this.finish();
                    return true;
                }
                aVarA.c();
                AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
                appUpdateActivity.d(appUpdateActivity.i);
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        com.huawei.updatesdk.service.f.a aVarA = com.huawei.updatesdk.service.f.a.a(this, null, getString(g.b(this, "upsdk_third_app_dl_cancel_download_prompt_ex")));
        this.c = aVarA;
        aVarA.a(new com.huawei.updatesdk.service.f.b() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.3
            @Override // com.huawei.updatesdk.service.f.b
            public void a() {
                AppUpdateActivity.this.e.setProgress(0);
                AppUpdateActivity.this.e.setMax(0);
                AppUpdateActivity.this.f.setText("");
                AppUpdateActivity.this.f();
                if (AppUpdateActivity.this.l != null) {
                    AppUpdateActivity.this.l.a();
                }
                AppUpdateActivity.this.c.c();
                if (AppUpdateActivity.this.j) {
                    AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
                    appUpdateActivity.d(appUpdateActivity.i);
                } else {
                    AppUpdateActivity.this.f8202m = 4;
                    AppUpdateActivity.this.finish();
                }
            }

            @Override // com.huawei.updatesdk.service.f.b
            public void b() {
                AppUpdateActivity.this.c.c();
            }
        });
        String string = getString(g.b(this, "upsdk_third_app_dl_sure_cancel_download"));
        this.c.a(new a.b() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.4
            @Override // com.huawei.updatesdk.service.f.a.b
            public void a() {
                AppUpdateActivity.this.finish();
            }
        });
        this.c.a(a.EnumC0165a.CONFIRM, string);
    }

    private long c(ApkUpgradeInfo apkUpgradeInfo) {
        return (apkUpgradeInfo.getPackingType_() != 1 || apkUpgradeInfo.getBundleSize_() <= 0) ? apkUpgradeInfo.getDiffSize_() > 0 ? apkUpgradeInfo.getDiffSize_() : apkUpgradeInfo.getLongSize_() : apkUpgradeInfo.getBundleSize_();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (com.huawei.updatesdk.service.e.c.a(this, this.a)) {
            a(this.i.getPackage_(), this.i.getDetailId_());
            return;
        }
        if (com.huawei.updatesdk.a.b.a.a.a() == null) {
            com.huawei.updatesdk.a.b.a.a.a(this);
        }
        f.a(this);
        f.a(this.a);
        this.d.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i) {
        if (i == 5 || i == 4) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, getString(g.b(this, "upsdk_third_app_dl_install_failed")), 0));
            g.a.a(this.a, -1000001);
            finish();
        } else if (i == 7) {
            g.a.a(this.a, -1000001);
            if (this.g) {
                d(this.i);
            } else {
                finish();
            }
        }
    }

    private void c(final com.huawei.updatesdk.a.b.c.b bVar) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AppUpdateActivity_c");
        transmitHandler.post(new Runnable() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Bundle bundleA = bVar.a();
                if (bundleA == null) {
                    return;
                }
                int i = bundleA.getInt("INSTALL_STATE");
                com.huawei.updatesdk.service.otaupdate.d.a().a(AppUpdateActivity.this.a(i, bundleA.getInt("INSTALL_TYPE"), -1));
                AppUpdateActivity.this.c(i);
            }
        });
    }

    private void c(final String str) {
        AlertDialog alertDialog = this.b;
        if (alertDialog == null || !alertDialog.isShowing()) {
            this.b = new AlertDialog.Builder(this).create();
            View viewInflate = LayoutInflater.from(this).inflate(g.d(this, "upsdk_app_dl_progress_dialog"), (ViewGroup) null);
            ProgressBar progressBar = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, g.a(this, "third_app_dl_progressbar"));
            this.e = progressBar;
            progressBar.setMax(100);
            this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, g.a(this, "third_app_dl_progress_text"));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, g.a(this, "cancel_bg")), new View.OnClickListener() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.5
                public void com_huawei_updatesdk_service_otaupdate_AppUpdateActivity$5__onClick$___twin___(View view) {
                    AppUpdateActivity.this.b(str);
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_huawei_updatesdk_service_otaupdate_AppUpdateActivity$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public static void com_huawei_updatesdk_service_otaupdate_AppUpdateActivity$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass5 anonymousClass5, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_huawei_updatesdk_service_otaupdate_AppUpdateActivity$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass5, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass5.getClass().getName());
                        com_huawei_updatesdk_service_otaupdate_AppUpdateActivity$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass5, view);
                    }
                }

                public static void com_huawei_updatesdk_service_otaupdate_AppUpdateActivity$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass5 anonymousClass5, View view) {
                    String simpleName;
                    anonymousClass5.com_huawei_updatesdk_service_otaupdate_AppUpdateActivity$5__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass5.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
                        }
                    } catch (Exception unused) {
                    }
                }
            });
            this.b.setView(viewInflate);
            this.b.setCancelable(false);
            this.b.setCanceledOnTouchOutside(false);
            if (!com.huawei.updatesdk.service.otaupdate.a.a(this)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.b);
            }
            this.f.setText(i.a(0));
        }
    }

    private void d() {
        int iB = com.huawei.updatesdk.service.e.b.a().b();
        if (iB < 11 || iB >= 17) {
            return;
        }
        this.d.a(g.e(this, "upsdk_update_all_button"), g.f(this, "upsdk_white"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(ApkUpgradeInfo apkUpgradeInfo) {
        if (apkUpgradeInfo == null) {
            finish();
            return;
        }
        String string = getString(g.b(this, "upsdk_ota_title"));
        String string2 = getString(g.b(this, "upsdk_ota_notify_updatebtn"));
        String string3 = getString(g.b(this, "upsdk_ota_cancel"));
        d(string);
        if (1 == apkUpgradeInfo.getIsCompulsoryUpdate_()) {
            string3 = getString(g.b(this, "upsdk_ota_force_cancel_new"));
            if (this.k) {
                this.d.a();
            }
            this.g = true;
        }
        this.d.a(new com.huawei.updatesdk.service.f.b() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.9
            @Override // com.huawei.updatesdk.service.f.b
            public void a() {
                AppUpdateActivity.this.o = 101;
                if (com.huawei.updatesdk.a.a.c.b.b.a(AppUpdateActivity.this)) {
                    AppUpdateActivity.this.c();
                    return;
                }
                AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(appUpdateActivity, g.b(appUpdateActivity, "upsdk_no_available_network_prompt_toast"), 0));
                AppUpdateActivity.this.f8202m = 2;
                AppUpdateActivity.this.finish();
            }

            @Override // com.huawei.updatesdk.service.f.b
            public void b() throws ExecutionException, InterruptedException, TimeoutException {
                AppUpdateActivity.this.d.c();
                AppUpdateActivity.this.f8202m = 4;
                AppUpdateActivity.this.o = 100;
                if (AppUpdateActivity.this.j) {
                    AppUpdateActivity.this.finish();
                    return;
                }
                com.huawei.updatesdk.service.otaupdate.c cVar = new com.huawei.updatesdk.service.otaupdate.c();
                AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
                cVar.a(appUpdateActivity, appUpdateActivity.new a());
            }
        });
        b();
        this.d.a(new a.b() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.10
            @Override // com.huawei.updatesdk.service.f.a.b
            public void a() {
                AppUpdateActivity.this.finish();
            }
        });
        if (this.g) {
            this.d.a(false);
        } else {
            this.d.a(new DialogInterface.OnKeyListener() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.2
                @Override // android.content.DialogInterface.OnKeyListener
                public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i != 4 || keyEvent.getAction() != 0) {
                        return false;
                    }
                    AppUpdateActivity.this.f8202m = 4;
                    AppUpdateActivity.this.finish();
                    return true;
                }
            });
        }
        this.d.a(a.EnumC0165a.CONFIRM, string2);
        this.d.a(a.EnumC0165a.CANCEL, string3);
        d();
    }

    private void d(String str) {
        View viewInflate = LayoutInflater.from(this).inflate(g.d(this, "upsdk_ota_update_view"), (ViewGroup) null);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, g.a(this, "content_textview"))).setText(TextUtils.isEmpty(this.i.getNewFeatures_()) ? getString(g.b(this, "upsdk_choice_update")) : this.i.getNewFeatures_());
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, g.a(this, "version_textview"))).setText(this.i.getVersion_());
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, g.a(this, "appsize_textview"))).setText(i.a(this, c(this.i)));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, g.a(this, "name_textview"))).setText(this.i.getName_());
        a(this.i, (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, g.a(this, "allsize_textview")));
        a(viewInflate);
        com.huawei.updatesdk.service.f.a aVarA = com.huawei.updatesdk.service.f.a.a(this, str, null);
        this.d = aVarA;
        aVarA.a(viewInflate);
    }

    private void e() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        d dVar = new d();
        this.q = dVar;
        com.huawei.updatesdk.service.otaupdate.a.a(this, intentFilter, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(ApkUpgradeInfo apkUpgradeInfo) {
        e();
        c(apkUpgradeInfo.getPackage_());
        com.huawei.updatesdk.a.b.b.b bVar = new com.huawei.updatesdk.a.b.b.b(new com.huawei.updatesdk.a.b.b.a(apkUpgradeInfo.getDownurl_(), apkUpgradeInfo.getLongSize_(), apkUpgradeInfo.getSha256_()));
        this.l = bVar;
        AsyncTaskHook.executeOnExecutor(bVar, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(), new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        try {
            AlertDialog alertDialog = this.b;
            if (alertDialog == null || !alertDialog.isShowing()) {
                return;
            }
            this.b.dismiss();
            this.b = null;
        } catch (IllegalArgumentException unused) {
            com.huawei.updatesdk.a.a.b.a.a.a.a("AppUpdateActivity", "progressDialog dismiss IllegalArgumentException");
        }
    }

    @Override // com.huawei.updatesdk.service.otaupdate.b
    public void a(int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, getString(g.b(this, "upsdk_getting_message_fail_prompt_toast")), 0));
        com.huawei.updatesdk.service.otaupdate.d.a().a(i);
        finish();
    }

    @Override // com.huawei.updatesdk.service.b.b
    public void a(int i, com.huawei.updatesdk.a.b.c.b bVar) {
        if (bVar == null) {
            return;
        }
        if (i == 0) {
            b(bVar);
        } else if (1 == i) {
            a(bVar);
        } else if (2 == i) {
            c(bVar);
        }
    }

    @Override // com.huawei.updatesdk.service.otaupdate.b
    public void a(ApkUpgradeInfo apkUpgradeInfo) {
        if (apkUpgradeInfo != null) {
            com.huawei.updatesdk.service.b.c.b().a(this);
            b(apkUpgradeInfo);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, getString(g.b(this, "upsdk_getting_message_fail_prompt_toast")), 0));
            finish();
        }
    }

    @Override // com.huawei.updatesdk.service.otaupdate.b
    public void b(int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this, getString(g.b(this, "upsdk_connect_server_fail_prompt_toast")), 0));
        com.huawei.updatesdk.service.otaupdate.d.a().a(i);
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void com_huawei_updatesdk_service_otaupdate_AppUpdateActivity__onActivityResult$___twin___(int r5, int r6, android.content.Intent r7) {
        /*
            r4 = this;
            r0 = 1002(0x3ea, float:1.404E-42)
            if (r5 != r0) goto L40
            r3 = 1
            if (r7 == 0) goto L28
            com.huawei.updatesdk.a.b.c.b r2 = com.huawei.updatesdk.a.b.c.b.a(r7)
            r4.f8202m = r6
            java.lang.String r1 = "installResultCode"
            r0 = -99
            int r0 = r2.b(r1, r0)
            r4.n = r0
            com.huawei.updatesdk.service.appmgr.bean.ApkUpgradeInfo r0 = r4.i
            int r0 = r0.getIsCompulsoryUpdate_()
            if (r0 != r3) goto L28
            java.lang.String r1 = "compulsoryUpdateCancel"
            r0 = 0
            boolean r0 = r2.a(r1, r0)
            r4.g = r0
        L28:
            com.huawei.updatesdk.service.appmgr.bean.ApkUpgradeInfo r0 = r4.i
            int r1 = r0.getIsCompulsoryUpdate_()
            r0 = 4
            if (r1 != r3) goto L41
            if (r6 != r0) goto L41
            r4.g = r3
        L35:
            r0 = 100
        L37:
            r4.o = r0
            boolean r0 = r4.h
            if (r0 != 0) goto L40
            r4.finish()
        L40:
            return
        L41:
            if (r6 == r0) goto L35
            r0 = 101(0x65, float:1.42E-43)
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.com_huawei_updatesdk_service_otaupdate_AppUpdateActivity__onActivityResult$___twin___(int, int, android.content.Intent):void");
    }

    public boolean com_huawei_updatesdk_service_otaupdate_AppUpdateActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_huawei_updatesdk_service_otaupdate_AppUpdateActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_huawei_updatesdk_service_otaupdate_AppUpdateActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_huawei_updatesdk_service_otaupdate_AppUpdateActivity__onStop$___twin___() {
        super.onStop();
    }

    public void com_huawei_updatesdk_service_otaupdate_AppUpdateActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        com_huawei_updatesdk_service_otaupdate_AppUpdateActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    @Override // android.app.Activity
    public void finish() {
        if (this.g) {
            overridePendingTransition(0, 0);
        }
        Intent intent = new Intent();
        this.p = intent;
        intent.putExtra("status", this.f8202m);
        this.p.putExtra("failcause", this.n);
        this.p.putExtra("compulsoryUpdateCancel", this.g);
        this.p.putExtra("buttonstatus", this.o);
        com.huawei.updatesdk.service.otaupdate.d.a().b(this.p);
        super.finish();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        com_huawei_updatesdk_service_otaupdate_AppUpdateActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        INVOKESPECIAL_com_huawei_updatesdk_service_otaupdate_AppUpdateActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        Bundle bundleA = com.huawei.updatesdk.a.b.c.b.a(getIntent()).a();
        if (bundleA == null) {
            super.finish();
            return;
        }
        Serializable serializable = bundleA.getSerializable("app_update_parm");
        if (serializable == null || !(serializable instanceof ApkUpgradeInfo)) {
            this.f8202m = 3;
            finish();
            return;
        }
        this.i = (ApkUpgradeInfo) serializable;
        this.k = bundleA.getBoolean("app_must_btn", false);
        if (this.i.getIsCompulsoryUpdate_() == 1) {
            this.j = true;
        }
        if (!TextUtils.isEmpty(h.a().b())) {
            this.a = h.a().b();
        }
        if (this.i.getDevType_() == 1 && com.huawei.updatesdk.service.e.c.a(this) == c.a.INSTALLED) {
            a(this.i.getPackage_());
        } else {
            d(this.i);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        com.huawei.updatesdk.service.f.a aVar = this.c;
        if (aVar != null) {
            aVar.c();
            this.c = null;
        }
        com.huawei.updatesdk.service.f.a aVar2 = this.d;
        if (aVar2 != null) {
            aVar2.c();
            this.d = null;
        }
        f();
        a();
        super.onDestroy();
        finishActivity(1002);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_huawei_updatesdk_service_otaupdate_AppUpdateActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_huawei_updatesdk_service_otaupdate_AppUpdateActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_huawei_updatesdk_service_otaupdate_AppUpdateActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_huawei_updatesdk_service_otaupdate_AppUpdateActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public static void com_huawei_updatesdk_service_otaupdate_AppUpdateActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(AppUpdateActivity appUpdateActivity) {
        appUpdateActivity.com_huawei_updatesdk_service_otaupdate_AppUpdateActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(appUpdateActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
    }

    public static void com_huawei_updatesdk_service_otaupdate_AppUpdateActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(AppUpdateActivity appUpdateActivity) {
        com_huawei_updatesdk_service_otaupdate_AppUpdateActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(appUpdateActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(appUpdateActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    public static void com_huawei_updatesdk_service_otaupdate_AppUpdateActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(AppUpdateActivity appUpdateActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(appUpdateActivity);
        appUpdateActivity.com_huawei_updatesdk_service_otaupdate_AppUpdateActivity__onResume$___twin___();
    }

    public static void com_huawei_updatesdk_service_otaupdate_AppUpdateActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(AppUpdateActivity appUpdateActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(appUpdateActivity);
        appUpdateActivity.com_huawei_updatesdk_service_otaupdate_AppUpdateActivity__onStart$___twin___();
    }

    public static void INVOKESPECIAL_com_huawei_updatesdk_service_otaupdate_AppUpdateActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException unused) {
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static boolean com_huawei_updatesdk_service_otaupdate_AppUpdateActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(AppUpdateActivity appUpdateActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), appUpdateActivity.getClass().getName(), null);
        }
        return appUpdateActivity.com_huawei_updatesdk_service_otaupdate_AppUpdateActivity__onKeyDown$___twin___(i, keyEvent);
    }

    public static void com_huawei_updatesdk_service_otaupdate_AppUpdateActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(AppUpdateActivity appUpdateActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(appUpdateActivity.getClass().getSimpleName());
        }
        appUpdateActivity.com_huawei_updatesdk_service_otaupdate_AppUpdateActivity__onActivityResult$___twin___(i, i2, intent);
    }
}
