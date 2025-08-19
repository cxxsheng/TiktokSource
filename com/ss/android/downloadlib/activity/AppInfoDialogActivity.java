package com.ss.android.downloadlib.activity;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class AppInfoDialogActivity extends TTDelegateActivity {
    public boolean com_ss_android_downloadlib_activity_AppInfoDialogActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_ss_android_downloadlib_activity_AppInfoDialogActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_ss_android_downloadlib_activity_AppInfoDialogActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_ss_android_downloadlib_activity_AppInfoDialogActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_ss_android_downloadlib_activity_AppInfoDialogActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_ss_android_downloadlib_activity_AppInfoDialogActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_ss_android_downloadlib_activity_AppInfoDialogActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.ss.android.downloadlib.activity.TTDelegateActivity, android.app.Activity
    public void onStop() {
        com_ss_android_downloadlib_activity_AppInfoDialogActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public static void com_ss_android_downloadlib_activity_AppInfoDialogActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(AppInfoDialogActivity appInfoDialogActivity) {
        com_ss_android_downloadlib_activity_AppInfoDialogActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(appInfoDialogActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(appInfoDialogActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.act.AppInfoDialogActivity", "com_ss_android_downloadlib_activity_AppInfoDialogActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_ss_android_downloadlib_activity_AppInfoDialogActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(AppInfoDialogActivity appInfoDialogActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(appInfoDialogActivity);
        appInfoDialogActivity.com_ss_android_downloadlib_activity_AppInfoDialogActivity__onResume$___twin___();
    }

    public static void com_ss_android_downloadlib_activity_AppInfoDialogActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(AppInfoDialogActivity appInfoDialogActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(appInfoDialogActivity);
        appInfoDialogActivity.com_ss_android_downloadlib_activity_AppInfoDialogActivity__onStart$___twin___();
    }

    public static void com_ss_android_downloadlib_activity_AppInfoDialogActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(AppInfoDialogActivity appInfoDialogActivity) {
        appInfoDialogActivity.com_ss_android_downloadlib_activity_AppInfoDialogActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(appInfoDialogActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dow1.act.AppInfoDialogActivity", "com_ss_android_downloadlib_activity_AppInfoDialogActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void showAppInfoDialog(Context context, long j) {
        if (context != null || (context = GlobalInfo.getContext()) != null) {
            Intent intent = new Intent(context, (Class<?>) AppInfoDialogActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            intent.putExtra("type", 10);
            intent.putExtra("app_info_id", j);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static boolean com_ss_android_downloadlib_activity_AppInfoDialogActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(AppInfoDialogActivity appInfoDialogActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), appInfoDialogActivity.getClass().getName(), null);
        }
        return appInfoDialogActivity.com_ss_android_downloadlib_activity_AppInfoDialogActivity__onKeyDown$___twin___(i, keyEvent);
    }

    public static void showAppInfoDialog(Context context, JSONObject jSONObject, long j, long j2, int i, int i2) {
        if (context != null || (context = GlobalInfo.getContext()) != null) {
            Intent intent = new Intent(context, (Class<?>) AppInfoDialogActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            intent.putExtra("type", 14);
            intent.putExtra("app_pkg_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            intent.putExtra("feed_compliance_cid", j);
            intent.putExtra("app_info_id", j2);
            intent.putExtra("app_download_status", i);
            intent.putExtra("app_show_compliance_dialog_scene", i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }
}
