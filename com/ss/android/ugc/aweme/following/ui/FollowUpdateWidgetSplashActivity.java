package com.ss.android.ugc.aweme.following.ui;

import X.C0I3S;
import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.example.ug.explore.api.experiment.WidgetMobRefactorSettings;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.following.ui.widget.FollowUpdateSmallAction;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXFollowWidgetInstallExp;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes19.dex */
public final class FollowUpdateWidgetSplashActivity extends FragmentActivity {
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (!isFinishing()) {
            finish();
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.ui.FollowUpdateWidgetSplashActivity", "com_ss_android_ugc_aweme_following_ui_FollowUpdateWidgetSplashActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fol.ui.FollowUpdateWidgetSplashActivity", "com_ss_android_ugc_aweme_following_ui_FollowUpdateWidgetSplashActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = FollowUpdateWidgetSplashActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (PreinstallUtils.LIZIZ(this)) {
            super.onCreate(bundle);
            PreinstallUtils.LIZJ(this);
            finish();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
            return;
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1212);
        String stringExtra = getIntent().getStringExtra("author_id");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("pushIds");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String stringExtra3 = getIntent().getStringExtra("click_area");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        String stringExtra4 = getIntent().getStringExtra("widget_num");
        if (stringExtra4 != null) {
            str = stringExtra4;
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (((Boolean) WidgetMobRefactorSettings.LIZ.getValue()).booleanValue()) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("author_id", stringExtra);
            AppWidgetKey appWidgetKey = AppWidgetKey.HOMEPAGE_FOLLOW_SMALL_WIDGET;
            C0I3S.LJIILIIL(appWidgetKey, stringExtra3, bundle2);
            FollowUpdateSmallAction.f.getClass();
            C0I3S.LJI(appWidgetKey, FollowUpdateSmallAction.i.invoke());
        } else {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("widget_type", "homepage_follow");
            eventMapBuilder.appendParam("click_target", stringExtra3);
            eventMapBuilder.appendParam("author_id", stringExtra);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_widget_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.following.ui.widget.FollowWidgetMobHelper", "com.ss.android.ugc.aweme.following.ui.widget.FollowWidgetMobHelper", "logFollowWidgetClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            DmtToast.makeNeutralToast(applicationContext, applicationContext.getString(R.string.__res_0x7f11320c)).show();
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, SmartRouter.buildRoute(this, "aweme://teen_mode_only/main").buildIntent());
        } else if (!AccountProxyService.get().userService().isLogin() && ((MainTabPreferences) HomeSpManager.getSP(applicationContext, MainTabPreferences.class)).getShouldShowPrivacyPolicyDialog(true)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, SmartRouter.buildRoute(this, "aweme://main").buildIntent());
        } else {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "aweme://main");
            smartRouteBuildRoute.withParam("gid", stringExtra2);
            smartRouteBuildRoute.withParam("enter_from", "widget");
            smartRouteBuildRoute.withParam("enter_method", "click_follow_widget");
            smartRouteBuildRoute.withParam("push_from", "widget");
            smartRouteBuildRoute.withParam("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "FOLLOW");
            Gson gson = GsonUtil.getGson();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("widget_num", str);
            smartRouteBuildRoute.withParam("extra_info", GsonProtectorUtils.toJson(gson, linkedHashMap));
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, smartRouteBuildRoute.buildIntent());
            if (JXFollowWidgetInstallExp.LIZ() && !AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(this, "homepage_follow", "follow_widget");
            }
        }
        finish();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), FollowUpdateWidgetSplashActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
