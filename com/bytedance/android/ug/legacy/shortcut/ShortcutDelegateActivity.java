package com.bytedance.android.ug.legacy.shortcut;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1280310jJS;
import X.C2399211IpI;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.ug.legacy.shortcut.ShortcutDelegateActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* loaded from: classes21.dex */
public final class ShortcutDelegateActivity extends Activity {
    public final void LIZ() {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "//main");
        smartRouteBuildRoute.withParam("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "HOME");
        smartRouteBuildRoute.withParam("route_cid", "ShortcutDelegateActivity_jumpToMainFeedPage");
        smartRouteBuildRoute.addFlags(67108864);
        smartRouteBuildRoute.open();
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.sho2.ShortcutDelegateActivity", "com_bytedance_android_ug_legacy_shortcut_ShortcutDelegateActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.ug.leg.sho2.ShortcutDelegateActivity", "com_bytedance_android_ug_legacy_shortcut_ShortcutDelegateActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.sho2.ShortcutDelegateActivity", "INVOKESPECIAL_com_bytedance_android_ug_legacy_shortcut_ShortcutDelegateActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        C2399211IpI c2399211IpI = C2399211IpI.LIZIZ;
        if (!c2399211IpI.LJJJJL() && !c2399211IpI.LJJJJZI() && !TeenModeServiceProxy.INSTANCE.shouldShowTimeLock()) {
            String stringExtra = getIntent().getStringExtra("toward");
            if (stringExtra != null && stringExtra.hashCode() == 1317321149 && stringExtra.equals("record_page")) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                StartNodeInfo startNodeInfo = new StartNodeInfo();
                startNodeInfo.setType("shortcut");
                startNodeInfo.setTargetBtm("");
                btmSDK.externalEvoke(startNodeInfo);
                LIZ();
                if (!AccountProxyService.userService().isLogin()) {
                    AccountProxyService.showLogin(this, "os_3dtouch", "click_3d_touch", null, new AccountProxyService.OnLoginCallback() { // from class: X.0jJR
                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                            AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                        }

                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final void onResultOK() {
                            ShortcutDelegateActivity shortcutDelegateActivity = this.a;
                            shortcutDelegateActivity.getClass();
                            ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(new C1280310jJS(shortcutDelegateActivity));
                        }
                    });
                } else {
                    ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(new C1280310jJS(this));
                }
            }
        } else if (ActivityStack.getMainActivity() == null) {
            LIZ();
        } else {
            Intent intent = ActivityStack.getPreviousActivity(this).getIntent();
            intent.setFlags(67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
        }
        finish();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ShortcutDelegateActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
