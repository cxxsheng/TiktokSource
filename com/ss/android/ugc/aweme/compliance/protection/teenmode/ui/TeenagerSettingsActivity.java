package com.ss.android.ugc.aweme.compliance.protection.teenmode.ui;

import O.O;
import X.C0XE4;
import X.C0XNL;
import X.C10W6;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19818512Zg;
import X.C2249061Cth;
import X.C2397761Imx;
import X.C819720Vyx;
import X.C819780Vz3;
import X.C8398039t;
import X.C997103oM;
import X.InterfaceC1992507kW;
import X.InterfaceC817150Vuo;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS546S0100000_19;
import android.app.Application;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.bind.BindGuideServiceImpl;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.privacy.IPrivacyPotocalService;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance.business.service.privacy.DefaultPrivacyProtocalService;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenFrontierManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity;
import com.ss.android.ugc.aweme.compliance.protection.widgets.LoadingDialog;
import com.ss.android.ugc.aweme.feed.monitor.JankDataManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.metrics.MobClickHelperV3$TrickEvent;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.settings.SchemaSettingsPageDouyinLicenses;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.teen.api.account.ITeenAccountInfoService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class TeenagerSettingsActivity extends C0XE4 implements View.OnClickListener {
    public Map<Integer, View> a = new LinkedHashMap();
    public DmtDialog b;
    public LoadingDialog c;
    public TeenagerSettingsActivity$showLogoutDialog$builder$1$2$listener$1 d;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d0a39;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        TeenagerSettingsActivity$showLogoutDialog$builder$1$2$listener$1 teenagerSettingsActivity$showLogoutDialog$builder$1$2$listener$1 = this.d;
        if (teenagerSettingsActivity$showLogoutDialog$builder$1$2$listener$1 != null) {
            AccountProxyService.get().removeLoginOrLogoutListener(teenagerSettingsActivity$showLogoutDialog$builder$1$2$listener$1);
        }
        this.d = null;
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
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.tee.ui.TeenagerSettingsActivity", "com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_TeenagerSettingsActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com6.pro1.tee.ui.TeenagerSettingsActivity", "com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_TeenagerSettingsActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Z3() {
        User user;
        String nickname;
        if (this.b == null) {
            DmtDialog.Builder builder = new DmtDialog.Builder(this);
            builder.setTitle(R.string.__res_0x7f118a3c);
            builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS546S0100000_19(this, 34));
            builder.setPositiveButton(R.string.__res_0x7f118a3b, new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity$showLogoutDialog$builder$1$2
                /* JADX WARN: Type inference failed for: r1v8, types: [com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity$showLogoutDialog$builder$1$2$listener$1] */
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
                    if (!NetworkUtils.isNetworkAvailable(this.a)) {
                        DmtToast.makeNeutralToast(this.a, R.string.__res_0x7f11891f).show();
                        TeenFrontierManager.a.LIZ("network error", false);
                        return;
                    }
                    dialogInterface.dismiss();
                    C19818512Zg.onEvent(this.a, "log_out_popup", "confirm");
                    if (BindGuideServiceImpl.LIZ().LIZIZ(this.a)) {
                        TeenFrontierManager.a.LIZ("show bind dialog", false);
                        return;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "settings_page");
                    eventMapBuilderNewBuilder.appendParam("f_mode", C10W6.LJIIIZ() ? 1 : 0);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("log_out", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity", "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity$showLogoutDialog$builder$1$2", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
                    final TeenagerSettingsActivity teenagerSettingsActivity = this.a;
                    TeenagerSettingsActivity$showLogoutDialog$builder$1$2$listener$1 teenagerSettingsActivity$showLogoutDialog$builder$1$2$listener$1 = teenagerSettingsActivity.d;
                    TeenagerSettingsActivity$showLogoutDialog$builder$1$2$listener$1 teenagerSettingsActivity$showLogoutDialog$builder$1$2$listener$12 = teenagerSettingsActivity$showLogoutDialog$builder$1$2$listener$1;
                    if (teenagerSettingsActivity$showLogoutDialog$builder$1$2$listener$1 == null) {
                        ?? r1 = new IAccountService.ILoginOrLogoutListener() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity$showLogoutDialog$builder$1$2$listener$1
                            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                            public final /* synthetic */ AccountListenerParam getListenerParam() {
                                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                            }

                            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                            public final String getListenerTag() {
                                return "TeenagerSettingsActivity";
                            }

                            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                            public final void onAccountResult(int i2, boolean z, int i3, User user2) {
                                String jSONString;
                                LoadingDialog loadingDialog;
                                TeenFrontierManager.a.LIZ("logout success", false);
                                if (i2 == 5) {
                                    Lazy lazy = TeenageEERefactorExp.LIZ;
                                    TeenageEERefactorExp.LIZ(AFLambdaS317S0000000_19.get$arr$(431), AFLambdaS326S0000000_28.get$arr$(211));
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("ILoginOrLogoutListener type=");
                                sb.append(i2);
                                sb.append(", success=");
                                sb.append(z);
                                sb.append(", loginReasonType=");
                                sb.append(i3);
                                sb.append(", user=");
                                Boolean boolValueOf = null;
                                if (user2 != null) {
                                    jSONString = FormatExtensionKtKt.toJSONString(user2);
                                } else {
                                    jSONString = null;
                                }
                                sb.append(jSONString);
                                sb.append(", ");
                                sb.append(AccountProxyService.userService().isLogin());
                                sb.append(", ");
                                User curUser = AccountProxyService.userService().getCurUser();
                                if (curUser != null) {
                                    boolValueOf = Boolean.valueOf(curUser.isTeenUser);
                                }
                                sb.append(boolValueOf);
                                ALog.i("ILoginOrLogout", StringBuilderCache.release(sb));
                                if (!teenagerSettingsActivity.isFinishing() && (loadingDialog = teenagerSettingsActivity.c) != null) {
                                    loadingDialog.dismiss();
                                }
                            }
                        };
                        teenagerSettingsActivity.d = r1;
                        teenagerSettingsActivity$showLogoutDialog$builder$1$2$listener$12 = r1;
                    }
                    AccountProxyService.get().addLoginOrLogoutListener(teenagerSettingsActivity$showLogoutDialog$builder$1$2$listener$12);
                    final TeenagerSettingsActivity teenagerSettingsActivity2 = this.a;
                    teenagerSettingsActivity2.getClass();
                    TimonTransmit.android_app_Activity_runOnUiThread(teenagerSettingsActivity2, new Runnable() { // from class: X.05ZY
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            TeenagerSettingsActivity teenagerSettingsActivity3 = teenagerSettingsActivity2;
                            if (teenagerSettingsActivity3.c == null) {
                                teenagerSettingsActivity3.c = new LoadingDialog(teenagerSettingsActivity2);
                            }
                            LoadingDialog loadingDialog = teenagerSettingsActivity2.c;
                            if (loadingDialog != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(loadingDialog);
                            }
                        }
                    });
                    AccountProxyService.loginService().logout("settings_logout", "user_logout");
                }
            });
            builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0Vz2
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    TeenFrontierManager.a.LIZ("logout dialog cancel", false);
                }
            });
            ITeenAccountInfoService iTeenAccountInfoService = (ITeenAccountInfoService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ITeenAccountInfoService.class));
            Object objLIZ = null;
            if (iTeenAccountInfoService != null) {
                objLIZ = iTeenAccountInfoService.LIZ();
            }
            if ((objLIZ instanceof User) && (user = (User) objLIZ) != null && (nickname = user.getNickname()) != null && nickname.length() != 0) {
                String str = String.format("@%s", Arrays.copyOf(new Object[]{nickname}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                builder.setMessage(str);
            }
            this.b = builder.create();
        }
        DmtDialog dmtDialog = this.b;
        if (dmtDialog != null) {
            dmtDialog.showDefaultDialog();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0XE4
    public final void init() {
        super.init();
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new CommonItemView[]{_$_findCachedViewById(R.id.z5t), _$_findCachedViewById(R.id.z54), _$_findCachedViewById(R.id.z5z), _$_findCachedViewById(R.id.z5u), _$_findCachedViewById(R.id.z5x), _$_findCachedViewById(R.id.z53), _$_findCachedViewById(R.id.z51), _$_findCachedViewById(R.id.z5p), _$_findCachedViewById(R.id.z58), _$_findCachedViewById(R.id.z5q), _$_findCachedViewById(R.id.z5s), _$_findCachedViewById(R.id.z50)}).iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) it.next(), this);
        }
        ((TextTitleBar) _$_findCachedViewById(R.id.vv7)).setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0Vz1
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.onBackBtnClick();
            }
        });
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String stringAppName = appContextManager.getStringAppName();
        ((CommonItemView) _$_findCachedViewById(R.id.z5q)).setLeftText(getString(R.string.__res_0x7f118a2f, stringAppName));
        String bussinessVersionName = appContextManager.getBussinessVersionName();
        TextView textView = (TextView) _$_findCachedViewById(R.id.xzp);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(bussinessVersionName);
        sb.append("");
        textView.setText(getString(R.string.__res_0x7f118a46, stringAppName, StringBuilderCache.release(sb)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.xzp), new View.OnClickListener() { // from class: X.05ZX
            public int a;
            public long b;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C05ZX.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C05ZX c05zx, View view) {
                String simpleName;
                c05zx.getClass();
                if (System.currentTimeMillis() - c05zx.b < 500) {
                    c05zx.a++;
                } else {
                    c05zx.a = 0;
                }
                if (c05zx.a >= 4) {
                    c05zx.c._$_findCachedViewById(R.id._3zl_res_0x7f0ac265).setVisibility(0);
                    ((TextView) c05zx.c._$_findCachedViewById(R.id._3zl_res_0x7f0ac265)).setText(SettingServiceImpl.LIZ().getUserInfoStr());
                    c05zx.a = 0;
                }
                c05zx.b = System.currentTimeMillis();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(c05zx.toString());
                        sb2.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.ui.TeenagerSettingsActivity$init$2", "com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_TeenagerSettingsActivity$init$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (ComplianceServiceProvider.businessService().isSelfInfoSettingEntranceTransfer()) {
            _$_findCachedViewById(R.id.z5t).setVisibility(8);
            _$_findCachedViewById(R.id.z54).setVisibility(0);
            ((CommonItemView) _$_findCachedViewById(R.id.z54)).setLeftText(ComplianceServiceProvider.businessService().selfInfoSettingTitle());
        } else {
            _$_findCachedViewById(R.id.z5t).setVisibility(0);
            _$_findCachedViewById(R.id.z54).setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3zl_res_0x7f0ac265), new ACListenerS40S0100000_2(this, 1750));
        _$_findCachedViewById(R.id.z5z).setVisibility(8);
        ((CommonItemView) _$_findCachedViewById(R.id.z51)).setLeftText(DefaultPrivacyProtocalService.LIZ().getConcisePrivacyPotocalText(this));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            X3(this, view);
        } else {
            OperateMonitor.onClick(view, TeenagerSettingsActivity.class.getName());
            X3(this, view);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00ae, code lost:
    
        if (r0 == false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y3(boolean r12) {
        /*
            r11 = this;
            boolean r0 = com.ss.android.common.util.NetworkUtils.isNetworkAvailable(r11)
            if (r0 != 0) goto L15
            android.content.Context r1 = r11.getApplicationContext()
            r0 = 2131855647(0x7f11891f, float:1.9345003E38)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
            r0.show()
            return
        L15:
            boolean r0 = r11.isActive()
            if (r0 != 0) goto L1c
            return
        L1c:
            com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService r2 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.settingsService()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "TeenagerSettingsActivity logout afterUpdateUserSetting="
            r1.append(r0)
            r1.append(r12)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LIZJ(r0)
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r3 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService r2 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.parentalService()
            boolean r0 = r3.isRuleValid()
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r1 = r2.getRole()
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r0 = com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService.Role.CHILD
            if (r1 == r0) goto L78
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r1 = r2.getRole()
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r0 = com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService.Role.UNLINK_LOCKED
            if (r1 == r0) goto L78
            java.lang.String r4 = "time_lock_block_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "enter_from"
            java.lang.String r1 = "logout"
            r2.appendParam(r0, r1)
            java.util.Map r5 = r2.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity"
            java.lang.String r7 = "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity"
            java.lang.String r8 = "showTeenagerLockDialogIfNeeded"
            java.lang.String r9 = "(Z)Z"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            X.0Vyz r0 = new X.0Vyz
            r0.<init>()
            r3.showLock(r0, r1)
            return
        L78:
            if (r12 != 0) goto La4
            com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService r1 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.settingsService()
            java.lang.String r0 = "TeenagerSettingsActivity showTeenagerLockDialogIfNeeded"
            r1.LIZJ(r0)
            com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService r1 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.settingsService()
            java.lang.String r0 = "TeenagerSettingsActivity updateSettingBeforeLogout"
            r1.LIZJ(r0)
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService r2 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.parentalService()
            X.0XfZ r1 = new X.0XfZ
            com.ss.android.ugc.aweme.compliance.api.config.TokenEnum r0 = com.ss.android.ugc.aweme.compliance.api.config.TokenEnum.TEENAGER_SETTING_PAGE_UPDATE_SETTING_BEFORE_LOGOUT
            r1.<init>(r0)
            X.0kEs r1 = r1.LIZJ()
            X.0Vz0 r0 = new X.0Vz0
            r0.<init>()
            r2.syncComplianceParentSettings(r1, r0)
            return
        La4:
            boolean r1 = r3.isTimeLockOn()
            boolean r0 = r3.isContentFilterOn()
            if (r1 != 0) goto Lb4
            if (r0 != 0) goto Lc1
        Lb0:
            r11.Z3()
            return
        Lb4:
            if (r0 != 0) goto Lc1
            r0 = 2131824581(0x7f110fc5, float:1.9281994E38)
        Lb9:
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r11, r0)
            r0.show()
            return
        Lc1:
            r0 = 2131845699(0x7f116243, float:1.9324826E38)
            goto Lb9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity.Y3(boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_TeenagerSettingsActivity__onClick$___twin___(View view) {
        if (view == null || NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        int id = view.getId();
        if (id == R.id.z5t) {
            SmartRouter.buildRoute(this, "//teen_mode_only/settings_common").open();
            return;
        }
        if (id == R.id.z54) {
            SmartRouter.buildRoute(this, ComplianceServiceProvider.businessService().selfInfoSettingUrl()).open();
            return;
        }
        if (id == R.id.z5z) {
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setLabelName("settings");
            mobClickObtain.setEventName("FAQ");
            MobClickHelper.onEvent(mobClickObtain);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "settings");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("FAQ", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity", "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity", "com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_TeenagerSettingsActivity__onClick$___twin___", "(Landroid/view/View;)V", "0");
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", "setting_page");
            eventMapBuilderNewBuilder2.appendParam("is_teen_mode", ProfileManager.VERSION);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_feedback_entrance", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity", "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity", "com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_TeenagerSettingsActivity__onClick$___twin___", "(Landroid/view/View;)V", "0");
            if (!NetworkUtils.isNetworkAvailable(this)) {
                DmtToast.makeNeutralToast(getApplicationContext(), R.string.__res_0x7f11891f).show();
                return;
            }
            String strLIZJ = C819720Vyx.LIZ().LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "aweme://webview/?url=https%3a%2f%2fhelpdesk.bytedance.com%2fsites%2fstandalone%2fhelpcenter%2ffeedback%2f%3fbiz_id%3d2%26qr_id%3d14108%26feedback_source%3dteen_mode%26hide_nav_bar%3d1%26should_full_screen%3d1";
            }
            SmartRouter.buildRoute(this, strLIZJ).open();
            return;
        }
        if (id == R.id.z5u) {
            MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent = new MobClickHelperV3$TrickEvent("enter_community_agreement");
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            mobClickHelperV3$TrickEvent.LJ("previous_page", "general_settings", c8398039t);
            mobClickHelperV3$TrickEvent.LJ("enter_method", "click_button", c8398039t);
            mobClickHelperV3$TrickEvent.post();
            Bundle bundle = new Bundle();
            bundle.putBoolean("show_load_dialog", true);
            bundle.putBoolean("hide_nav_bar", true);
            bundle.putString(MiPushMessage.KEY_TITLE, getString(R.string.__res_0x7f118a33));
            Intent intent = new Intent();
            intent.putExtras(bundle);
            String strLIZIZ = C819720Vyx.LIZ().LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "https://api.amemv.com/magic/eco/runtime/release/6086d26dbe98180570886317?appType=douyin&showNavigationBar=1&hide_nav_bar=false";
            }
            intent.setData(Uri.parse(strLIZIZ));
            if (!NetworkUtils.isNetworkAvailable(this)) {
                DmtToast.makeNeutralToast(getApplicationContext(), R.string.__res_0x7f11891f).show();
                return;
            } else {
                AppBaseUtils.LIZJ(this, intent);
                return;
            }
        }
        if (id == R.id.z5x) {
            SmartRouter.buildRoute(this, (String) SchemaSettingsPageDouyinLicenses.LIZIZ.getValue()).open();
            return;
        }
        if (id == R.id.z53) {
            MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent2 = new MobClickHelperV3$TrickEvent("enter_user_agreement");
            C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
            mobClickHelperV3$TrickEvent2.LJ("previous_page", "general_settings", c8398039t2);
            mobClickHelperV3$TrickEvent2.LJ("enter_method", "click_button", c8398039t2);
            mobClickHelperV3$TrickEvent2.post();
            if (!NetworkUtils.isNetworkAvailable(this)) {
                DmtToast.makeNeutralToast(getApplicationContext(), R.string.__res_0x7f11891f).show();
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("show_load_dialog", true);
            bundle2.putBoolean("hide_nav_bar", true);
            Intent intent2 = new Intent();
            intent2.putExtras(bundle2);
            String userAgreementProtocol = ComplianceBusinessServiceImpl.LIZ().getUserAgreementProtocol();
            if (userAgreementProtocol == null) {
                userAgreementProtocol = "https://www.douyin.com/falcon/douyin_falcon/user_agreement/";
            }
            intent2.setData(Uri.parse(userAgreementProtocol));
            AppBaseUtils.LIZJ(this, intent2);
            return;
        }
        if (id == R.id.z51) {
            Bundle bundle3 = new Bundle();
            bundle3.putBoolean("show_load_dialog", true);
            bundle3.putBoolean("hide_nav_bar", true);
            Intent intent3 = new Intent();
            intent3.putExtras(bundle3);
            String privacyPolicyBriefProtocol = ComplianceBusinessServiceImpl.LIZ().getPrivacyPolicyBriefProtocol();
            if (privacyPolicyBriefProtocol == null) {
                new StringBuilder();
                IPrivacyPotocalService iPrivacyPotocalServiceLIZ = DefaultPrivacyProtocalService.LIZ();
                Application application = ApplicationHolder.getApplication();
                Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                privacyPolicyBriefProtocol = O.C(iPrivacyPotocalServiceLIZ.getConcisePrivacyPotocal(application), "&disable_guest_mode_entry=1");
            }
            intent3.setData(Uri.parse(privacyPolicyBriefProtocol));
            if (!NetworkUtils.isNetworkAvailable(this)) {
                DmtToast.makeNeutralToast(getApplicationContext(), R.string.__res_0x7f11891f).show();
            } else {
                AppBaseUtils.LIZJ(this, intent3);
            }
            boolean z = JankDataManager.LJFF;
            C819780Vz3.LIZ();
            C997103oM.LIZ.LJ = false;
            return;
        }
        if (id == R.id.z5p) {
            Intent intent4 = new Intent();
            intent4.putExtra("show_load_dialog", true);
            intent4.putExtra("hide_nav_bar", true);
            String permissionList = ComplianceBusinessServiceImpl.LIZ().getPermissionList();
            if (permissionList == null) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    String strLIZLLL = C819720Vyx.LIZ().LIZLLL();
                    T t2 = strLIZLLL;
                    if (strLIZLLL == null) {
                        t2 = "https://api.amemv.com/draft/douyin_agreement/4b946eba-cd9a-4717-bdab-47d6e85b18b0.html?hide_nav_bar=1";
                    }
                    callResult.value = t2;
                }
                permissionList = (String) callScope.getCallResult().value;
            }
            intent4.setData(Uri.parse(permissionList));
            AppBaseUtils.LIZJ(this, intent4);
            return;
        }
        if (id == R.id.z58) {
            EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder3.appendParam("previous_page", "settings_page");
            eventMapBuilderNewBuilder3.appendParam("enter_method", "click_button");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_third_party_sdk_list", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity", "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity", "com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_TeenagerSettingsActivity__onClick$___twin___", "(Landroid/view/View;)V", "0");
            Bundle bundle4 = new Bundle();
            bundle4.putBoolean("show_load_dialog", true);
            bundle4.putBoolean("hide_nav_bar", true);
            Intent intent5 = new Intent();
            intent5.putExtras(bundle4);
            String thirdPartyList = ComplianceBusinessServiceImpl.LIZ().getThirdPartyList();
            if (thirdPartyList == null) {
                CallScope callScope2 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope2.getHasMatched()) {
                    CallResult callResult2 = callScope2.getCallResult();
                    String strLJ = C819720Vyx.LIZ().LJ();
                    T t3 = strLJ;
                    if (strLJ == null) {
                        t3 = "https://api.amemv.com/draft/douyin_agreement/194077e3-5f6f-4fd8-b7ca-3b2c878bea30.html?hide_nav_bar=1";
                    }
                    callResult2.value = t3;
                }
                thirdPartyList = (String) callScope2.getCallResult().value;
            }
            intent5.setData(Uri.parse(thirdPartyList));
            if (!NetworkUtils.isNetworkAvailable(this)) {
                DmtToast.makeNeutralToast(getApplicationContext(), R.string.__res_0x7f11891f).show();
                return;
            } else {
                AppBaseUtils.LIZJ(this, intent5);
                return;
            }
        }
        if (id == R.id.z5q) {
            if (!NetworkUtils.isNetworkAvailable(this)) {
                DmtToast.makeNeutralToast(getApplicationContext(), R.string.__res_0x7f11891f).show();
                return;
            } else {
                C2249061Cth.LIZLLL();
                C2249061Cth.LJFF.LJI(this, "aweme://about_activity");
                return;
            }
        }
        if (id == R.id.z5s) {
            Intent intent6 = new Intent(this, C2397761Imx.LIZIZ.getDiskManagerClass());
            intent6.putExtra("enter_from", "teenSettings");
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent6);
            EventMapBuilder eventMapBuilderNewBuilder4 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder4.appendParam("enter_from", "setting_page");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_storage_space", eventMapBuilderNewBuilder4.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity", "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity", "com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_TeenagerSettingsActivity__onClick$___twin___", "(Landroid/view/View;)V", "0");
            return;
        }
        if (id != R.id.z50) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder5 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder5.appendParam("params_for_special", "uc_login");
        eventMapBuilderNewBuilder5.appendParam("uid", AccountProxyService.userService().getCurUserId());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_user_logout_click", eventMapBuilderNewBuilder5.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity", "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity", "com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_TeenagerSettingsActivity__onClick$___twin___", "(Landroid/view/View;)V", "0");
        if (ComplianceServiceProvider.teenModeService().isU14()) {
            ComplianceServiceProvider.teenModeService().openU14Appeal(this);
        } else {
            Y3(false);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenagerSettingsActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void X3(TeenagerSettingsActivity teenagerSettingsActivity, View view) {
        String simpleName;
        teenagerSettingsActivity.com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_TeenagerSettingsActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(teenagerSettingsActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.ui.TeenagerSettingsActivity", "com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_TeenagerSettingsActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
