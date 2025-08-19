package com.ss.android.ugc.aweme.setting.ui;

import X.C0XE4;
import X.C0XNL;
import X.C1254810ieK;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C12V0;
import X.C1300104w8;
import X.C192211101m;
import X.C19765312Eu;
import Y.ACListenerS51S0200000_39;
import Y.AObjectS133S0000000_42;
import Y.AObjectS331S0100000_42;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.clipboard.ClipboardEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.AlgorithmReportData;
import com.ss.android.ugc.aweme.setting.AlgorithmReportSettings;
import com.ss.android.ugc.aweme.setting.HideOlderReportSetting;
import com.ss.android.ugc.aweme.setting.HideTeenReportSetting;
import com.ss.android.ugc.aweme.setting.IllegalReportTitleSetting;
import com.ss.android.ugc.aweme.setting.SettingOfficeServiceTitleSettings;
import com.ss.android.ugc.aweme.setting.SettingVoipSchemaSettings;
import com.ss.android.ugc.aweme.update.HomePageSideBarShowUpdateDotAB;
import com.ss.android.ugc.aweme.update.HomePageSideBarShowUpdateDotTextAB;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.List;

/* loaded from: classes38.dex */
public class AboutActivity extends C0XE4 implements View.OnClickListener {
    public static final /* synthetic */ int r = 0;
    public TextView a;
    public CommonItemView b;
    public CommonItemView c;
    public CommonItemView d;
    public CommonItemView e;
    public CommonItemView f;
    public CommonItemView g;
    public CommonItemView h;
    public CommonItemView i;
    public View j;
    public NestedScrollView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public DmtTextView f12281m;
    public ImageView n;
    public DmtTextView o;
    public C19765312Eu p;
    public final long[] q = new long[5];

    public static long X3(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101325, packageInfo)) {
            return packageInfo.firstInstallTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101325, packageInfo, objArr)) {
            return packageInfo.firstInstallTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(-325405159);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.firstInstallTime;
        heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d325f;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.abo2", "com_ss_android_ugc_aweme_setting_ui_AboutActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.abo2", "com_ss_android_ugc_aweme_setting_ui_AboutActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void exit(View view) {
        finish();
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

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(int i) {
        super.setContentView(i);
        C1254810ieK.LIZ(this, getWindow().getDecorView());
        new AboutActivity_ViewBinding(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0HJE] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0HJE] */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.0HJE] */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.0HJE] */
    public void com_ss_android_ugc_aweme_setting_ui_AboutActivity__onClick$___twin___(View view) {
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        int id = view.getId();
        if (id == R.id._4vr_res_0x7f0ac816) {
            Intent intent = new Intent();
            intent.putExtra("show_load_dialog", true);
            intent.putExtra("hide_nav_bar", false);
            intent.putExtra("use_webview_title", true);
            intent.putExtra("hide_more", false);
            intent.setData(Uri.parse((String) AwemePaasTargetUtilsKt.call(new AObjectS133S0000000_42(5))));
            AppBaseUtils.LIZJ(this, intent);
            return;
        }
        if (id == R.id.e8j) {
            try {
                ClipboardEntry.setText((ClipboardManager) getSystemService("clipboard"), (CharSequence) getString(R.string.__res_0x7f112a99), (Cert) TokenCert.with("bpea-about_email_setText"));
                DmtToast.makeNeutralToast(this, R.string.__res_0x7f110abd).show();
                return;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.abo2", "copema", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        if (id == R.id.e8l) {
            try {
                ClipboardEntry.setText((ClipboardManager) getSystemService("clipboard"), (CharSequence) getString(R.string.__res_0x7f114e56), (Cert) TokenCert.with("bpea-about_info_mail_setText"));
                DmtToast.makeNeutralToast(this, R.string.__res_0x7f117bcd).show();
                return;
            } catch (BPEAException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.ui.abo2", "copinf22ema", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return;
            }
        }
        if (id == R.id.ai5) {
            if (this.e == null) {
                return;
            }
            try {
                ClipboardEntry.setText((ClipboardManager) getSystemService("clipboard"), this.e.getTextDesc(), (Cert) TokenCert.with("bpea-about_info_mail_setText"));
                DmtToast.makeNeutralToast(this, R.string.__res_0x7f117bcd).show();
                return;
            } catch (BPEAException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.set.ui.abo2", "copalgrema", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                return;
            }
        }
        if (id == R.id._4vq_res_0x7f0ac815) {
            final String string = getString(R.string.__res_0x7f117618);
            new Object(this, string) { // from class: X.0HJE
                public final Context LIZ;
                public final String LIZIZ;

                public final void LIZ() {
                    Intent intent2 = new Intent();
                    intent2.setAction("android.intent.action.DIAL");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tel:");
                    sb.append(this.LIZIZ);
                    intent2.setData(Uri.parse(StringBuilderCache.release(sb)));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.LIZ, intent2);
                }

                {
                    this.LIZIZ = string;
                    this.LIZ = this;
                }
            }.LIZ();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_num_400", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.setting.ui.AboutActivity", "com.ss.android.ugc.aweme.setting.ui.AboutActivity", "clickReportPhone", "()V", "0");
            return;
        }
        if (id == R.id.z_f) {
            final String string2 = getString(R.string.__res_0x7f118a75);
            new Object(this, string2) { // from class: X.0HJE
                public final Context LIZ;
                public final String LIZIZ;

                public final void LIZ() {
                    Intent intent2 = new Intent();
                    intent2.setAction("android.intent.action.DIAL");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tel:");
                    sb.append(this.LIZIZ);
                    intent2.setData(Uri.parse(StringBuilderCache.release(sb)));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.LIZ, intent2);
                }

                {
                    this.LIZIZ = string2;
                    this.LIZ = this;
                }
            }.LIZ();
            return;
        }
        if (id == R.id.fkl) {
            SettingVoipSchemaSettings settingVoipSchemaSettings = SettingVoipSchemaSettings.INSTANCE;
            if (settingVoipSchemaSettings.hasVoipSchema()) {
                SmartRouter.buildRoute(this, settingVoipSchemaSettings.getSchema()).open();
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_kf_voip", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.setting.ui.AboutActivity", "com.ss.android.ugc.aweme.setting.ui.AboutActivity", "clickCustomerPhone", "()V", "0");
                return;
            } else {
                final String string3 = getString(R.string.__res_0x7f11228f);
                new Object(this, string3) { // from class: X.0HJE
                    public final Context LIZ;
                    public final String LIZIZ;

                    public final void LIZ() {
                        Intent intent2 = new Intent();
                        intent2.setAction("android.intent.action.DIAL");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tel:");
                        sb.append(this.LIZIZ);
                        intent2.setData(Uri.parse(StringBuilderCache.release(sb)));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.LIZ, intent2);
                    }

                    {
                        this.LIZIZ = string3;
                        this.LIZ = this;
                    }
                }.LIZ();
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_num_95152", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.setting.ui.AboutActivity", "com.ss.android.ugc.aweme.setting.ui.AboutActivity", "clickCustomerPhone", "()V", "0");
                return;
            }
        }
        if (id == R.id.hky) {
            final String string4 = getString(R.string.__res_0x7f112a93);
            new Object(this, string4) { // from class: X.0HJE
                public final Context LIZ;
                public final String LIZIZ;

                public final void LIZ() {
                    Intent intent2 = new Intent();
                    intent2.setAction("android.intent.action.DIAL");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tel:");
                    sb.append(this.LIZIZ);
                    intent2.setData(Uri.parse(StringBuilderCache.release(sb)));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.LIZ, intent2);
                }

                {
                    this.LIZIZ = string4;
                    this.LIZ = this;
                }
            }.LIZ();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "setting_about_douyin");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_special_line_for_elderly", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.AboutActivity", "com.ss.android.ugc.aweme.setting.ui.AboutActivity", "clickElderHotline", "()V", "0");
            return;
        }
        if (id != R.id.vuz) {
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("show_load_dialog", true);
        intent2.putExtra("hide_nav_bar", false);
        intent2.putExtra("use_webview_title", true);
        intent2.putExtra("hide_more", false);
        intent2.putExtra("need_sec_link", true);
        intent2.putExtra("sec_link_scene", "deeplink");
        intent2.putExtra("need_detect_2_jump", true);
        intent2.setData(Uri.parse("https://beian.miit.gov.cn"));
        AppBaseUtils.LIZJ(this, intent2);
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        int i = 4;
        if (HomePageSideBarShowUpdateDotAB.LIZ()) {
            String versionName = AppContextManager.INSTANCE.getVersionName();
            TextView textView = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("version ");
            sb.append(versionName);
            textView.setText(StringBuilderCache.release(sb));
            TextView textView2 = this.a;
            if (!TextUtils.isEmpty(versionName)) {
                i = 0;
            }
            textView2.setVisibility(i);
        } else {
            String releaseBuildString = LocalTest.get().getReleaseBuildString();
            this.a.setText(releaseBuildString);
            TextView textView3 = this.a;
            if (!TextUtils.isEmpty(releaseBuildString)) {
                i = 0;
            }
            textView3.setVisibility(i);
        }
        if (HomePageSideBarShowUpdateDotAB.LIZ()) {
            CommonItemView commonItemView = (CommonItemView) findViewById(R.id.a08);
            commonItemView.setVisibility(0);
            C12V0 c12v0 = C12V0.LIZIZ;
            C192211101m c192211101m = C192211101m.LIZJ;
            boolean zCanShowRedDot = c12v0.canShowRedDot(c192211101m);
            C19765312Eu updateInfoData = c12v0.getUpdateInfoData();
            if (zCanShowRedDot && updateInfoData != null && updateInfoData.LJIILL()) {
                this.p = updateInfoData;
                commonItemView.LJIILL();
                commonItemView.setRightText((String) HomePageSideBarShowUpdateDotTextAB.LIZJ.getValue());
                c12v0.onRedDotShow(c192211101m);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new ACListenerS51S0200000_39(this, commonItemView, 14));
        }
        ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
        layoutParams.height = StatusBarUtil.getStatusBarHeight();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, layoutParams);
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            this.b.setVisibility(8);
        }
        this.l.setMinHeight((int) C1300104w8.LIZ(this, 120.0f));
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && iLargeFontModeServiceLIZ.isLargeFontMode() && !HideOlderReportSetting.isHide) {
            this.h.setVisibility(0);
            this.l.setMinHeight((int) C1300104w8.LIZ(this, 80.0f));
        } else {
            this.h.setVisibility(8);
        }
        AlgorithmReportData value = AlgorithmReportSettings.INSTANCE.getValue();
        if (value.getOpen()) {
            this.e.setVisibility(0);
            if (!TextUtils.isEmpty(value.getTitle()) && !TextUtils.isEmpty(value.getSubTitle())) {
                this.e.setLeftText(value.getTitle());
                this.e.setDesc(value.getSubTitle());
            }
        } else {
            this.e.setVisibility(8);
        }
        this.f12281m = (DmtTextView) findViewById(R.id.vuz);
        AwemePaasTargetUtilsKt.call(new AObjectS331S0100000_42(this, 8));
        this.f.setLeftText(IllegalReportTitleSetting.INSTANCE.getTitle());
        this.i.setLeftText(SettingOfficeServiceTitleSettings.INSTANCE.getTitle());
        if (SettingVoipSchemaSettings.INSTANCE.hasVoipSchema()) {
            this.i.setRightText(getString(R.string.__res_0x7f112290));
        }
        if (HideTeenReportSetting.isHide) {
            this.g.setVisibility(8);
        } else {
            this.g.setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f12281m, this);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page_name", "about_douyin");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("page_view", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.AboutActivity", "com.ss.android.ugc.aweme.setting.ui.AboutActivity", "mobPageShowEvent", "()V", "0");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void Y3(AboutActivity aboutActivity, View view) {
        String simpleName;
        aboutActivity.com_ss_android_ugc_aweme_setting_ui_AboutActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aboutActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.abo2", "com_ss_android_ugc_aweme_setting_ui_AboutActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
